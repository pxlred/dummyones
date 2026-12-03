package io.ktor.client.plugins.cache;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.cache.HttpCache;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import org.slf4j.Logger;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.cache.HttpCache$Companion$install$1", f = "HttpCache.kt", l = {200, 204, 210, 219, 224}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class HttpCache$Companion$install$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ HttpCache $plugin;
    final /* synthetic */ HttpClient $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpCache$Companion$install$1(HttpCache httpCache, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.$plugin = httpCache;
        this.$scope = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation continuation) {
        HttpCache$Companion$install$1 httpCache$Companion$install$1 = new HttpCache$Companion$install$1(this.$plugin, this.$scope, continuation);
        httpCache$Companion$install$1.L$0 = pipelineContext;
        httpCache$Companion$install$1.L$1 = obj;
        return httpCache$Companion$install$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0161  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CachedResponseData cachedResponseData;
        PipelineContext<Object, HttpRequestBuilder> pipelineContext = (PipelineContext) this.L$0;
        Object obj2 = this.L$1;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!(obj2 instanceof OutgoingContent.NoContent) || !Intrinsics.areEqual(pipelineContext.getContext().getMethod(), HttpMethod.Get) || !HttpCacheKt.canStore(pipelineContext.getContext().getUrl().getProtocol()) || (this.$plugin.getIsSharedClient() && pipelineContext.getContext().getHeaders().contains(HttpHeaders.Authorization))) {
                return unit;
            }
            boolean z = this.$plugin.useOldStorage;
            HttpCache httpCache = this.$plugin;
            if (z) {
                HttpClient httpClient = this.$scope;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (HttpCacheLegacyKt.interceptSendLegacy(pipelineContext, httpCache, (OutgoingContent) obj2, httpClient, this) != coroutineSingletons) {
                    return unit;
                }
            } else {
                this.L$0 = pipelineContext;
                this.L$1 = null;
                this.label = 2;
                obj = httpCache.findResponse(pipelineContext.getContext(), (OutgoingContent) obj2, this);
                if (obj != coroutineSingletons) {
                    cachedResponseData = (CachedResponseData) obj;
                    if (cachedResponseData != null) {
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        if (i != 2) {
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            if (i == 4) {
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            if (i != 5) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        cachedResponseData = (CachedResponseData) obj;
        if (cachedResponseData != null) {
            Logger logger = HttpCacheKt.getLOGGER();
            if (LoggerJvmKt.isTraceEnabled(logger)) {
                logger.trace("No cached response for " + pipelineContext.getContext().getUrl() + " found");
            }
            if (HttpHeaderValueParserKt.parseHeaderValue(pipelineContext.getContext().getHeaders().get(HttpHeaders.CacheControl)).contains(CacheControl.INSTANCE.getONLY_IF_CACHED$ktor_client_core())) {
                Logger logger2 = HttpCacheKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger2)) {
                    logger2.trace("No cache found and \"only-if-cached\" set for " + pipelineContext.getContext().getUrl());
                }
                HttpCache.Companion companion = HttpCache.INSTANCE;
                HttpClient httpClient2 = this.$scope;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 3;
                if (companion.proceedWithMissingCache$ktor_client_core(pipelineContext, httpClient2, this) == coroutineSingletons) {
                }
            }
            return unit;
        }
        ValidateStatus validateStatusShouldValidate = HttpCacheEntryKt.shouldValidate(cachedResponseData.getExpires(), cachedResponseData.getHeaders(), pipelineContext.getContext());
        if (validateStatusShouldValidate == ValidateStatus.ShouldNotValidate) {
            HttpClientCall call = HttpCacheStorageKt.createResponse(cachedResponseData, this.$scope, new RequestForCache(pipelineContext.getContext().build()), pipelineContext.getContext().getExecutionContext()).getCall();
            HttpCache.Companion companion2 = HttpCache.INSTANCE;
            HttpClient httpClient3 = this.$scope;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 4;
            if (companion2.proceedWithCache$ktor_client_core(pipelineContext, httpClient3, call, this) != coroutineSingletons) {
                return unit;
            }
        } else {
            if (validateStatusShouldValidate != ValidateStatus.ShouldWarn) {
                String str = cachedResponseData.getHeaders().get(HttpHeaders.ETag);
                if (str != null) {
                    Logger logger3 = HttpCacheKt.getLOGGER();
                    if (LoggerJvmKt.isTraceEnabled(logger3)) {
                        StringBuilder sbM4m = IntIntPair$$ExternalSyntheticOutline0.m4m("Adding If-None-Match=", str, " for ");
                        sbM4m.append(pipelineContext.getContext().getUrl());
                        logger3.trace(sbM4m.toString());
                    }
                    UtilsKt.header(pipelineContext.getContext(), HttpHeaders.IfNoneMatch, str);
                }
                String str2 = cachedResponseData.getHeaders().get(HttpHeaders.LastModified);
                if (str2 != null) {
                    Logger logger4 = HttpCacheKt.getLOGGER();
                    if (LoggerJvmKt.isTraceEnabled(logger4)) {
                        StringBuilder sbM4m2 = IntIntPair$$ExternalSyntheticOutline0.m4m("Adding If-Modified-Since=", str2, " for ");
                        sbM4m2.append(pipelineContext.getContext().getUrl());
                        logger4.trace(sbM4m2.toString());
                    }
                    UtilsKt.header(pipelineContext.getContext(), HttpHeaders.IfModifiedSince, str2);
                }
                return unit;
            }
            HttpCache.Companion companion3 = HttpCache.INSTANCE;
            HttpClient httpClient4 = this.$scope;
            Job executionContext = pipelineContext.getContext().getExecutionContext();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 5;
            if (companion3.proceedWithWarning(pipelineContext, cachedResponseData, httpClient4, executionContext, this) != coroutineSingletons) {
                return unit;
            }
        }
        return coroutineSingletons;
    }
}
