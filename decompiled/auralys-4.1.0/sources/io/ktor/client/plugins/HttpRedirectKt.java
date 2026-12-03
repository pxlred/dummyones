package io.ktor.client.plugins;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLProtocol;
import io.ktor.http.URLProtocolKt;
import io.ktor.http.UrlKt;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.logging.LoggerJvmKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import org.slf4j.Logger;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0018\u0010\n\u001a\u00060\bj\u0002`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lio/ktor/http/HttpStatusCode;", "", "isRedirect", "(Lio/ktor/http/HttpStatusCode;)Z", "", "Lio/ktor/http/HttpMethod;", "ALLOWED_FOR_REDIRECT", "Ljava/util/Set;", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOGGER", "Lorg/slf4j/Logger;", "Lio/ktor/events/EventDefinition;", "Lio/ktor/client/statement/HttpResponse;", "HttpResponseRedirectEvent", "Lio/ktor/events/EventDefinition;", "getHttpResponseRedirectEvent", "()Lio/ktor/events/EventDefinition;", "Lio/ktor/client/plugins/api/ClientPlugin;", "Lio/ktor/client/plugins/HttpRedirectConfig;", "HttpRedirect", "Lio/ktor/client/plugins/api/ClientPlugin;", "getHttpRedirect", "()Lio/ktor/client/plugins/api/ClientPlugin;", "getHttpRedirect$annotations", "()V", "ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HttpRedirectKt {
    private static final Set<HttpMethod> ALLOWED_FOR_REDIRECT = ArraysKt.toSet(new HttpMethod[]{HttpMethod.Get, HttpMethod.Head});
    private static final Logger LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpRedirect");
    private static final EventDefinition<HttpResponse> HttpResponseRedirectEvent = new EventDefinition<>();
    private static final ClientPlugin<HttpRedirectConfig> HttpRedirect = CreatePluginUtilsKt.createClientPlugin("HttpRedirect", HttpRedirectKt$HttpRedirect$1.INSTANCE, new UserAgentKt$$ExternalSyntheticLambda0(8));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HttpRedirect$lambda$0(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        clientPluginBuilder.on(Send.INSTANCE, new HttpRedirectKt$HttpRedirect$2$1(((HttpRedirectConfig) clientPluginBuilder.getPluginConfig()).getCheckHttpMethod(), ((HttpRedirectConfig) clientPluginBuilder.getPluginConfig()).getAllowHttpsDowngrade(), clientPluginBuilder, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x01d1 -> B:45:0x01d6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object HttpRedirect$lambda$0$handleCall(Send.Sender sender, HttpRequestBuilder httpRequestBuilder, HttpClientCall httpClientCall, boolean z, HttpClient httpClient, Continuation continuation) {
        HttpRedirectKt$HttpRedirect$2$handleCall$1 httpRedirectKt$HttpRedirect$2$handleCall$1;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        boolean zIsRedirect;
        if (continuation instanceof HttpRedirectKt$HttpRedirect$2$handleCall$1) {
            httpRedirectKt$HttpRedirect$2$handleCall$1 = (HttpRedirectKt$HttpRedirect$2$handleCall$1) continuation;
            int i = httpRedirectKt$HttpRedirect$2$handleCall$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpRedirectKt$HttpRedirect$2$handleCall$1.label = i - Integer.MIN_VALUE;
            } else {
                httpRedirectKt$HttpRedirect$2$handleCall$1 = new HttpRedirectKt$HttpRedirect$2$handleCall$1(continuation);
            }
        }
        Object obj = httpRedirectKt$HttpRedirect$2$handleCall$1.result;
        int i2 = httpRedirectKt$HttpRedirect$2$handleCall$1.label;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(obj);
            ref$ObjectRefM5m.element = httpClientCall;
            ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = httpRequestBuilder;
            ref$ObjectRef2 = ref$ObjectRefM5m;
            URLProtocol protocol = ((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl().getProtocol();
            String authority = UrlKt.getAuthority(((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl());
            zIsRedirect = isRedirect(((HttpClientCall) ref$ObjectRef2.element).getResponse().getStatus());
            Object obj2 = ref$ObjectRef2.element;
            if (!zIsRedirect) {
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = httpRedirectKt$HttpRedirect$2$handleCall$1.Z$0;
            ref$ObjectRef2 = (Ref$ObjectRef) httpRedirectKt$HttpRedirect$2$handleCall$1.L$9;
            ref$ObjectRef = (Ref$ObjectRef) httpRedirectKt$HttpRedirect$2$handleCall$1.L$5;
            Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) httpRedirectKt$HttpRedirect$2$handleCall$1.L$4;
            HttpClient httpClient2 = (HttpClient) httpRedirectKt$HttpRedirect$2$handleCall$1.L$3;
            Send.Sender sender2 = (Send.Sender) httpRedirectKt$HttpRedirect$2$handleCall$1.L$0;
            ResultKt.throwOnFailure(obj);
            boolean z3 = z2;
            sender = sender2;
            HttpRedirectKt$HttpRedirect$2$handleCall$1 httpRedirectKt$HttpRedirect$2$handleCall$12 = httpRedirectKt$HttpRedirect$2$handleCall$1;
            Object obj3 = obj;
            HttpClient httpClient3 = httpClient2;
            ref$ObjectRef2.element = obj3;
            ref$ObjectRef2 = ref$ObjectRef3;
            z = z3;
            httpClient = httpClient3;
            httpRedirectKt$HttpRedirect$2$handleCall$1 = httpRedirectKt$HttpRedirect$2$handleCall$12;
            URLProtocol protocol2 = ((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl().getProtocol();
            String authority2 = UrlKt.getAuthority(((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl());
            zIsRedirect = isRedirect(((HttpClientCall) ref$ObjectRef2.element).getResponse().getStatus());
            Object obj22 = ref$ObjectRef2.element;
            if (!zIsRedirect) {
                String str = ((HttpClientCall) obj22).getResponse().getHeaders().get(HttpHeaders.Location);
                if (str == null) {
                    LOGGER.warn("Location header missing from redirect response " + ((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl() + "; returning response as is");
                    return ref$ObjectRef2.element;
                }
                httpClient.getMonitor().raise(HttpResponseRedirectEvent, ((HttpClientCall) ref$ObjectRef2.element).getResponse());
                Logger logger = LOGGER;
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    StringBuilder sbM4m = IntIntPair$$ExternalSyntheticOutline0.m4m("Received redirect response to ", str, " for request ");
                    sbM4m.append(((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl());
                    logger.trace(sbM4m.toString());
                }
                HttpRequestBuilder httpRequestBuilder2 = new HttpRequestBuilder();
                httpRequestBuilder2.takeFromWithExecutionContext((HttpRequestBuilder) ref$ObjectRef.element);
                httpRequestBuilder2.getUrl().getParameters().clear();
                URLParserKt.takeFrom(httpRequestBuilder2.getUrl(), str);
                if (!z && URLProtocolKt.isSecure(protocol2) && !URLProtocolKt.isSecure(httpRequestBuilder2.getUrl().getProtocol())) {
                    if (LoggerJvmKt.isTraceEnabled(logger)) {
                        logger.trace("Blocked redirect from " + ((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl() + " to " + str + " due to HTTPS downgrade");
                    }
                    return ref$ObjectRef2.element;
                }
                if (!Intrinsics.areEqual(authority2, URLBuilderKt.getAuthority(httpRequestBuilder2.getUrl()))) {
                    httpRequestBuilder2.getHeaders().remove(HttpHeaders.Authorization);
                    if (LoggerJvmKt.isTraceEnabled(logger)) {
                        StringBuilder sbM4m2 = IntIntPair$$ExternalSyntheticOutline0.m4m("Removing Authorization header for cross-authority redirect: ", authority2, " -> ");
                        sbM4m2.append(httpRequestBuilder2.getUrl().buildString());
                        logger.trace(sbM4m2.toString());
                    }
                }
                ref$ObjectRef.element = httpRequestBuilder2;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$0 = sender;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$1 = null;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$2 = null;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$3 = httpClient;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$4 = ref$ObjectRef2;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$5 = ref$ObjectRef;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$6 = null;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$7 = null;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$8 = null;
                httpRedirectKt$HttpRedirect$2$handleCall$1.L$9 = ref$ObjectRef2;
                httpRedirectKt$HttpRedirect$2$handleCall$1.Z$0 = z;
                httpRedirectKt$HttpRedirect$2$handleCall$1.label = 1;
                Object objProceed = sender.proceed(httpRequestBuilder2, httpRedirectKt$HttpRedirect$2$handleCall$1);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objProceed == coroutineSingletons) {
                    return coroutineSingletons;
                }
                httpRedirectKt$HttpRedirect$2$handleCall$12 = httpRedirectKt$HttpRedirect$2$handleCall$1;
                obj3 = objProceed;
                httpClient3 = httpClient;
                z3 = z;
                ref$ObjectRef3 = ref$ObjectRef2;
                ref$ObjectRef2.element = obj3;
                ref$ObjectRef2 = ref$ObjectRef3;
                z = z3;
                httpClient = httpClient3;
                httpRedirectKt$HttpRedirect$2$handleCall$1 = httpRedirectKt$HttpRedirect$2$handleCall$12;
                URLProtocol protocol22 = ((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl().getProtocol();
                String authority22 = UrlKt.getAuthority(((HttpClientCall) ref$ObjectRef2.element).getRequest().getUrl());
                zIsRedirect = isRedirect(((HttpClientCall) ref$ObjectRef2.element).getResponse().getStatus());
                Object obj222 = ref$ObjectRef2.element;
                if (!zIsRedirect) {
                    return obj222;
                }
            }
        }
    }

    public static final ClientPlugin<HttpRedirectConfig> getHttpRedirect() {
        return HttpRedirect;
    }

    public static final EventDefinition<HttpResponse> getHttpResponseRedirectEvent() {
        return HttpResponseRedirectEvent;
    }

    private static final boolean isRedirect(HttpStatusCode httpStatusCode) {
        int value = httpStatusCode.getValue();
        HttpStatusCode.Companion companion = HttpStatusCode.INSTANCE;
        return value == companion.getMovedPermanently().getValue() || value == companion.getFound().getValue() || value == companion.getTemporaryRedirect().getValue() || value == companion.getPermanentRedirect().getValue() || value == companion.getSeeOther().getValue();
    }

    public static /* synthetic */ void getHttpRedirect$annotations() {
    }
}
