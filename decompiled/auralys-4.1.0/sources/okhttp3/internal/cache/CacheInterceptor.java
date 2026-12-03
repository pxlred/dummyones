package okhttp3.internal.cache;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Latch;
import androidx.room.concurrent.FileLock;
import dagger.hilt.EntryPoints;
import io.ktor.http.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.text.CharsKt;
import kotlin.text.HexFormatKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.uuid.UuidKt;
import okhttp3.Cache;
import okhttp3.CacheControl;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.ResponseBody$Companion$asResponseBody$1;
import okhttp3.TrailersSource;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.http.DateFormattingKt;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSink;
import okio.Okio__OkioKt;
import okio.RealBufferedSink;
import okio.RealBufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class CacheInterceptor implements Interceptor {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010c A[EDGE_INSN: B:34:0x010c->B:35:0x010d BREAK  A[LOOP:3: B:26:0x00d9->B:317:?]] */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(RealInterceptorChain realInterceptorChain) throws NumberFormatException {
        Response response;
        int i;
        long j;
        long time;
        Date httpDateOrNull;
        Date httpDateOrNull2;
        Date httpDateOrNull3;
        String str;
        String str2;
        String str3;
        FileLock fileLock;
        String str4;
        String str5;
        long j2;
        long jMax;
        long j3;
        long time2;
        String string;
        int i2;
        long j4;
        long millis;
        String str6;
        String str7;
        int i3;
        Response response2;
        final Cache.RealCacheRequest realCacheRequest;
        Latch latchEdit;
        Latch latchEdit2;
        DiskLruCache.Snapshot snapshot;
        String str8;
        Headers headers;
        HttpUrl httpUrl;
        Request request;
        Protocol.Companion companion;
        Protocol protocol;
        int i4;
        String str9;
        Headers.Builder builderCommonNewBuilder;
        Cache.CacheResponseBody cacheResponseBody;
        Handshake handshake;
        long j5;
        long j6;
        Cache cache = realInterceptorChain.cache;
        if (cache != null) {
            Request request2 = realInterceptorChain.request;
            request2.getClass();
            HttpUrl httpUrl2 = request2.url;
            try {
                snapshot = cache.cache.get(CharsKt.key(httpUrl2));
            } catch (IOException unused) {
            }
            if (snapshot == null) {
                response = null;
                break;
            }
            try {
                Cache.Entry entry = new Cache.Entry((Source) snapshot.sources.get(0));
                str8 = entry.requestMethod;
                headers = entry.varyHeaders;
                httpUrl = entry.url;
                Headers headers2 = entry.responseHeaders;
                String str10 = headers2.get(HttpHeaders.ContentType);
                String str11 = headers2.get(HttpHeaders.ContentLength);
                httpUrl.getClass();
                headers.getClass();
                str8.getClass();
                Request.Builder builder = new Request.Builder();
                builder.url = httpUrl;
                builder.headers = EntryPoints.commonNewBuilder(headers);
                builder.method(!str8.equals("\u0000") ? str8 : "GET", null);
                request = new Request(builder);
                ResponseBody$Companion$asResponseBody$1 responseBody$Companion$asResponseBody$1 = ResponseBody.EMPTY;
                companion = TrailersSource.EMPTY;
                new Headers.Builder((byte) 0);
                protocol = entry.protocol;
                protocol.getClass();
                i4 = entry.code;
                str9 = entry.message;
                str9.getClass();
                builderCommonNewBuilder = EntryPoints.commonNewBuilder(headers2);
                cacheResponseBody = new Cache.CacheResponseBody(snapshot, str10, str11);
                handshake = entry.handshake;
                j5 = entry.sentRequestMillis;
                j6 = entry.receivedResponseMillis;
            } catch (IOException unused2) {
                _UtilCommonKt.closeQuietly(snapshot);
            }
            if (i4 < 0) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m((Object) IntIntPair$$ExternalSyntheticOutline0.m(i4, "code < 0: "));
                return null;
            }
            response = new Response(request, protocol, str9, i4, handshake, EntryPoints.commonBuild(builderCommonNewBuilder), cacheResponseBody, null, null, null, null, j5, j6, null, companion);
            if (httpUrl.equals(httpUrl2) && str8.equals(request2.method)) {
                Set<String> setVaryFields = CharsKt.varyFields(response.headers);
                if (!(setVaryFields instanceof Collection) || !setVaryFields.isEmpty()) {
                    for (String str12 : setVaryFields) {
                        if (!headers.values(str12).equals(request2.headers.values(str12))) {
                        }
                    }
                }
            }
            _UtilCommonKt.closeQuietly(response.body);
            response = null;
            break;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Request request3 = realInterceptorChain.request;
        request3.getClass();
        if (response != null) {
            j = response.sentRequestAtMillis;
            time = response.receivedResponseAtMillis;
            Headers headers3 = response.headers;
            int size = headers3.size();
            httpDateOrNull = null;
            httpDateOrNull2 = null;
            httpDateOrNull3 = null;
            str = null;
            str2 = null;
            str3 = null;
            int nonNegativeInt = -1;
            for (int i5 = 0; i5 < size; i5++) {
                String strCommonName = EntryPoints.commonName(headers3, i5);
                String strCommonValue = EntryPoints.commonValue(headers3, i5);
                if (strCommonName.equalsIgnoreCase(HttpHeaders.Date)) {
                    httpDateOrNull3 = DateFormattingKt.toHttpDateOrNull(strCommonValue);
                    str3 = strCommonValue;
                } else if (strCommonName.equalsIgnoreCase(HttpHeaders.Expires)) {
                    httpDateOrNull = DateFormattingKt.toHttpDateOrNull(strCommonValue);
                } else if (strCommonName.equalsIgnoreCase(HttpHeaders.LastModified)) {
                    httpDateOrNull2 = DateFormattingKt.toHttpDateOrNull(strCommonValue);
                    str2 = strCommonValue;
                } else if (strCommonName.equalsIgnoreCase(HttpHeaders.ETag)) {
                    str = strCommonValue;
                } else if (strCommonName.equalsIgnoreCase(HttpHeaders.Age)) {
                    nonNegativeInt = _UtilCommonKt.toNonNegativeInt(-1, strCommonValue);
                }
            }
            i = nonNegativeInt;
        } else {
            i = -1;
            j = 0;
            time = 0;
            httpDateOrNull = null;
            httpDateOrNull2 = null;
            httpDateOrNull3 = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (response == null) {
            fileLock = new FileLock(request3, (Object) null);
        } else {
            HttpUrl httpUrl3 = request3.url;
            Headers headers4 = request3.headers;
            if (!(httpUrl3.isHttps() && response.handshake == null) && HexFormatKt.isCacheable(response, request3)) {
                CacheControl cacheControl = request3.lazyCacheControl;
                if (cacheControl == null) {
                    int i6 = CacheControl.$r8$clinit;
                    cacheControl = HexFormatKt.parse(request3.headers);
                    request3.lazyCacheControl = cacheControl;
                }
                if (!cacheControl.noCache && headers4.get(HttpHeaders.IfModifiedSince) == null && headers4.get(HttpHeaders.IfNoneMatch) == null) {
                    CacheControl cacheControl2 = response.cacheControl();
                    if (httpDateOrNull3 != null) {
                        long time3 = httpDateOrNull3.getTime();
                        str4 = HttpHeaders.IfNoneMatch;
                        str5 = HttpHeaders.IfModifiedSince;
                        long j7 = time - time3;
                        j2 = j;
                        jMax = Math.max(0L, j7);
                    } else {
                        str4 = HttpHeaders.IfNoneMatch;
                        str5 = HttpHeaders.IfModifiedSince;
                        j2 = j;
                        jMax = 0;
                    }
                    if (i != -1) {
                        jMax = Math.max(jMax, timeUnit.toMillis(i));
                    }
                    long jMax2 = jMax + Math.max(0L, time - j2) + Math.max(0L, jCurrentTimeMillis - time);
                    int i7 = response.cacheControl().maxAgeSeconds;
                    if (i7 != -1) {
                        time2 = timeUnit.toMillis(i7);
                    } else if (httpDateOrNull != null) {
                        if (httpDateOrNull3 != null) {
                            time = httpDateOrNull3.getTime();
                        }
                        time2 = httpDateOrNull.getTime() - time;
                        if (time2 <= 0) {
                            time2 = 0;
                        }
                    } else if (httpDateOrNull2 == null) {
                        j3 = 0;
                        time2 = j3;
                        i2 = cacheControl.maxAgeSeconds;
                        if (i2 != -1) {
                            time2 = Math.min(time2, timeUnit.toMillis(i2));
                        }
                        int i8 = cacheControl.minFreshSeconds;
                        long millis2 = i8 == -1 ? timeUnit.toMillis(i8) : j3;
                        if (!cacheControl2.mustRevalidate || (i3 = cacheControl.maxStaleSeconds) == -1) {
                            j4 = jMax2;
                            millis = j3;
                        } else {
                            j4 = jMax2;
                            millis = timeUnit.toMillis(i3);
                        }
                        if (cacheControl2.noCache) {
                            long j8 = j4 + millis2;
                            if (j8 < millis + time2) {
                                Response.Builder builderNewBuilder = response.newBuilder();
                                if (j8 >= time2) {
                                    Headers.Builder builder2 = builderNewBuilder.headers;
                                    builder2.getClass();
                                    EntryPoints.headersCheckName(HttpHeaders.Warning);
                                    EntryPoints.headersCheckValue("110 HttpURLConnection \"Response is stale\"", HttpHeaders.Warning);
                                    EntryPoints.commonAddLenient(builder2, HttpHeaders.Warning, "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (j4 > 86400000 && response.cacheControl().maxAgeSeconds == -1 && httpDateOrNull == null) {
                                    Headers.Builder builder3 = builderNewBuilder.headers;
                                    builder3.getClass();
                                    EntryPoints.headersCheckName(HttpHeaders.Warning);
                                    EntryPoints.headersCheckValue("113 HttpURLConnection \"Heuristic expiration\"", HttpHeaders.Warning);
                                    EntryPoints.commonAddLenient(builder3, HttpHeaders.Warning, "113 HttpURLConnection \"Heuristic expiration\"");
                                }
                                fileLock = new FileLock((Object) null, builderNewBuilder.build());
                            } else {
                                if (str != null) {
                                    str7 = str4;
                                    str6 = str;
                                } else {
                                    if (httpDateOrNull2 != null) {
                                        str6 = str2;
                                    } else if (httpDateOrNull3 != null) {
                                        str6 = str3;
                                    } else {
                                        fileLock = new FileLock(request3, (Object) null);
                                    }
                                    str7 = str5;
                                }
                                Headers.Builder builderCommonNewBuilder2 = EntryPoints.commonNewBuilder(headers4);
                                str6.getClass();
                                EntryPoints.commonAddLenient(builderCommonNewBuilder2, str7, str6);
                                Request.Builder builderNewBuilder2 = request3.newBuilder();
                                builderNewBuilder2.headers = EntryPoints.commonNewBuilder(EntryPoints.commonBuild(builderCommonNewBuilder2));
                                fileLock = new FileLock(new Request(builderNewBuilder2), response);
                            }
                        }
                    } else {
                        List list = response.request.url.queryNamesAndValues;
                        if (list == null) {
                            string = null;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            Okio__OkioKt.toQueryString(sb, list);
                            string = sb.toString();
                        }
                        if (string == null) {
                            long time4 = (httpDateOrNull3 != null ? httpDateOrNull3.getTime() : j2) - httpDateOrNull2.getTime();
                            j3 = 0;
                            if (time4 > 0) {
                                time2 = time4 / 10;
                            }
                            i2 = cacheControl.maxAgeSeconds;
                            if (i2 != -1) {
                            }
                            int i82 = cacheControl.minFreshSeconds;
                            if (i82 == -1) {
                            }
                            if (cacheControl2.mustRevalidate) {
                                j4 = jMax2;
                                millis = j3;
                                if (cacheControl2.noCache) {
                                }
                            }
                        }
                        time2 = j3;
                        i2 = cacheControl.maxAgeSeconds;
                        if (i2 != -1) {
                        }
                        int i822 = cacheControl.minFreshSeconds;
                        if (i822 == -1) {
                        }
                        if (cacheControl2.mustRevalidate) {
                        }
                    }
                    j3 = 0;
                    i2 = cacheControl.maxAgeSeconds;
                    if (i2 != -1) {
                    }
                    int i8222 = cacheControl.minFreshSeconds;
                    if (i8222 == -1) {
                    }
                    if (cacheControl2.mustRevalidate) {
                    }
                } else {
                    fileLock = new FileLock(request3, (Object) null);
                }
            } else {
                fileLock = new FileLock(request3, (Object) null);
            }
        }
        if (((Request) fileLock.lockFilename) == null) {
            response2 = null;
        } else {
            CacheControl cacheControl3 = request3.lazyCacheControl;
            if (cacheControl3 == null) {
                int i9 = CacheControl.$r8$clinit;
                cacheControl3 = HexFormatKt.parse(request3.headers);
                request3.lazyCacheControl = cacheControl3;
            }
            if (cacheControl3.onlyIfCached) {
                response2 = null;
                fileLock = new FileLock((Object) null, (Object) null);
            }
        }
        Request request4 = (Request) fileLock.lockFilename;
        Response response3 = (Response) fileLock.lockChannel;
        if (cache != null) {
            synchronized (cache) {
            }
        }
        if (response != null && response3 == null) {
            _UtilCommonKt.closeQuietly(response.body);
        }
        if (request4 == null && response3 == null) {
            ResponseBody$Companion$asResponseBody$1 responseBody$Companion$asResponseBody$12 = ResponseBody.EMPTY;
            Protocol.Companion companion2 = TrailersSource.EMPTY;
            ArrayList arrayList = new ArrayList(20);
            Request request5 = realInterceptorChain.request;
            request5.getClass();
            Response response4 = new Response(request5, Protocol.HTTP_1_1, "Unsatisfiable Request (only-if-cached)", 504, null, new Headers((String[]) arrayList.toArray(new String[0])), responseBody$Companion$asResponseBody$12, null, null, null, null, -1L, System.currentTimeMillis(), null, companion2);
            realInterceptorChain.call.eventListener.getClass();
            return response4;
        }
        if (request4 == null) {
            response3.getClass();
            Response.Builder builderNewBuilder3 = response3.newBuilder();
            Response responseStripBody = UuidKt.stripBody(response3);
            Response.Builder.checkSupportResponse("cacheResponse", responseStripBody);
            builderNewBuilder3.cacheResponse = responseStripBody;
            Response responseBuild = builderNewBuilder3.build();
            realInterceptorChain.call.eventListener.getClass();
            return responseBuild;
        }
        if (response3 != null || cache != null) {
            realInterceptorChain.call.eventListener.getClass();
        }
        try {
            Response responseProceed = realInterceptorChain.proceed(request4);
            if (response3 != null) {
                if (responseProceed.code == 304) {
                    Response.Builder builderNewBuilder4 = response3.newBuilder();
                    Headers headers5 = response3.headers;
                    Headers headers6 = responseProceed.headers;
                    ArrayList arrayList2 = new ArrayList(20);
                    int size2 = headers5.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        String strCommonName2 = EntryPoints.commonName(headers5, i10);
                        String strCommonValue2 = EntryPoints.commonValue(headers5, i10);
                        if ((!HttpHeaders.Warning.equalsIgnoreCase(strCommonName2) || !StringsKt__StringsJVMKt.startsWith(strCommonValue2, "1", false)) && (HttpHeaders.ContentLength.equalsIgnoreCase(strCommonName2) || HttpHeaders.ContentEncoding.equalsIgnoreCase(strCommonName2) || HttpHeaders.ContentType.equalsIgnoreCase(strCommonName2) || !CharsKt.isEndToEnd(strCommonName2) || headers6.get(strCommonName2) == null)) {
                            arrayList2.add(strCommonName2);
                            arrayList2.add(StringsKt.trim(strCommonValue2).toString());
                        }
                    }
                    int size3 = headers6.size();
                    for (int i11 = 0; i11 < size3; i11++) {
                        String strCommonName3 = EntryPoints.commonName(headers6, i11);
                        if (!HttpHeaders.ContentLength.equalsIgnoreCase(strCommonName3) && !HttpHeaders.ContentEncoding.equalsIgnoreCase(strCommonName3) && !HttpHeaders.ContentType.equalsIgnoreCase(strCommonName3) && CharsKt.isEndToEnd(strCommonName3)) {
                            String strCommonValue3 = EntryPoints.commonValue(headers6, i11);
                            arrayList2.add(strCommonName3);
                            arrayList2.add(StringsKt.trim(strCommonValue3).toString());
                        }
                    }
                    builderNewBuilder4.headers = EntryPoints.commonNewBuilder(new Headers((String[]) arrayList2.toArray(new String[0])));
                    builderNewBuilder4.sentRequestAtMillis = responseProceed.sentRequestAtMillis;
                    builderNewBuilder4.receivedResponseAtMillis = responseProceed.receivedResponseAtMillis;
                    Response responseStripBody2 = UuidKt.stripBody(response3);
                    Response.Builder.checkSupportResponse("cacheResponse", responseStripBody2);
                    builderNewBuilder4.cacheResponse = responseStripBody2;
                    Response responseStripBody3 = UuidKt.stripBody(responseProceed);
                    Response.Builder.checkSupportResponse("networkResponse", responseStripBody3);
                    builderNewBuilder4.networkResponse = responseStripBody3;
                    Response responseBuild2 = builderNewBuilder4.build();
                    responseProceed.body.close();
                    cache.getClass();
                    synchronized (cache) {
                    }
                    Cache.Entry entry2 = new Cache.Entry(responseBuild2);
                    ResponseBody responseBody = response3.body;
                    responseBody.getClass();
                    DiskLruCache.Snapshot snapshot2 = ((Cache.CacheResponseBody) responseBody).snapshot;
                    try {
                        latchEdit2 = snapshot2.this$0.edit(snapshot2.sequenceNumber, snapshot2.key);
                        if (latchEdit2 != 0) {
                            try {
                                entry2.writeTo(latchEdit2);
                                latchEdit2.commit();
                            } catch (IOException unused3) {
                                if (latchEdit2 != 0) {
                                    try {
                                        latchEdit2.abort();
                                    } catch (IOException unused4) {
                                    }
                                }
                                realInterceptorChain.call.eventListener.getClass();
                                return responseBuild2;
                            }
                        }
                    } catch (IOException unused5) {
                        latchEdit2 = response2;
                    }
                    realInterceptorChain.call.eventListener.getClass();
                    return responseBuild2;
                }
                _UtilCommonKt.closeQuietly(response3.body);
            }
            Response.Builder builderNewBuilder5 = responseProceed.newBuilder();
            Response responseStripBody4 = response3 != null ? UuidKt.stripBody(response3) : response2;
            Response.Builder.checkSupportResponse("cacheResponse", responseStripBody4);
            builderNewBuilder5.cacheResponse = responseStripBody4;
            Response responseStripBody5 = UuidKt.stripBody(responseProceed);
            Response.Builder.checkSupportResponse("networkResponse", responseStripBody5);
            builderNewBuilder5.networkResponse = responseStripBody5;
            Response responseBuild3 = builderNewBuilder5.build();
            if (cache != null) {
                if (okhttp3.internal.http.HttpHeaders.promisesBody(responseBuild3) && HexFormatKt.isCacheable(responseBuild3, request4)) {
                    Response.Builder builderNewBuilder6 = responseBuild3.newBuilder();
                    builderNewBuilder6.request = request4;
                    Response responseBuild4 = builderNewBuilder6.build();
                    Request request6 = responseBuild4.request;
                    String str13 = request6.method;
                    if (!Okio__OkioKt.invalidatesCache(str13)) {
                        if (str13.equals("GET") && !CharsKt.varyFields(responseBuild4.headers).contains("*")) {
                            Cache.Entry entry3 = new Cache.Entry(responseBuild4);
                            try {
                                DiskLruCache diskLruCache = cache.cache;
                                String strKey = CharsKt.key(request6.url);
                                Regex regex = DiskLruCache.LEGAL_KEY_PATTERN;
                                latchEdit = diskLruCache.edit(-1L, strKey);
                            } catch (IOException unused6) {
                                latchEdit = response2;
                            }
                            if (latchEdit == 0) {
                                realCacheRequest = response2;
                            } else {
                                try {
                                    entry3.writeTo(latchEdit);
                                    Cache.RealCacheRequest realCacheRequest2 = new Cache.RealCacheRequest();
                                    realCacheRequest2.this$0 = cache;
                                    realCacheRequest2.editor = latchEdit;
                                    Sink sinkNewSink = latchEdit.newSink(1);
                                    realCacheRequest2.cacheOut = sinkNewSink;
                                    realCacheRequest2.body = new ForwardingSink(sinkNewSink) { // from class: okhttp3.Cache.RealCacheRequest.1
                                        public final /* synthetic */ RealCacheRequest this$1;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public AnonymousClass1(RealCacheRequest realCacheRequest22, Sink sinkNewSink2) {
                                            super(sinkNewSink2);
                                            realCacheRequest = realCacheRequest22;
                                        }

                                        @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                                        public final void close() {
                                            Cache cache2 = cache;
                                            RealCacheRequest realCacheRequest3 = realCacheRequest;
                                            synchronized (cache2) {
                                                if (realCacheRequest3.done) {
                                                    return;
                                                }
                                                realCacheRequest3.done = true;
                                                super.close();
                                                ((Latch) realCacheRequest.editor).commit();
                                            }
                                        }
                                    };
                                    realCacheRequest = realCacheRequest22;
                                } catch (IOException unused7) {
                                    if (latchEdit != 0) {
                                        latchEdit.abort();
                                    }
                                    realCacheRequest = response2;
                                    if (realCacheRequest != 0) {
                                    }
                                    if (response3 != null) {
                                    }
                                    return responseBuild3;
                                }
                            }
                        }
                        if (realCacheRequest != 0) {
                            Cache.RealCacheRequest.AnonymousClass1 anonymousClass1 = (Cache.RealCacheRequest.AnonymousClass1) realCacheRequest.body;
                            final BufferedSource bufferedSourceSource = responseBuild3.body.source();
                            final RealBufferedSink realBufferedSinkBuffer = Okio__OkioKt.buffer(anonymousClass1);
                            Source source = new Source() { // from class: okhttp3.internal.cache.CacheInterceptor$cacheWritingResponse$cacheWritingSource$1
                                public boolean cacheRequestClosed;

                                @Override // java.io.Closeable, java.lang.AutoCloseable
                                public final void close() throws IOException {
                                    boolean zSkipAll;
                                    if (!this.cacheRequestClosed) {
                                        TimeZone timeZone = _UtilJvmKt.UTC;
                                        TimeUnit.MILLISECONDS.getClass();
                                        try {
                                            zSkipAll = _UtilJvmKt.skipAll(this, 100);
                                        } catch (IOException unused8) {
                                            zSkipAll = false;
                                        }
                                        if (!zSkipAll) {
                                            this.cacheRequestClosed = true;
                                            realCacheRequest.abort();
                                        }
                                    }
                                    bufferedSourceSource.close();
                                }

                                @Override // okio.Source
                                public final long read(Buffer buffer, long j9) throws IOException {
                                    buffer.getClass();
                                    try {
                                        long j10 = bufferedSourceSource.read(buffer, j9);
                                        RealBufferedSink realBufferedSink = realBufferedSinkBuffer;
                                        if (j10 != -1) {
                                            buffer.copyTo(realBufferedSink.bufferField, buffer.size - j10, j10);
                                            realBufferedSink.emitCompleteSegments();
                                            return j10;
                                        }
                                        if (!this.cacheRequestClosed) {
                                            this.cacheRequestClosed = true;
                                            realBufferedSink.close();
                                        }
                                        return -1L;
                                    } catch (IOException e) {
                                        if (this.cacheRequestClosed) {
                                            throw e;
                                        }
                                        this.cacheRequestClosed = true;
                                        realCacheRequest.abort();
                                        throw e;
                                    }
                                }

                                @Override // okio.Source
                                public final Timeout timeout() {
                                    return bufferedSourceSource.timeout();
                                }
                            };
                            String strHeader$default = Response.header$default(HttpHeaders.ContentType, responseBuild3);
                            long jContentLength = responseBuild3.body.contentLength();
                            Response.Builder builderNewBuilder7 = responseBuild3.newBuilder();
                            builderNewBuilder7.body = new RealResponseBody(strHeader$default, jContentLength, new RealBufferedSource(source));
                            responseBuild3 = builderNewBuilder7.build();
                        }
                        if (response3 != null) {
                            realInterceptorChain.call.eventListener.getClass();
                        }
                        return responseBuild3;
                    }
                    cache.remove$okhttp(request6);
                    realCacheRequest = response2;
                    if (realCacheRequest != 0) {
                    }
                    if (response3 != null) {
                    }
                    return responseBuild3;
                }
                if (Okio__OkioKt.invalidatesCache(request4.method)) {
                    try {
                        cache.remove$okhttp(request4);
                    } catch (IOException unused8) {
                    }
                }
            }
            return responseBuild3;
        } catch (Throwable th) {
            if (response != null) {
                _UtilCommonKt.closeQuietly(response.body);
            }
            throw th;
        }
    }
}
