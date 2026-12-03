package okhttp3.internal.http;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealRoutePlanner;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.Okio__OkioKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class BridgeInterceptor implements Interceptor {
    public static final BridgeInterceptor INSTANCE = new BridgeInterceptor(1);
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ BridgeInterceptor(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Request followUpRequest(Response response, Exchange exchange, RealInterceptorChain realInterceptorChain) throws ProtocolException, EOFException {
        HttpUrl.Builder builder;
        RequestBody requestBody;
        Response response2;
        Route route = exchange != null ? exchange.getConnection$okhttp().route : null;
        int i = response.code;
        Request request = response.request;
        String str = request.method;
        boolean z = false;
        if (i == 307 || i == 308) {
            if (realInterceptorChain.call.client.followRedirects) {
                String strHeader$default = Response.header$default(io.ktor.http.HttpHeaders.Location, response);
                Request request2 = response.request;
                if (strHeader$default != null) {
                    HttpUrl httpUrl = request2.url;
                    httpUrl.getClass();
                    try {
                        builder = new HttpUrl.Builder();
                        builder.parse$okhttp(httpUrl, strHeader$default);
                    } catch (IllegalArgumentException unused) {
                        builder = null;
                    }
                    HttpUrl httpUrlBuild = builder != null ? builder.build() : null;
                    if (httpUrlBuild != null && (Intrinsics.areEqual(httpUrlBuild.scheme, request2.url.scheme) || realInterceptorChain.call.client.followSslRedirects)) {
                        Request.Builder builderNewBuilder = request2.newBuilder();
                        if (Okio__OkioKt.permitsRequestBody(str)) {
                            int i2 = response.code;
                            if (i2 == 303) {
                                z = !str.equals("PROPFIND");
                            } else if (i2 != 307 && i2 != 308 && !str.equals("PROPFIND") && !str.equals("QUERY")) {
                                z = true;
                            }
                            if (z) {
                                builderNewBuilder.method("GET", null);
                                builderNewBuilder.headers.removeAll(io.ktor.http.HttpHeaders.TransferEncoding);
                                builderNewBuilder.headers.removeAll(io.ktor.http.HttpHeaders.ContentLength);
                                builderNewBuilder.headers.removeAll(io.ktor.http.HttpHeaders.ContentType);
                            } else {
                                builderNewBuilder.method(str, request2.body);
                            }
                        }
                        if (!_UtilJvmKt.canReuseConnectionFor(request2.url, httpUrlBuild)) {
                            builderNewBuilder.headers.removeAll(io.ktor.http.HttpHeaders.Authorization);
                        }
                        builderNewBuilder.url = httpUrlBuild;
                        return new Request(builderNewBuilder);
                    }
                }
            }
        } else {
            if (i == 401) {
                return realInterceptorChain.authenticator.authenticate(route, response);
            }
            if (i == 421) {
                RequestBody requestBody2 = request.body;
                if ((requestBody2 == null || !requestBody2.isOneShot()) && exchange != null && !Intrinsics.areEqual(((ExchangeFinder) exchange.finder).getRoutePlanner().address.url.host, ((ExchangeCodec) exchange.codec).getCarrier().getRoute().address.url.host)) {
                    RealConnection connection$okhttp = exchange.getConnection$okhttp();
                    synchronized (connection$okhttp) {
                        connection$okhttp.noCoalescedConnections = true;
                    }
                    return response.request;
                }
            } else if (i == 503) {
                Response response3 = response.priorResponse;
                if ((response3 == null || response3.code != 503) && retryAfter(response, Integer.MAX_VALUE) == 0) {
                    return response.request;
                }
            } else {
                if (i == 407) {
                    route.getClass();
                    if (route.proxy.type() == Proxy.Type.HTTP) {
                        return realInterceptorChain.proxyAuthenticator.authenticate(route, response);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (i != 408) {
                    switch (i) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            break;
                        default:
                            return null;
                    }
                } else if (realInterceptorChain.retryOnConnectionFailure && (((requestBody = request.body) == null || !requestBody.isOneShot()) && (((response2 = response.priorResponse) == null || response2.code != 408) && retryAfter(response, 0) <= 0))) {
                    return response.request;
                }
            }
        }
        return null;
    }

    public static boolean recover(IOException iOException, RealCall realCall, RealInterceptorChain realInterceptorChain, Request request) {
        RequestBody requestBody;
        boolean z = iOException instanceof ConnectionShutdownException;
        if (!realInterceptorChain.retryOnConnectionFailure) {
            return false;
        }
        if ((!z && (((requestBody = request.body) != null && requestBody.isOneShot()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        Exchange exchange = realCall.exchange;
        if (exchange == null || !exchange.hasFailure) {
            return false;
        }
        ExchangeFinder exchangeFinder = realCall.exchangeFinder;
        exchangeFinder.getClass();
        RealRoutePlanner routePlanner = exchangeFinder.getRoutePlanner();
        Exchange exchange2 = realCall.exchange;
        return routePlanner.hasNext(exchange2 != null ? exchange2.getConnection$okhttp() : null);
    }

    public static int retryAfter(Response response, int i) throws NumberFormatException {
        String strHeader$default = Response.header$default(io.ktor.http.HttpHeaders.RetryAfter, response);
        if (strHeader$default == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strHeader$default).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strHeader$default);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v66 okhttp3.internal.connection.RealRoutePlanner, still in use, count: 2, list:
          (r0v66 okhttp3.internal.connection.RealRoutePlanner) from 0x0068: MOVE (r16v15 okhttp3.internal.connection.RealRoutePlanner) = (r0v66 okhttp3.internal.connection.RealRoutePlanner) (LINE:105)
          (r0v66 okhttp3.internal.connection.RealRoutePlanner) from 0x005d: MOVE (r16v18 okhttp3.internal.connection.RealRoutePlanner) = (r0v66 okhttp3.internal.connection.RealRoutePlanner) (LINE:94)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [okhttp3.internal.connection.RealCall] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v35, types: [okhttp3.internal.http.ExchangeCodec] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    @Override // okhttp3.Interceptor
    public final okhttp3.Response intercept(okhttp3.internal.http.RealInterceptorChain r37) {
        /*
            Method dump skipped, instructions count: 1370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.BridgeInterceptor.intercept(okhttp3.internal.http.RealInterceptorChain):okhttp3.Response");
    }
}
