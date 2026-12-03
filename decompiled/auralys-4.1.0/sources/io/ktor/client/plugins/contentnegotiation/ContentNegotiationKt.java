package io.ktor.client.plugins.contentnegotiation;

import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.sse.ClientSSESession;
import io.ktor.client.plugins.sse.ClientSSESessionWithDeserialization;
import io.ktor.client.plugins.sse.SSEKt$$ExternalSyntheticLambda0;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.utils.EmptyContent;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.serialization.ContentConverter;
import io.ktor.serialization.ContentConverterKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Charsets;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import org.slf4j.Logger;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0018\u0010\r\u001a\u00060\u000bj\u0002`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"$\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"&\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00160\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lio/ktor/client/request/HttpRequestBuilder;", "", "Lio/ktor/http/ContentType;", "contentType", "", "exclude", "(Lio/ktor/client/request/HttpRequestBuilder;[Lio/ktor/http/ContentType;)V", "", "", "supportedSuffixTypes", "Ljava/util/Map;", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOGGER", "Lorg/slf4j/Logger;", "", "Lkotlin/reflect/KClass;", "DefaultCommonIgnoredTypes", "Ljava/util/Set;", "getDefaultCommonIgnoredTypes", "()Ljava/util/Set;", "Lio/ktor/util/AttributeKey;", "", "ExcludedContentTypes", "Lio/ktor/util/AttributeKey;", "getExcludedContentTypes", "()Lio/ktor/util/AttributeKey;", "Lio/ktor/client/plugins/api/ClientPlugin;", "Lio/ktor/client/plugins/contentnegotiation/ContentNegotiationConfig;", "ContentNegotiation", "Lio/ktor/client/plugins/api/ClientPlugin;", "getContentNegotiation", "()Lio/ktor/client/plugins/api/ClientPlugin;", "getContentNegotiation$annotations", "()V", "ktor-client-content-negotiation"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ContentNegotiationKt {
    private static final ClientPlugin<ContentNegotiationConfig> ContentNegotiation;
    private static final Set<KClass<?>> DefaultCommonIgnoredTypes;
    private static final AttributeKey<List<ContentType>> ExcludedContentTypes;
    private static final Logger LOGGER;
    private static final Map<ContentType, String> supportedSuffixTypes;

    static {
        TypeReference typeReferenceTypeOf;
        ContentType.Application application = ContentType.Application.INSTANCE;
        supportedSuffixTypes = MapsKt__MapsKt.mapOf(new Pair(application.getJson(), "json"), new Pair(application.getXml(), "xml"), new Pair(new ContentType(ContentType.Application.TYPE, "fastinfoset", null, 4, null), "fastinfoset"), new Pair(new ContentType(ContentType.Application.TYPE, "vnd.wap.wbxml", null, 4, null), "wbxml"), new Pair(application.getZip(), "zip"));
        LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.contentnegotiation.ContentNegotiation");
        byte b = 4;
        DefaultCommonIgnoredTypes = ArraysKt.toSet(new KClass[]{Reflection.getOrCreateKotlinClass(byte[].class), Reflection.getOrCreateKotlinClass(String.class), Reflection.getOrCreateKotlinClass(HttpStatusCode.class), Reflection.getOrCreateKotlinClass(ByteReadChannel.class), Reflection.getOrCreateKotlinClass(OutgoingContent.class), Reflection.getOrCreateKotlinClass(ClientSSESession.class), Reflection.getOrCreateKotlinClass(ClientSSESessionWithDeserialization.class)});
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
        try {
            typeReferenceTypeOf = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ContentType.class)));
        } catch (Throwable unused) {
            typeReferenceTypeOf = null;
        }
        ExcludedContentTypes = new AttributeKey<>("ExcludedContentTypesAttr", new TypeInfo((KClass<?>) orCreateKotlinClass, false, (KType) typeReferenceTypeOf));
        ContentNegotiation = CreatePluginUtilsKt.createClientPlugin("ContentNegotiation", ContentNegotiationKt$ContentNegotiation$1.INSTANCE, new SSEKt$$ExternalSyntheticLambda0(b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentNegotiation$lambda$0(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        List<ContentNegotiationConfig.ConverterRegistration> registrations$ktor_client_content_negotiation = ((ContentNegotiationConfig) clientPluginBuilder.getPluginConfig()).getRegistrations$ktor_client_content_negotiation();
        Set<KClass<?>> ignoredTypes$ktor_client_content_negotiation = ((ContentNegotiationConfig) clientPluginBuilder.getPluginConfig()).getIgnoredTypes$ktor_client_content_negotiation();
        clientPluginBuilder.transformRequestBody(new ContentNegotiationKt$ContentNegotiation$2$1(registrations$ktor_client_content_negotiation, clientPluginBuilder, ignoredTypes$ktor_client_content_negotiation, null));
        clientPluginBuilder.transformResponseBody(new ContentNegotiationKt$ContentNegotiation$2$2(ignoredTypes$ktor_client_content_negotiation, registrations$ktor_client_content_negotiation, clientPluginBuilder, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Iterable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x02ac -> B:111:0x02b0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ContentNegotiation$lambda$0$convertRequest(List<ContentNegotiationConfig.ConverterRegistration> list, ClientPluginBuilder<ContentNegotiationConfig> clientPluginBuilder, Set<? extends KClass<?>> set, HttpRequestBuilder httpRequestBuilder, Object obj, Continuation continuation) throws ContentConverterException, IOException {
        ContentNegotiationKt$ContentNegotiation$2$convertRequest$1 contentNegotiationKt$ContentNegotiation$2$convertRequest$1;
        ?? arrayList;
        HttpRequestBuilder httpRequestBuilder2;
        Logger logger;
        Iterator it;
        ContentType contentType;
        ContentNegotiationKt$ContentNegotiation$2$convertRequest$1 contentNegotiationKt$ContentNegotiation$2$convertRequest$12;
        List list2;
        Object obj2 = obj;
        if (continuation instanceof ContentNegotiationKt$ContentNegotiation$2$convertRequest$1) {
            contentNegotiationKt$ContentNegotiation$2$convertRequest$1 = (ContentNegotiationKt$ContentNegotiation$2$convertRequest$1) continuation;
            int i = contentNegotiationKt$ContentNegotiation$2$convertRequest$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                contentNegotiationKt$ContentNegotiation$2$convertRequest$1.label = i - Integer.MIN_VALUE;
            } else {
                contentNegotiationKt$ContentNegotiation$2$convertRequest$1 = new ContentNegotiationKt$ContentNegotiation$2$convertRequest$1(continuation);
            }
        }
        Object obj3 = contentNegotiationKt$ContentNegotiation$2$convertRequest$1.result;
        int i2 = contentNegotiationKt$ContentNegotiation$2$convertRequest$1.label;
        OutgoingContent outgoingContent = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj3);
            Attributes attributes = httpRequestBuilder.getAttributes();
            AttributeKey<List<ContentType>> attributeKey = ExcludedContentTypes;
            if (attributes.contains(attributeKey)) {
                List list3 = (List) httpRequestBuilder.getAttributes().get(attributeKey);
                arrayList = new ArrayList();
                for (Object obj4 : list) {
                    ContentNegotiationConfig.ConverterRegistration converterRegistration = (ContentNegotiationConfig.ConverterRegistration) obj4;
                    if (list3 == null || !list3.isEmpty()) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            if (converterRegistration.getContentTypeToSend().match((ContentType) it2.next())) {
                                break;
                            }
                        }
                    }
                    arrayList.add(obj4);
                }
            } else {
                arrayList = list;
            }
            List<String> all = httpRequestBuilder.getHeaders().getAll(HttpHeaders.Accept);
            if (all == null) {
                all = EmptyList.INSTANCE;
            }
            ContentTypeMergeStrategy acceptHeaderMergeStrategy = clientPluginBuilder.getPluginConfig().getAcceptHeaderMergeStrategy();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((ContentNegotiationConfig.ConverterRegistration) it3.next()).getContentTypeToSend());
            }
            for (ContentType contentTypeWithParameter : acceptHeaderMergeStrategy.mergeContentTypes(arrayList2, all)) {
                Double defaultAcceptHeaderQValue = clientPluginBuilder.getPluginConfig().getDefaultAcceptHeaderQValue();
                if (defaultAcceptHeaderQValue != null) {
                    contentTypeWithParameter = contentTypeWithParameter.withParameter("q", String.valueOf(defaultAcceptHeaderQValue.doubleValue()));
                }
                Logger logger2 = LOGGER;
                if (LoggerJvmKt.isTraceEnabled(logger2)) {
                    logger2.trace("Adding Accept=" + contentTypeWithParameter + " header for " + httpRequestBuilder.getUrl());
                }
                UtilsKt.accept(httpRequestBuilder, contentTypeWithParameter);
            }
            httpRequestBuilder2 = httpRequestBuilder;
            if (obj2 instanceof OutgoingContent) {
                logger = LOGGER;
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                }
            } else {
                Set<? extends KClass<?>> set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it4 = set2.iterator();
                    while (it4.hasNext()) {
                        if (((KClass) it4.next()).isInstance(obj2)) {
                            logger = LOGGER;
                            if (LoggerJvmKt.isTraceEnabled(logger)) {
                                logger.trace("Body type " + Reflection.getOrCreateKotlinClass(obj2.getClass()) + " is in ignored types. Skipping ContentNegotiation for " + httpRequestBuilder2.getUrl() + '.');
                            }
                        }
                    }
                }
                ContentType contentType2 = HttpMessagePropertiesKt.contentType(httpRequestBuilder2);
                if (contentType2 == null) {
                    Logger logger3 = LOGGER;
                    if (LoggerJvmKt.isTraceEnabled(logger3)) {
                        logger3.trace("Request doesn't have Content-Type header. Skipping ContentNegotiation for " + httpRequestBuilder2.getUrl() + '.');
                        return null;
                    }
                } else {
                    if (obj2 instanceof Unit) {
                        Logger logger4 = LOGGER;
                        if (LoggerJvmKt.isTraceEnabled(logger4)) {
                            logger4.trace("Sending empty body for " + httpRequestBuilder2.getUrl());
                        }
                        httpRequestBuilder2.getHeaders().remove(HttpHeaders.ContentType);
                        return EmptyContent.INSTANCE;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj5 : list) {
                        if (((ContentNegotiationConfig.ConverterRegistration) obj5).getContentTypeMatcher().contains(contentType2)) {
                            arrayList3.add(obj5);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        arrayList3 = null;
                    }
                    if (arrayList3 == null) {
                        Logger logger5 = LOGGER;
                        if (LoggerJvmKt.isTraceEnabled(logger5)) {
                            logger5.trace("None of the registered converters match request Content-Type=" + contentType2 + ". Skipping ContentNegotiation for " + httpRequestBuilder2.getUrl() + '.');
                            return null;
                        }
                    } else if (httpRequestBuilder2.getBodyType() == null) {
                        Logger logger6 = LOGGER;
                        if (LoggerJvmKt.isTraceEnabled(logger6)) {
                            logger6.trace("Request has unknown body type. Skipping ContentNegotiation for " + httpRequestBuilder2.getUrl() + '.');
                            return null;
                        }
                    } else {
                        httpRequestBuilder2.getHeaders().remove(HttpHeaders.ContentType);
                        it = arrayList3.iterator();
                        contentType = contentType2;
                        contentNegotiationKt$ContentNegotiation$2$convertRequest$12 = contentNegotiationKt$ContentNegotiation$2$convertRequest$1;
                        list2 = arrayList3;
                        if (it.hasNext()) {
                        }
                        List list4 = list2;
                        if (outgoingContent != null) {
                        }
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ContentNegotiationConfig.ConverterRegistration converterRegistration2 = (ContentNegotiationConfig.ConverterRegistration) contentNegotiationKt$ContentNegotiation$2$convertRequest$1.L$10;
        Iterator it5 = (Iterator) contentNegotiationKt$ContentNegotiation$2$convertRequest$1.L$9;
        list2 = (List) contentNegotiationKt$ContentNegotiation$2$convertRequest$1.L$8;
        ContentType contentType3 = (ContentType) contentNegotiationKt$ContentNegotiation$2$convertRequest$1.L$7;
        Object obj6 = contentNegotiationKt$ContentNegotiation$2$convertRequest$1.L$4;
        HttpRequestBuilder httpRequestBuilder3 = (HttpRequestBuilder) contentNegotiationKt$ContentNegotiation$2$convertRequest$1.L$3;
        ResultKt.throwOnFailure(obj3);
        contentType = contentType3;
        httpRequestBuilder2 = httpRequestBuilder3;
        contentNegotiationKt$ContentNegotiation$2$convertRequest$12 = contentNegotiationKt$ContentNegotiation$2$convertRequest$1;
        OutgoingContent outgoingContent2 = (OutgoingContent) obj3;
        if (outgoingContent2 != null) {
            Logger logger7 = LOGGER;
            if (LoggerJvmKt.isTraceEnabled(logger7)) {
                logger7.trace("Converted request body using " + converterRegistration2.getConverter() + " for " + httpRequestBuilder2.getUrl());
            }
        }
        if (outgoingContent2 == null) {
            outgoingContent = outgoingContent2;
            obj2 = obj6;
            List list42 = list2;
            if (outgoingContent != null) {
                return outgoingContent;
            }
            StringBuilder sb = new StringBuilder("Can't convert ");
            sb.append(obj2);
            sb.append(" with contentType ");
            sb.append(contentType);
            String strJoinToString$default = CollectionsKt.joinToString$default(list42, null, null, null, new SSEKt$$ExternalSyntheticLambda0((byte) 3), 31);
            sb.append(" using converters ");
            sb.append(strJoinToString$default);
            throw new ContentConverterException(sb.toString());
        }
        it = it5;
        obj2 = obj6;
        if (it.hasNext()) {
            ContentNegotiationConfig.ConverterRegistration converterRegistration3 = (ContentNegotiationConfig.ConverterRegistration) it.next();
            ContentConverter converter = converterRegistration3.getConverter();
            Charset charset = ContentTypesKt.charset(contentType);
            if (charset == null) {
                charset = Charsets.UTF_8;
            }
            Charset charset2 = charset;
            TypeInfo bodyType = httpRequestBuilder2.getBodyType();
            bodyType.getClass();
            Object obj7 = !Intrinsics.areEqual(obj2, NullBody.INSTANCE) ? obj2 : null;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$0 = null;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$1 = null;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$2 = null;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$3 = httpRequestBuilder2;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$4 = obj2;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$5 = null;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$6 = null;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$7 = contentType;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$8 = list2;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$9 = it;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.L$10 = converterRegistration3;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.I$0 = 0;
            contentNegotiationKt$ContentNegotiation$2$convertRequest$12.label = 1;
            Object objSerialize = converter.serialize(contentType, charset2, bodyType, obj7, contentNegotiationKt$ContentNegotiation$2$convertRequest$12);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objSerialize == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj6 = obj2;
            it5 = it;
            converterRegistration2 = converterRegistration3;
            obj3 = objSerialize;
            OutgoingContent outgoingContent22 = (OutgoingContent) obj3;
            if (outgoingContent22 != null) {
            }
            if (outgoingContent22 == null) {
            }
        }
        List list422 = list2;
        if (outgoingContent != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence ContentNegotiation$lambda$0$convertRequest$12(ContentNegotiationConfig.ConverterRegistration converterRegistration) {
        converterRegistration.getClass();
        return converterRegistration.getConverter().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ContentNegotiation$lambda$0$convertResponse(Set<? extends KClass<?>> set, List<ContentNegotiationConfig.ConverterRegistration> list, ClientPluginBuilder<ContentNegotiationConfig> clientPluginBuilder, Url url, TypeInfo typeInfo, Object obj, ContentType contentType, Charset charset, Continuation continuation) {
        ContentNegotiationKt$ContentNegotiation$2$convertResponse$1 contentNegotiationKt$ContentNegotiation$2$convertResponse$1;
        if (continuation instanceof ContentNegotiationKt$ContentNegotiation$2$convertResponse$1) {
            contentNegotiationKt$ContentNegotiation$2$convertResponse$1 = (ContentNegotiationKt$ContentNegotiation$2$convertResponse$1) continuation;
            int i = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                contentNegotiationKt$ContentNegotiation$2$convertResponse$1.label = i - Integer.MIN_VALUE;
            } else {
                contentNegotiationKt$ContentNegotiation$2$convertResponse$1 = new ContentNegotiationKt$ContentNegotiation$2$convertResponse$1(continuation);
            }
        }
        Object objDeserialize = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.result;
        int i2 = contentNegotiationKt$ContentNegotiation$2$convertResponse$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDeserialize);
            if (!(obj instanceof ByteReadChannel)) {
                Logger logger = LOGGER;
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Response body is already transformed. Skipping ContentNegotiation for " + url + '.');
                    return null;
                }
            } else if (set.contains(typeInfo.getType())) {
                Logger logger2 = LOGGER;
                if (LoggerJvmKt.isTraceEnabled(logger2)) {
                    logger2.trace("Response body type " + typeInfo.getType() + " is in ignored types. Skipping ContentNegotiation for " + url + '.');
                    return null;
                }
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((ContentNegotiationConfig.ConverterRegistration) obj2).getContentTypeMatcher().contains(contentType)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    arrayList2.add(((ContentNegotiationConfig.ConverterRegistration) obj3).getConverter());
                }
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                if (arrayList2 == null) {
                    Logger logger3 = LOGGER;
                    if (LoggerJvmKt.isTraceEnabled(logger3)) {
                        logger3.trace("None of the registered converters match response with Content-Type=" + contentType + ". Skipping ContentNegotiation for " + url + '.');
                    }
                } else {
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$0 = null;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$1 = null;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$2 = null;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$3 = url;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$4 = null;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$5 = null;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$6 = null;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$7 = null;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$8 = null;
                    contentNegotiationKt$ContentNegotiation$2$convertResponse$1.label = 1;
                    objDeserialize = ContentConverterKt.deserialize(arrayList2, (ByteReadChannel) obj, typeInfo, charset, contentNegotiationKt$ContentNegotiation$2$convertResponse$1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objDeserialize == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = (Url) contentNegotiationKt$ContentNegotiation$2$convertResponse$1.L$3;
        ResultKt.throwOnFailure(objDeserialize);
        Logger logger4 = LOGGER;
        if (logger4.isTraceEnabled() && !(objDeserialize instanceof ByteReadChannel)) {
            logger4.trace("Response body was converted to " + Reflection.getOrCreateKotlinClass(objDeserialize.getClass()) + " for " + url + '.');
        }
        return objDeserialize;
    }

    public static final void exclude(HttpRequestBuilder httpRequestBuilder, ContentType... contentTypeArr) {
        httpRequestBuilder.getClass();
        contentTypeArr.getClass();
        Attributes attributes = httpRequestBuilder.getAttributes();
        AttributeKey<List<ContentType>> attributeKey = ExcludedContentTypes;
        Collection collection = (List) attributes.getOrNull(attributeKey);
        if (collection == null) {
            collection = EmptyList.INSTANCE;
        }
        Attributes attributes2 = httpRequestBuilder.getAttributes();
        ArrayList arrayList = new ArrayList(collection.size() + contentTypeArr.length);
        arrayList.addAll(collection);
        List listAsList = Arrays.asList(contentTypeArr);
        listAsList.getClass();
        arrayList.addAll(listAsList);
        attributes2.put(attributeKey, arrayList);
    }

    public static final ClientPlugin<ContentNegotiationConfig> getContentNegotiation() {
        return ContentNegotiation;
    }

    public static final Set<KClass<?>> getDefaultCommonIgnoredTypes() {
        return DefaultCommonIgnoredTypes;
    }

    public static final AttributeKey<List<ContentType>> getExcludedContentTypes() {
        return ExcludedContentTypes;
    }

    public static /* synthetic */ void getContentNegotiation$annotations() {
    }
}
