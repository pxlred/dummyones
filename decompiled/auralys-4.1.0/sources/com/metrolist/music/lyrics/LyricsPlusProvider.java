package com.metrolist.music.lyrics;

import android.content.Context;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import com.metrolist.music.constants.PreferenceKeysKt;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.CIOKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.http.LinkHeader;
import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LyricsPlusProvider implements LyricsProvider {
    public static final LyricsPlusProvider INSTANCE = new LyricsPlusProvider();
    public static final SynchronizedLazyImpl ISRC_REGEX$delegate = new SynchronizedLazyImpl(new LyricLine$$ExternalSyntheticLambda0((byte) 10));
    public static final List baseUrls = CollectionsKt__IterablesKt.listOf((Object[]) new String[]{"https://lyricsplus.binimum.org", "https://lyricsplus.atomix.one/", "https://lyricsplus.prjktla.my.id", "https://lyricsplus-seven.vercel.app"});
    public static final SynchronizedLazyImpl client$delegate = new SynchronizedLazyImpl(new LyricLine$$ExternalSyntheticLambda0((byte) 11));
    public static volatile String lastWorkingServer;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.lyrics.LyricsPlusProvider$fetchBinimumLyricsApi$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public String L$1;
        public String L$2;
        public String L$3;
        public Object L$8;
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
            return LyricsPlusProvider.this.fetchBinimumLyricsApi(0, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.lyrics.LyricsPlusProvider$fetchFromUrl$1, reason: invalid class name and case insensitive filesystem */
    public final class C01571 extends ContinuationImpl {
        public int I$0;
        public int label;
        public /* synthetic */ Object result;

        public C01571(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LyricsPlusProvider.this.fetchFromUrl(0, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.lyrics.LyricsPlusProvider$fetchLyrics$1, reason: invalid class name and case insensitive filesystem */
    public final class C01581 extends ContinuationImpl {
        public int I$0;
        public String L$0;
        public String L$1;
        public String L$2;
        public Iterator L$3;
        public String L$4;
        public int label;
        public /* synthetic */ Object result;

        public C01581(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LyricsPlusProvider.this.fetchLyrics(0, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.lyrics.LyricsPlusProvider$getAllLyrics$1, reason: invalid class name and case insensitive filesystem */
    public final class C01591 extends ContinuationImpl {
        public Function1 L$5;
        public int label;
        public /* synthetic */ Object result;

        public C01591(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LyricsPlusProvider.this.getAllLyrics(null, null, null, null, 0, null, null, this);
        }
    }

    public static void appendLrcLine(StringBuilder sb, long j, String str, String str2) {
        long j2 = j / 60000;
        long j3 = (j % 60000) / 1000;
        long j4 = (j % 1000) / 10;
        StringBuilder sb2 = new StringBuilder("[");
        if (j2 < 10) {
            sb2.append('0');
        }
        sb2.append(j2);
        sb2.append(':');
        if (j3 < 10) {
            sb2.append('0');
        }
        sb2.append(j3);
        sb2.append('.');
        if (j4 < 10) {
            sb2.append('0');
        }
        sb2.append(j4);
        sb2.append(']');
        sb.append(sb2.toString());
        sb.append(str);
        sb.append(str2);
        sb.append('\n');
    }

    public static void appendWordBlock(StringBuilder sb, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!StringsKt.isBlank(((LyricWord) obj).text)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append('<');
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__IterablesKt.throwIndexOverflow();
                throw null;
            }
            LyricWord lyricWord = (LyricWord) obj2;
            double d = lyricWord.time / 1000.0d;
            sb.append(StringsKt.trim(lyricWord.text).toString());
            sb.append(':');
            sb.append(d);
            sb.append(':');
            sb.append((r5 + lyricWord.duration) / 1000.0d);
            if (i < arrayList.size() - 1) {
                sb.append('|');
            }
            i = i3;
        }
        sb.append(">\n");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x007a, code lost:
    
        r8 = r3.values();
        r8.getClass();
        r8 = kotlin.collections.CollectionsKt.toSet(r8);
        r9 = kotlin.collections.CollectionsKt__IterablesKt.listOf((java.lang.Object[]) new java.lang.String[]{"v1", "v2"}).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        if (r9.hasNext() == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        r10 = r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a4, code lost:
    
        if (r8.contains((java.lang.String) r10) != false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a7, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        r10 = (java.lang.String) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        if (r10 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ad, code lost:
    
        r7 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String convertToLrc(LyricsPlusResponse lyricsPlusResponse) {
        List<LyricLine> list;
        EmptyList emptyList;
        ?? arrayList;
        EmptyList emptyList2;
        String string;
        EmptyList emptyList3;
        String string2;
        String lowerCase;
        String str;
        String str2;
        if (lyricsPlusResponse != null && (list = lyricsPlusResponse.lyrics) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                boolean z = true;
                boolean zEquals = StringsKt__StringsJVMKt.equals(lyricsPlusResponse.type, "Word", true);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = list.iterator();
                while (true) {
                    String str3 = "v1";
                    if (!it.hasNext()) {
                        break;
                    }
                    LineElement lineElement = ((LyricLine) it.next()).element;
                    if (lineElement != null && (str2 = lineElement.singer) != null) {
                        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (!linkedHashMap.containsKey(lowerCase2)) {
                            str3 = (r8 = lowerCase2.hashCode()) != 3707 ? lowerCase2 : lowerCase2;
                            linkedHashMap.put(lowerCase2, str3);
                        }
                    }
                }
                byte b = 0;
                boolean z2 = linkedHashMap.size() > 1 || (linkedHashMap.size() == 1 && !linkedHashMap.containsKey("v1"));
                StringBuilder sb = new StringBuilder(list.size() * 128);
                boolean z3 = false;
                for (LyricLine lyricLine : list) {
                    List list2 = lyricLine.syllabus;
                    String str4 = lyricLine.text;
                    EmptyList emptyList4 = EmptyList.INSTANCE;
                    if (list2 != null) {
                        ?? arrayList2 = new ArrayList();
                        for (Object obj : list2) {
                            if (!((LyricWord) obj).isBackground) {
                                arrayList2.add(obj);
                            }
                        }
                        emptyList = arrayList2;
                    } else {
                        emptyList = emptyList4;
                    }
                    if (list2 != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((LyricWord) obj2).isBackground) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = emptyList4;
                    }
                    boolean z4 = (list2 == null || !emptyList.isEmpty() || arrayList.isEmpty()) ? false : z;
                    if (!zEquals || emptyList.isEmpty()) {
                        emptyList2 = emptyList;
                        string = z4 ? "" : StringsKt.trim(str4).toString();
                    } else {
                        emptyList2 = emptyList;
                        string = StringsKt.trim(CollectionsKt.joinToString$default(emptyList, "", null, null, new LyricsPlusProvider$$ExternalSyntheticLambda6(b), 30)).toString();
                    }
                    if (!StringsKt.isBlank(string)) {
                        LineElement lineElement2 = lyricLine.element;
                        if (lineElement2 == null || (str = lineElement2.singer) == null) {
                            lowerCase = null;
                        } else {
                            lowerCase = str.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        }
                        String str5 = (String) linkedHashMap.get(lowerCase);
                        appendLrcLine(sb, lyricLine.time, (!z2 || str5 == null) ? "" : IntIntPair$$ExternalSyntheticOutline0.m("{agent:", str5, "}"), string);
                        if (zEquals && !emptyList2.isEmpty()) {
                            appendWordBlock(sb, emptyList2);
                        }
                        z3 = false;
                    }
                    EmptyList emptyList5 = !arrayList.isEmpty() ? arrayList : emptyList4;
                    if (!emptyList5.isEmpty()) {
                        if (zEquals) {
                            emptyList3 = emptyList5;
                            string2 = StringsKt.trim(CollectionsKt.joinToString$default(emptyList5, "", null, null, new LyricsPlusProvider$$ExternalSyntheticLambda6(b), 30)).toString();
                        } else {
                            emptyList3 = emptyList5;
                            string2 = StringsKt.trim(str4).toString();
                        }
                        if (!StringsKt.isBlank(string2)) {
                            Iterator it2 = emptyList3.iterator();
                            if (!it2.hasNext()) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$1();
                                return null;
                            }
                            long j = ((LyricWord) it2.next()).time;
                            while (it2.hasNext()) {
                                long j2 = ((LyricWord) it2.next()).time;
                                if (j > j2) {
                                    j = j2;
                                }
                            }
                            appendLrcLine(sb, j, z3 ? "" : "{bg}", string2);
                            if (zEquals) {
                                appendWordBlock(sb, emptyList3);
                            }
                            z = true;
                            z3 = true;
                        }
                    }
                    z = true;
                }
                String string3 = StringsKt.trimEnd(sb.toString()).toString();
                if (StringsKt.isBlank(string3)) {
                    return null;
                }
                return string3;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fetchBinimumLyricsApi$requestByIsrc(String str, ContinuationImpl continuationImpl) {
        LyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1 lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1;
        Object failure;
        if (continuationImpl instanceof LyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1) {
            lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1 = (LyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1) continuationImpl;
            int i = lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1.label = i - Integer.MIN_VALUE;
            } else {
                lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1 = new LyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1(continuationImpl);
            }
        }
        Object objExecute = lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1.result;
        int i2 = lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objExecute);
                HttpClient httpClient = (HttpClient) client$delegate.getValue();
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://lyrics-api.binimum.org/");
                UtilsKt.parameter(httpRequestBuilder, "isrc", str);
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1.label = 1;
                objExecute = httpStatement.execute(lyricsPlusProvider$fetchBinimumLyricsApi$requestByIsrc$1);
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
            failure = (HttpResponse) objExecute;
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            return null;
        }
        return failure;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fetchBinimumLyricsApi$requestByTrackMetadata(int i, String str, String str2, String str3, ContinuationImpl continuationImpl) {
        LyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1 lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1;
        Object failure;
        if (continuationImpl instanceof LyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1) {
            lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1 = (LyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1) continuationImpl;
            int i2 = lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1.label = i2 - Integer.MIN_VALUE;
            } else {
                lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1 = new LyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1(continuationImpl);
            }
        }
        Object objExecute = lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1.result;
        int i3 = lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objExecute);
                HttpClient httpClient = (HttpClient) client$delegate.getValue();
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://lyrics-api.binimum.org/");
                UtilsKt.parameter(httpRequestBuilder, "track", str);
                UtilsKt.parameter(httpRequestBuilder, "artist", str2);
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    UtilsKt.parameter(httpRequestBuilder, "album", str3);
                }
                if (i > 0) {
                    UtilsKt.parameter(httpRequestBuilder, "duration", new Integer(i));
                }
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1.label = 1;
                objExecute = httpStatement.execute(lyricsPlusProvider$fetchBinimumLyricsApi$requestByTrackMetadata$1);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objExecute == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(objExecute);
            }
            failure = (HttpResponse) objExecute;
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            return null;
        }
        return failure;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x022d, code lost:
    
        if (r8 == r5) goto L117;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x024f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015a A[Catch: all -> 0x0059, TryCatch #5 {all -> 0x0059, blocks: (B:23:0x0054, B:70:0x015a, B:71:0x015d, B:72:0x0164, B:62:0x012a, B:66:0x013a), top: B:167:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015d A[Catch: all -> 0x0059, TryCatch #5 {all -> 0x0059, blocks: (B:23:0x0054, B:70:0x015a, B:71:0x015d, B:72:0x0164, B:62:0x012a, B:66:0x013a), top: B:167:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r12v27, types: [com.metrolist.music.lyrics.BinimumLyricsResult] */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.metrolist.music.lyrics.BinimumLyricsResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v27, types: [com.metrolist.music.lyrics.BinimumLyricsResult] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.metrolist.music.lyrics.BinimumLyricsResult] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchBinimumLyricsApi(int i, String str, String str2, String str3, String str4, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        Object failure;
        int i2;
        ?? r9;
        int i3;
        ?? r11;
        Object obj;
        Object failure2;
        int i4;
        ?? r10;
        int i5;
        Object next;
        HttpResponse httpResponse;
        String str5;
        TypeReference typeReferenceTypeOf;
        ?? r92;
        Object failure3;
        Object failure4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str6;
        String str7;
        boolean z;
        int i11;
        HttpResponse httpResponse2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z2;
        boolean z3;
        TypeReference typeReferenceTypeOf2;
        boolean z4;
        int i16;
        boolean z5;
        int i17;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i18 = anonymousClass1.label;
            if ((i18 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i18 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object objExecute = anonymousClass1.result;
        int i19 = anonymousClass1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                } catch (Throwable th) {
                    failure2 = new Result.Failure(th);
                    i6 = i;
                }
            } catch (Throwable th2) {
                Object failure5 = new Result.Failure(th2);
                String str8 = str;
                i2 = i;
                r9 = str3;
                i3 = str2;
                r11 = str8;
                obj = failure5;
            }
        } catch (Throwable th3) {
            failure = new Result.Failure(th3);
            i5 = i;
            r10 = str;
            i4 = str2;
        }
        switch (i19) {
            case 0:
                ResultKt.throwOnFailure(objExecute);
                String upperCase = StringsKt.trim(str).toString().toUpperCase(Locale.ROOT);
                upperCase.getClass();
                boolean zMatches = ((Regex) ISRC_REGEX$delegate.getValue()).matches(upperCase);
                i8 = (StringsKt.isBlank(str2) || StringsKt.isBlank(str3)) ? 0 : 1;
                if (zMatches || i8 != 0) {
                    if (zMatches) {
                        anonymousClass1.L$1 = str2;
                        anonymousClass1.L$2 = str3;
                        anonymousClass1.L$3 = str4;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.Z$0 = zMatches;
                        anonymousClass1.I$1 = i8;
                        anonymousClass1.label = 1;
                        objExecute = fetchBinimumLyricsApi$requestByIsrc(upperCase, anonymousClass1);
                        i11 = i;
                        z = zMatches;
                        str7 = str2;
                        str6 = str3;
                        if (objExecute != coroutineSingletons) {
                            httpResponse2 = (HttpResponse) objExecute;
                            if (httpResponse2 != null) {
                                anonymousClass1.L$1 = null;
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.I$0 = i11;
                                anonymousClass1.Z$0 = z;
                                anonymousClass1.I$1 = i8;
                                anonymousClass1.label = 2;
                                objExecute = fetchBinimumLyricsApi$requestByTrackMetadata(i11, str7, str6, str4, anonymousClass1);
                                if (objExecute != coroutineSingletons) {
                                    i14 = i11;
                                    i15 = i8;
                                    z2 = z;
                                    httpResponse2 = (HttpResponse) objExecute;
                                    i13 = i15;
                                    z3 = z2;
                                    i12 = i14;
                                    if (httpResponse2 == null) {
                                        Timber.Forest.tag("LyricsPlus");
                                        ConnectionPool.w(new Object[0]);
                                        return null;
                                    }
                                    if (HttpStatusCodeKt.isSuccess(httpResponse2.getStatus())) {
                                        HttpClientCall call = httpResponse2.getCall();
                                        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BinimumLyricsApiResponse.class);
                                        try {
                                            typeReferenceTypeOf2 = Reflection.typeOf(BinimumLyricsApiResponse.class);
                                        } catch (Throwable unused) {
                                            typeReferenceTypeOf2 = null;
                                        }
                                        TypeInfo typeInfo = new TypeInfo((KClass<?>) orCreateKotlinClass, false, (KType) typeReferenceTypeOf2);
                                        anonymousClass1.L$1 = null;
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.L$8 = null;
                                        anonymousClass1.I$0 = i12;
                                        anonymousClass1.Z$0 = z3;
                                        anonymousClass1.I$1 = i13;
                                        anonymousClass1.label = 4;
                                        objExecute = call.bodyNullable(typeInfo, anonymousClass1);
                                        i17 = i13;
                                        z5 = z3;
                                        i16 = i12;
                                        if (objExecute == coroutineSingletons) {
                                        }
                                        if (objExecute != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.metrolist.music.lyrics.BinimumLyricsApiResponse");
                                        }
                                        failure = (BinimumLyricsApiResponse) objExecute;
                                        i5 = i17;
                                        r10 = z5;
                                        i4 = i16;
                                        if (failure instanceof Result.Failure) {
                                            failure = null;
                                        }
                                        BinimumLyricsApiResponse binimumLyricsApiResponse = (BinimumLyricsApiResponse) failure;
                                        if (binimumLyricsApiResponse != null) {
                                            List list = binimumLyricsApiResponse.results;
                                            if (!list.isEmpty()) {
                                                Iterator it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        String str9 = ((BinimumLyricsResult) next).lyricsUrl;
                                                        if (str9 == null || StringsKt.isBlank(str9)) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                ?? r12 = (BinimumLyricsResult) next;
                                                if (r12 != 0) {
                                                    String str10 = r12.lyricsUrl;
                                                    if (str10 == null) {
                                                        str10 = "";
                                                    }
                                                    HttpClient httpClient = (HttpClient) client$delegate.getValue();
                                                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                                                    HttpRequestKt.url(httpRequestBuilder, str10);
                                                    httpRequestBuilder.setMethod(HttpMethod.Get);
                                                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                                                    anonymousClass1.L$1 = null;
                                                    anonymousClass1.L$2 = null;
                                                    anonymousClass1.L$3 = null;
                                                    anonymousClass1.L$8 = r12;
                                                    anonymousClass1.I$0 = i4;
                                                    anonymousClass1.Z$0 = r10;
                                                    anonymousClass1.I$1 = i5;
                                                    anonymousClass1.label = 5;
                                                    objExecute = httpStatement.execute(anonymousClass1);
                                                    i = i5;
                                                    str = r10;
                                                    str2 = i4;
                                                    str3 = r12;
                                                    if (objExecute == coroutineSingletons) {
                                                    }
                                                    obj = (HttpResponse) objExecute;
                                                    String str11 = str;
                                                    i2 = i;
                                                    r9 = str3;
                                                    i3 = str2;
                                                    r11 = str11;
                                                    if (obj instanceof Result.Failure) {
                                                        obj = null;
                                                    }
                                                    httpResponse = (HttpResponse) obj;
                                                    if (httpResponse != null) {
                                                        if (HttpStatusCodeKt.isSuccess(httpResponse.getStatus())) {
                                                            HttpClientCall call2 = httpResponse.getCall();
                                                            ClassReference orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                            try {
                                                                typeReferenceTypeOf = Reflection.typeOf(String.class);
                                                            } catch (Throwable unused2) {
                                                                typeReferenceTypeOf = null;
                                                            }
                                                            TypeInfo typeInfo2 = new TypeInfo((KClass<?>) orCreateKotlinClass2, false, (KType) typeReferenceTypeOf);
                                                            anonymousClass1.L$1 = null;
                                                            anonymousClass1.L$2 = null;
                                                            anonymousClass1.L$3 = null;
                                                            anonymousClass1.L$8 = r9;
                                                            anonymousClass1.I$0 = i3;
                                                            anonymousClass1.Z$0 = r11;
                                                            anonymousClass1.I$1 = i2;
                                                            anonymousClass1.label = 6;
                                                            objExecute = call2.bodyNullable(typeInfo2, anonymousClass1);
                                                            i7 = r9;
                                                            break;
                                                        } else {
                                                            str5 = null;
                                                            r92 = r9;
                                                            if (str5 != null) {
                                                                try {
                                                                    failure3 = StringsKt__IndentKt.parseTTML(str5);
                                                                } catch (Throwable th4) {
                                                                    failure3 = new Result.Failure(th4);
                                                                }
                                                                if (Result.m1866exceptionOrNullimpl(failure3) != null) {
                                                                    Timber.Forest.tag("LyricsPlus");
                                                                    ConnectionPool.w$1(new Object[0]);
                                                                }
                                                                if (failure3 instanceof Result.Failure) {
                                                                    failure3 = null;
                                                                }
                                                                List list2 = (List) failure3;
                                                                if (list2 != null) {
                                                                    if (list2.isEmpty()) {
                                                                        list2 = null;
                                                                    }
                                                                    if (list2 != null) {
                                                                        try {
                                                                            failure4 = StringsKt.trim(StringsKt__IndentKt.toLRC(list2)).toString();
                                                                        } catch (Throwable th5) {
                                                                            failure4 = new Result.Failure(th5);
                                                                        }
                                                                        if (failure4 instanceof Result.Failure) {
                                                                            failure4 = null;
                                                                        }
                                                                        String str12 = (String) failure4;
                                                                        if (str12 != null) {
                                                                            if (StringsKt.isBlank(str12)) {
                                                                                str12 = null;
                                                                            }
                                                                            if (str12 != null) {
                                                                                return new BinimumLyricsFetchResult(str12, StringsKt__StringsJVMKt.equals(r92.timing_type, "word", true));
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                i12 = i11;
                                i13 = i8;
                                z3 = z;
                                if (httpResponse2 == null) {
                                }
                            }
                        }
                    } else {
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.Z$0 = zMatches;
                        anonymousClass1.I$1 = i8;
                        anonymousClass1.label = 3;
                        objExecute = fetchBinimumLyricsApi$requestByTrackMetadata(i, str2, str3, str4, anonymousClass1);
                        if (objExecute != coroutineSingletons) {
                            i9 = i;
                            i10 = i8;
                            z4 = zMatches;
                            httpResponse2 = (HttpResponse) objExecute;
                            i13 = i10;
                            z3 = z4;
                            i12 = i9;
                            if (httpResponse2 == null) {
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                return null;
            case 1:
                int i20 = anonymousClass1.I$1;
                boolean z6 = anonymousClass1.Z$0;
                int i21 = anonymousClass1.I$0;
                str4 = anonymousClass1.L$3;
                String str13 = anonymousClass1.L$2;
                String str14 = anonymousClass1.L$1;
                ResultKt.throwOnFailure(objExecute);
                i8 = i20;
                i11 = i21;
                str7 = str14;
                z = z6;
                str6 = str13;
                httpResponse2 = (HttpResponse) objExecute;
                if (httpResponse2 != null) {
                }
                break;
            case 2:
                int i22 = anonymousClass1.I$1;
                boolean z7 = anonymousClass1.Z$0;
                int i23 = anonymousClass1.I$0;
                ResultKt.throwOnFailure(objExecute);
                i15 = i22;
                z2 = z7;
                i14 = i23;
                httpResponse2 = (HttpResponse) objExecute;
                i13 = i15;
                z3 = z2;
                i12 = i14;
                if (httpResponse2 == null) {
                }
                break;
            case 3:
                int i24 = anonymousClass1.I$1;
                boolean z8 = anonymousClass1.Z$0;
                int i25 = anonymousClass1.I$0;
                ResultKt.throwOnFailure(objExecute);
                i10 = i24;
                z4 = z8;
                i9 = i25;
                httpResponse2 = (HttpResponse) objExecute;
                i13 = i10;
                z3 = z4;
                i12 = i9;
                if (httpResponse2 == null) {
                }
                break;
            case 4:
                int i26 = anonymousClass1.I$1;
                boolean z9 = anonymousClass1.Z$0;
                int i27 = anonymousClass1.I$0;
                ResultKt.throwOnFailure(objExecute);
                i17 = i26;
                z5 = z9;
                i16 = i27;
                if (objExecute != null) {
                }
                break;
            case 5:
                int i28 = anonymousClass1.I$1;
                ?? r102 = anonymousClass1.Z$0;
                int i29 = anonymousClass1.I$0;
                ?? r122 = (BinimumLyricsResult) anonymousClass1.L$8;
                ResultKt.throwOnFailure(objExecute);
                i = i28;
                str = r102;
                str2 = i29;
                str3 = r122;
                obj = (HttpResponse) objExecute;
                String str112 = str;
                i2 = i;
                r9 = str3;
                i3 = str2;
                r11 = str112;
                if (obj instanceof Result.Failure) {
                }
                httpResponse = (HttpResponse) obj;
                if (httpResponse != null) {
                }
                return null;
            case 6:
                ?? r93 = (BinimumLyricsResult) anonymousClass1.L$8;
                ResultKt.throwOnFailure(objExecute);
                i7 = r93;
                if (objExecute == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                failure2 = (String) objExecute;
                i6 = i7;
                if (failure2 instanceof Result.Failure) {
                    failure2 = null;
                }
                str5 = (String) failure2;
                r92 = i6;
                if (str5 != null) {
                }
                return null;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        if (r5 == r4) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchFromUrl(int i, String str, String str2, String str3, String str4, ContinuationImpl continuationImpl) {
        C01571 c01571;
        Object failure;
        TypeReference typeReferenceTypeOf;
        if (continuationImpl instanceof C01571) {
            c01571 = (C01571) continuationImpl;
            int i2 = c01571.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01571.label = i2 - Integer.MIN_VALUE;
            } else {
                c01571 = new C01571(continuationImpl);
            }
        }
        Object objExecute = c01571.result;
        int i3 = c01571.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (i3 == 0) {
            ResultKt.throwOnFailure(objExecute);
            HttpClient httpClient = (HttpClient) client$delegate.getValue();
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
            HttpRequestKt.url(httpRequestBuilder, str + "/v2/lyrics/get");
            UtilsKt.parameter(httpRequestBuilder, LinkHeader.Parameters.Title, str2);
            UtilsKt.parameter(httpRequestBuilder, "artist", str3);
            if (i > 0) {
                UtilsKt.parameter(httpRequestBuilder, "duration", new Integer(i / CIOKt.DEFAULT_HTTP_POOL_SIZE));
            }
            if (str4 != null && !StringsKt.isBlank(str4)) {
                UtilsKt.parameter(httpRequestBuilder, "album", str4);
            }
            httpRequestBuilder.setMethod(HttpMethod.Get);
            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
            c01571.I$0 = i;
            c01571.label = 1;
            objExecute = httpStatement.execute(c01571);
            if (objExecute == coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objExecute);
            if (objExecute == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.metrolist.music.lyrics.LyricsPlusResponse");
            }
            failure = (LyricsPlusResponse) objExecute;
            if (failure instanceof Result.Failure) {
                return failure;
            }
            return null;
        }
        i = c01571.I$0;
        ResultKt.throwOnFailure(objExecute);
        HttpResponse httpResponse = (HttpResponse) objExecute;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
            HttpClientCall call = httpResponse.getCall();
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LyricsPlusResponse.class);
            try {
                typeReferenceTypeOf = Reflection.typeOf(LyricsPlusResponse.class);
            } catch (Throwable unused) {
                typeReferenceTypeOf = null;
            }
            TypeInfo typeInfo = new TypeInfo((KClass<?>) orCreateKotlinClass, false, (KType) typeReferenceTypeOf);
            c01571.I$0 = i;
            c01571.label = 2;
            objExecute = call.bodyNullable(typeInfo, c01571);
        } else {
            failure = null;
            if (failure instanceof Result.Failure) {
            }
        }
    }

    /* JADX WARN: Path cross not found for [B:25:0x0063, B:34:0x0094], limit reached: 73 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c6 -> B:61:0x00ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchLyrics(int i, String str, String str2, String str3, ContinuationImpl continuationImpl) {
        C01581 c01581;
        List listPlus;
        Iterator it;
        int i2;
        String str4;
        String str5;
        String str6;
        C01581 c015812;
        List list;
        if (continuationImpl instanceof C01581) {
            c01581 = (C01581) continuationImpl;
            int i3 = c01581.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01581.label = i3 - Integer.MIN_VALUE;
            } else {
                c01581 = new C01581(continuationImpl);
            }
        }
        Object obj = c01581.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = c01581.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (StringsKt.isBlank(str) || StringsKt.isBlank(str2)) {
                Timber.Forest.tag("LyricsPlus");
                ConnectionPool.d(new Object[0]);
                return null;
            }
            String str7 = lastWorkingServer;
            if (str7 != null) {
                List list2 = baseUrls;
                if (list2.contains(str7)) {
                    List listListOf = CollectionsKt__IterablesKt.listOf(str7);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list2) {
                        if (!Intrinsics.areEqual((String) obj3, str7)) {
                            arrayList.add(obj3);
                        }
                    }
                    listPlus = CollectionsKt.plus((Iterable) arrayList, (Collection) listListOf);
                }
                it = listPlus.iterator();
                i2 = i;
                str4 = str;
                str5 = str2;
                str6 = str3;
                c015812 = c01581;
                while (it.hasNext()) {
                }
                return null;
            }
            listPlus = baseUrls;
            it = listPlus.iterator();
            i2 = i;
            str4 = str;
            str5 = str2;
            str6 = str3;
            c015812 = c01581;
            while (it.hasNext()) {
            }
            return null;
        }
        if (i4 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i5 = c01581.I$0;
        String str8 = c01581.L$4;
        Iterator it2 = c01581.L$3;
        String str9 = c01581.L$2;
        String str10 = c01581.L$1;
        String str11 = c01581.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            str5 = str10;
            str4 = str11;
            c015812 = c01581;
            str6 = str9;
        } catch (Exception unused) {
            str5 = str10;
            str4 = str11;
            c015812 = c01581;
            it = it2;
            str6 = str9;
            i2 = i5;
            Timber.Forest.tag("LyricsPlus");
            ConnectionPool.d$1(new Object[0]);
            while (it.hasNext()) {
            }
            return null;
        }
        try {
        } catch (Exception unused2) {
            it = it2;
            i2 = i5;
            Timber.Forest.tag("LyricsPlus");
            ConnectionPool.d$1(new Object[0]);
            while (it.hasNext()) {
            }
            return null;
        }
        LyricsPlusResponse lyricsPlusResponse = (LyricsPlusResponse) obj;
        if (lyricsPlusResponse != null && (list = lyricsPlusResponse.lyrics) != null && !list.isEmpty()) {
            lastWorkingServer = str8;
            return lyricsPlusResponse;
        }
        it = it2;
        i2 = i5;
        while (it.hasNext()) {
            String str12 = (String) it.next();
            try {
                c015812.L$0 = str4;
                c015812.L$1 = str5;
                c015812.L$2 = str6;
                c015812.L$3 = it;
                c015812.L$4 = str12;
                c015812.I$0 = i2;
                c015812.label = 1;
                Object objFetchFromUrl = fetchFromUrl(i2, str12, str4, str5, str6, c015812);
                if (objFetchFromUrl == obj2) {
                    return obj2;
                }
                i5 = i2;
                str8 = str12;
                it2 = it;
                obj = objFetchFromUrl;
                LyricsPlusResponse lyricsPlusResponse2 = (LyricsPlusResponse) obj;
                if (lyricsPlusResponse2 != null) {
                    lastWorkingServer = str8;
                    return lyricsPlusResponse2;
                }
                it = it2;
                i2 = i5;
                while (it.hasNext()) {
                }
            } catch (Exception unused3) {
                Timber.Forest.tag("LyricsPlus");
                ConnectionPool.d$1(new Object[0]);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // com.metrolist.music.lyrics.LyricsProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAllLyrics(Context context, String str, String str2, String str3, int i, String str4, Function1 function1, Continuation continuation) {
        C01591 c01591;
        Object objMo1450getLyricsbMdYcbs;
        Function1 function12;
        if (continuation instanceof C01591) {
            c01591 = (C01591) continuation;
            int i2 = c01591.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01591.label = i2 - Integer.MIN_VALUE;
            } else {
                c01591 = new C01591((ContinuationImpl) continuation);
            }
        }
        C01591 c015912 = c01591;
        Object obj = c015912.result;
        int i3 = c015912.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            c015912.L$5 = function1;
            c015912.label = 1;
            objMo1450getLyricsbMdYcbs = mo1450getLyricsbMdYcbs(context, str, str2, str3, i, str4, c015912);
            Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objMo1450getLyricsbMdYcbs == obj2) {
                return obj2;
            }
            function12 = function1;
        } else {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function12 = c015912.L$5;
            ResultKt.throwOnFailure(obj);
            objMo1450getLyricsbMdYcbs = ((Result) obj).value;
        }
        if (!(objMo1450getLyricsbMdYcbs instanceof Result.Failure)) {
            function12.invoke((String) objMo1450getLyricsbMdYcbs);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0 A[Catch: all -> 0x00cf, TryCatch #0 {all -> 0x00cf, blocks: (B:14:0x002f, B:36:0x009f, B:38:0x00aa, B:41:0x00b0, B:42:0x00b2, B:45:0x00bc, B:47:0x00c2, B:50:0x00c7, B:51:0x00ce, B:19:0x0044, B:26:0x0075, B:28:0x007a, B:30:0x007e, B:32:0x0081, B:22:0x0052), top: B:55:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2 A[Catch: all -> 0x00cf, TryCatch #0 {all -> 0x00cf, blocks: (B:14:0x002f, B:36:0x009f, B:38:0x00aa, B:41:0x00b0, B:42:0x00b2, B:45:0x00bc, B:47:0x00c2, B:50:0x00c7, B:51:0x00ce, B:19:0x0044, B:26:0x0075, B:28:0x007a, B:30:0x007e, B:32:0x0081, B:22:0x0052), top: B:55:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7 A[Catch: all -> 0x00cf, TryCatch #0 {all -> 0x00cf, blocks: (B:14:0x002f, B:36:0x009f, B:38:0x00aa, B:41:0x00b0, B:42:0x00b2, B:45:0x00bc, B:47:0x00c2, B:50:0x00c7, B:51:0x00ce, B:19:0x0044, B:26:0x0075, B:28:0x007a, B:30:0x007e, B:32:0x0081, B:22:0x0052), top: B:55:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // com.metrolist.music.lyrics.LyricsProvider
    /* renamed from: getLyrics-bMdYcbs */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo1450getLyricsbMdYcbs(Context context, String str, String str2, String str3, int i, String str4, ContinuationImpl continuationImpl) {
        LyricsPlusProvider$getLyrics$1 lyricsPlusProvider$getLyrics$1;
        String str5;
        String str6;
        int i2;
        String str7;
        LyricsPlusProvider lyricsPlusProvider;
        BinimumLyricsFetchResult binimumLyricsFetchResult;
        LyricsPlusResponse lyricsPlusResponse;
        String strConvertToLrc;
        if (continuationImpl instanceof LyricsPlusProvider$getLyrics$1) {
            lyricsPlusProvider$getLyrics$1 = (LyricsPlusProvider$getLyrics$1) continuationImpl;
            int i3 = lyricsPlusProvider$getLyrics$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lyricsPlusProvider$getLyrics$1.label = i3 - Integer.MIN_VALUE;
            } else {
                lyricsPlusProvider$getLyrics$1 = new LyricsPlusProvider$getLyrics$1(this, continuationImpl);
            }
        }
        LyricsPlusProvider$getLyrics$1 lyricsPlusProvider$getLyrics$12 = lyricsPlusProvider$getLyrics$1;
        Object objFetchBinimumLyricsApi = lyricsPlusProvider$getLyrics$12.result;
        int i4 = lyricsPlusProvider$getLyrics$12.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objFetchBinimumLyricsApi);
                lyricsPlusProvider$getLyrics$12.L$2 = str2;
                lyricsPlusProvider$getLyrics$12.L$3 = str3;
                lyricsPlusProvider$getLyrics$12.L$4 = str4;
                lyricsPlusProvider$getLyrics$12.L$5 = this;
                lyricsPlusProvider$getLyrics$12.I$0 = i;
                lyricsPlusProvider$getLyrics$12.label = 1;
                objFetchBinimumLyricsApi = fetchBinimumLyricsApi(i, str, str2, str3, str4, lyricsPlusProvider$getLyrics$12);
                if (objFetchBinimumLyricsApi == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str5 = str2;
                str6 = str3;
                i2 = i;
                str7 = str4;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    binimumLyricsFetchResult = lyricsPlusProvider$getLyrics$12.L$6;
                    lyricsPlusProvider = lyricsPlusProvider$getLyrics$12.L$5;
                    ResultKt.throwOnFailure(objFetchBinimumLyricsApi);
                    lyricsPlusResponse = (LyricsPlusResponse) objFetchBinimumLyricsApi;
                    lyricsPlusProvider.getClass();
                    strConvertToLrc = convertToLrc(lyricsPlusResponse);
                    if (binimumLyricsFetchResult != null && !binimumLyricsFetchResult.isWordSync) {
                        if (StringsKt__StringsJVMKt.equals(lyricsPlusResponse != null ? lyricsPlusResponse.type : null, "Word", true) || strConvertToLrc == null || StringsKt.isBlank(strConvertToLrc)) {
                            strConvertToLrc = binimumLyricsFetchResult.lrc;
                        }
                    }
                    if (strConvertToLrc == null) {
                        return strConvertToLrc;
                    }
                    throw new IllegalStateException("Lyrics unavailable");
                }
                int i5 = lyricsPlusProvider$getLyrics$12.I$0;
                LyricsPlusProvider lyricsPlusProvider2 = lyricsPlusProvider$getLyrics$12.L$5;
                String str8 = lyricsPlusProvider$getLyrics$12.L$4;
                str6 = lyricsPlusProvider$getLyrics$12.L$3;
                String str9 = lyricsPlusProvider$getLyrics$12.L$2;
                ResultKt.throwOnFailure(objFetchBinimumLyricsApi);
                i2 = i5;
                this = lyricsPlusProvider2;
                str5 = str9;
                str7 = str8;
            }
            BinimumLyricsFetchResult binimumLyricsFetchResult2 = (BinimumLyricsFetchResult) objFetchBinimumLyricsApi;
            if (binimumLyricsFetchResult2 != null && binimumLyricsFetchResult2.isWordSync) {
                return binimumLyricsFetchResult2.lrc;
            }
            lyricsPlusProvider$getLyrics$12.L$2 = null;
            lyricsPlusProvider$getLyrics$12.L$3 = null;
            lyricsPlusProvider$getLyrics$12.L$4 = null;
            lyricsPlusProvider$getLyrics$12.L$5 = this;
            lyricsPlusProvider$getLyrics$12.L$6 = binimumLyricsFetchResult2;
            lyricsPlusProvider$getLyrics$12.I$0 = i2;
            lyricsPlusProvider$getLyrics$12.label = 2;
            objFetchBinimumLyricsApi = this.fetchLyrics(i2, str5, str6, str7, lyricsPlusProvider$getLyrics$12);
            if (objFetchBinimumLyricsApi != coroutineSingletons) {
                lyricsPlusProvider = this;
                binimumLyricsFetchResult = binimumLyricsFetchResult2;
                lyricsPlusResponse = (LyricsPlusResponse) objFetchBinimumLyricsApi;
                lyricsPlusProvider.getClass();
                strConvertToLrc = convertToLrc(lyricsPlusResponse);
                if (binimumLyricsFetchResult != null) {
                    if (StringsKt__StringsJVMKt.equals(lyricsPlusResponse != null ? lyricsPlusResponse.type : null, "Word", true)) {
                        strConvertToLrc = binimumLyricsFetchResult.lrc;
                    }
                }
                if (strConvertToLrc == null) {
                }
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            return new Result.Failure(th);
        }
    }

    @Override // com.metrolist.music.lyrics.LyricsProvider
    public final String getName() {
        return "LyricsPlus";
    }

    @Override // com.metrolist.music.lyrics.LyricsProvider
    public final boolean isEnabled(Context context) {
        Boolean bool = (Boolean) com.metrolist.music.utils.UtilsKt.get(com.metrolist.music.utils.UtilsKt.getDataStore(context), PreferenceKeysKt.EnableLyricsPlus);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
