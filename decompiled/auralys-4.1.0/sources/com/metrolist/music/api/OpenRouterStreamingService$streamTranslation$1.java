package com.metrolist.music.api;

import com.metrolist.music.api.OpenRouterStreamingService;
import io.ktor.http.HttpHeaders;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import okhttp3.ConnectionPool;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.connection.RealCall;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class OpenRouterStreamingService$streamTranslation$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $apiKey;
    public final /* synthetic */ String $baseUrl;
    public final /* synthetic */ String $customSystemPrompt;
    public final /* synthetic */ String $mode;
    public final /* synthetic */ String $model;
    public final /* synthetic */ String $targetLanguage;
    public final /* synthetic */ String $text;
    public /* synthetic */ Object L$0;
    public Closeable L$3;
    public String L$4;
    public Object L$6;
    public Closeable L$7;
    public BufferedReader L$8;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenRouterStreamingService$streamTranslation$1(String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation continuation) {
        super(2, continuation);
        this.$text = str;
        this.$targetLanguage = str2;
        this.$model = str3;
        this.$mode = str4;
        this.$customSystemPrompt = str5;
        this.$baseUrl = str6;
        this.$apiKey = str7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OpenRouterStreamingService$streamTranslation$1 openRouterStreamingService$streamTranslation$1 = new OpenRouterStreamingService$streamTranslation$1(this.$text, this.$targetLanguage, this.$model, this.$mode, this.$customSystemPrompt, this.$baseUrl, this.$apiKey, continuation);
        openRouterStreamingService$streamTranslation$1.L$0 = obj;
        return openRouterStreamingService$streamTranslation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenRouterStreamingService$streamTranslation$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0275, code lost:
    
        if (r5.emit(r4, r19) == r10) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0245, code lost:
    
        if (r11.emit(r3, r19) == r10) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0255 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:8:0x002e, B:14:0x0044, B:99:0x024f, B:101:0x0255, B:104:0x025f, B:22:0x0065), top: B:128:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0175 A[Catch: all -> 0x020d, TryCatch #8 {all -> 0x020d, blocks: (B:58:0x016d, B:61:0x0175, B:63:0x017b, B:79:0x01d6, B:82:0x01dc, B:84:0x01e0, B:78:0x01d0, B:65:0x0187, B:67:0x019b, B:69:0x01a7, B:71:0x01b5, B:73:0x01c3), top: B:137:0x016d, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022a A[Catch: all -> 0x0249, TRY_LEAVE, TryCatch #3 {all -> 0x0249, blocks: (B:91:0x0213, B:93:0x022a), top: B:129:0x0213 }] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x01ff -> B:88:0x0205). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        ?? r4;
        Response responseExecute;
        ResponseBody responseBody;
        StringBuilder sb;
        String str;
        BufferedReader bufferedReader;
        FlowCollector flowCollector;
        BufferedReader bufferedReader2;
        Closeable closeable;
        BufferedReader bufferedReader3;
        Throwable th2;
        Closeable closeable2;
        String line;
        Object translationContent;
        Closeable closeable3;
        Object failure;
        BufferedReader bufferedReader4;
        BufferedReader bufferedReader5;
        Closeable closeable4;
        StringBuilder sb2;
        String str2;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        Throwable thM1866exceptionOrNullimpl;
        String str3 = this.$baseUrl;
        Object obj2 = "Bearer ";
        FlowCollector flowCollector2 = (FlowCollector) this.L$0;
        byte b = this.label;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                switch (b) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        String str4 = this.$text;
                        if (StringsKt.isBlank(str4)) {
                            OpenRouterStreamingService.StreamChunk.Error error = new OpenRouterStreamingService.StreamChunk.Error("Input text is empty");
                            this.L$0 = null;
                            this.label = (byte) 1;
                            if (flowCollector2.emit(error, this) != coroutineSingletons) {
                                return unit;
                            }
                        } else {
                            try {
                                JsonObject jsonObjectBuildTranslationRequest = OpenRouterServiceKt.buildTranslationRequest(str4, this.$targetLanguage, this.$model, this.$mode, this.$customSystemPrompt, StringsKt.isBlank(str3) ? "https://openrouter.ai/api/v1/chat/completions" : str3, true);
                                Request.Builder builder = new Request.Builder();
                                if (StringsKt.isBlank(str3)) {
                                    str3 = "https://openrouter.ai/api/v1/chat/completions";
                                }
                                builder.url(str3);
                                String str5 = this.$apiKey;
                                if (!StringsKt.isBlank(str5)) {
                                    builder.addHeader(HttpHeaders.Authorization, "Bearer " + StringsKt.trim(str5).toString());
                                }
                                builder.addHeader(HttpHeaders.ContentType, "application/json");
                                builder.addHeader("HTTP-Referer", "https://github.com/MetrolistGroup/Metrolist");
                                builder.addHeader("X-Title", "Auralys");
                                RequestBody.Companion companion = RequestBody.Companion;
                                String string = jsonObjectBuildTranslationRequest.toString();
                                MediaType mediaType = OpenRouterStreamingService.jsonMediaType;
                                companion.getClass();
                                builder.method("POST", RequestBody.Companion.create(string, mediaType));
                                Request request = new Request(builder);
                                OkHttpClient okHttpClient = OpenRouterStreamingService.client;
                                okHttpClient.getClass();
                                responseExecute = new RealCall(okHttpClient, request, false).execute();
                                responseBody = responseExecute.body;
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception e2) {
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                String message = e2.getMessage();
                                if (message == null) {
                                    message = "Unknown error";
                                }
                                OpenRouterStreamingService.StreamChunk.Error error2 = new OpenRouterStreamingService.StreamChunk.Error(message);
                                this.L$0 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = (byte) 6;
                                if (flowCollector2.emit(error2, this) == coroutineSingletons) {
                                }
                            }
                            if (responseExecute.isSuccessful) {
                                sb = new StringBuilder();
                                str = str4;
                                bufferedReader = new BufferedReader(new InputStreamReader(responseBody.source().inputStream(), Charsets.UTF_8), 8192);
                                flowCollector = flowCollector2;
                                bufferedReader2 = bufferedReader;
                                closeable2 = responseExecute;
                                while (true) {
                                    try {
                                        line = bufferedReader.readLine();
                                        if (line != null) {
                                            if (StringsKt__StringsJVMKt.startsWith(line, "data: ", false)) {
                                                String strRemovePrefix = StringsKt.removePrefix(line, "data: ");
                                                if (!strRemovePrefix.equals("[DONE]")) {
                                                    try {
                                                    } catch (Throwable th3) {
                                                        failure = new Result.Failure(th3);
                                                    }
                                                    JsonElement jsonElement4 = (JsonElement) JsonElementKt.getJsonObject(OpenRouterStreamingService.json.parseToJsonElement(strRemovePrefix)).get("choices");
                                                    failure = (jsonElement4 == null || (jsonElement = (JsonElement) CollectionsKt.getOrNull(0, JsonElementKt.getJsonArray(jsonElement4))) == null || (jsonElement2 = (JsonElement) JsonElementKt.getJsonObject(jsonElement).get("delta")) == null || (jsonElement3 = (JsonElement) JsonElementKt.getJsonObject(jsonElement2).get("content")) == null) ? null : JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement3));
                                                    if (failure instanceof Result.Failure) {
                                                        failure = null;
                                                    }
                                                    String str6 = (String) failure;
                                                    if (str6 != null) {
                                                        sb.append(str6);
                                                        OpenRouterStreamingService.StreamChunk.Content content = new OpenRouterStreamingService.StreamChunk.Content(str6);
                                                        this.L$0 = flowCollector;
                                                        this.L$3 = closeable2;
                                                        this.L$4 = str;
                                                        this.L$6 = sb;
                                                        this.L$7 = bufferedReader2;
                                                        this.L$8 = bufferedReader;
                                                        this.label = (byte) 3;
                                                        if (flowCollector.emit(content, this) != coroutineSingletons) {
                                                            bufferedReader4 = bufferedReader;
                                                            bufferedReader5 = bufferedReader2;
                                                            flowCollector2 = flowCollector;
                                                            closeable4 = closeable2;
                                                            sb2 = sb;
                                                            str2 = str;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        bufferedReader3 = bufferedReader2;
                                        flowCollector2 = flowCollector;
                                        obj2 = closeable2;
                                        try {
                                            throw th2;
                                        } finally {
                                        }
                                    }
                                }
                                try {
                                    CharsKt.closeFinally(bufferedReader2, null);
                                    translationContent = OpenRouterServiceKt.parseTranslationContent(StringsKt.lines(str).size(), sb.toString());
                                    if (!(translationContent instanceof Result.Failure)) {
                                        OpenRouterStreamingService.StreamChunk.Complete complete = new OpenRouterStreamingService.StreamChunk.Complete((List) translationContent);
                                        this.L$0 = flowCollector;
                                        this.L$3 = closeable2;
                                        this.L$4 = null;
                                        this.L$6 = translationContent;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.label = (byte) 4;
                                        break;
                                    }
                                    closeable3 = closeable2;
                                    flowCollector2 = flowCollector;
                                    thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(translationContent);
                                    if (thM1866exceptionOrNullimpl != null) {
                                        String message2 = thM1866exceptionOrNullimpl.getMessage();
                                        if (message2 == null) {
                                            message2 = "Parsing failed";
                                        }
                                        OpenRouterStreamingService.StreamChunk.Error error3 = new OpenRouterStreamingService.StreamChunk.Error(message2);
                                        this.L$0 = flowCollector2;
                                        this.L$3 = closeable3;
                                        this.L$4 = null;
                                        this.L$6 = translationContent;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.label = (byte) 5;
                                        break;
                                    }
                                    CharsKt.closeFinally(closeable3, null);
                                    return unit;
                                } catch (Throwable th5) {
                                    th = th5;
                                    flowCollector2 = flowCollector;
                                    r4 = closeable2;
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                            OpenRouterStreamingService.StreamChunk.Error error4 = new OpenRouterStreamingService.StreamChunk.Error("Translation failed: ".concat(OpenRouterServiceKt.apiErrorMessage(responseExecute.code, responseBody.string(), responseExecute.message)));
                            this.L$0 = flowCollector2;
                            this.L$3 = responseExecute;
                            this.L$4 = null;
                            this.label = (byte) 2;
                            if (flowCollector2.emit(error4, this) != coroutineSingletons) {
                                closeable = responseExecute;
                                CharsKt.closeFinally(closeable, null);
                                return unit;
                            }
                        }
                        return coroutineSingletons;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    case 2:
                        closeable = this.L$3;
                        ResultKt.throwOnFailure(obj);
                        CharsKt.closeFinally(closeable, null);
                        return unit;
                    case 3:
                        bufferedReader4 = this.L$8;
                        ?? r3 = this.L$7;
                        sb2 = (StringBuilder) this.L$6;
                        str2 = this.L$4;
                        closeable4 = this.L$3;
                        try {
                            ResultKt.throwOnFailure(obj);
                            bufferedReader5 = r3;
                            str = str2;
                            sb = sb2;
                            closeable2 = closeable4;
                            flowCollector = flowCollector2;
                            bufferedReader2 = bufferedReader5;
                            bufferedReader = bufferedReader4;
                            while (true) {
                                line = bufferedReader.readLine();
                                if (line != null) {
                                }
                            }
                            CharsKt.closeFinally(bufferedReader2, null);
                            translationContent = OpenRouterServiceKt.parseTranslationContent(StringsKt.lines(str).size(), sb.toString());
                            if (!(translationContent instanceof Result.Failure)) {
                            }
                            closeable3 = closeable2;
                            flowCollector2 = flowCollector;
                            thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(translationContent);
                            if (thM1866exceptionOrNullimpl != null) {
                            }
                            CharsKt.closeFinally(closeable3, null);
                            return unit;
                        } catch (Throwable th6) {
                            th2 = th6;
                            obj2 = closeable4;
                            bufferedReader3 = r3;
                            throw th2;
                        }
                    case 4:
                        translationContent = this.L$6;
                        closeable3 = this.L$3;
                        ResultKt.throwOnFailure(obj);
                        thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(translationContent);
                        if (thM1866exceptionOrNullimpl != null) {
                        }
                        CharsKt.closeFinally(closeable3, null);
                        return unit;
                    case 5:
                        closeable3 = this.L$3;
                        ResultKt.throwOnFailure(obj);
                        CharsKt.closeFinally(closeable3, null);
                        return unit;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th7) {
                th = th7;
                obj2 = "data: ";
                th = th;
                r4 = obj2;
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            th = th;
            r4 = obj2;
            throw th;
        }
    }
}
