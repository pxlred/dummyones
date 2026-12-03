package com.metrolist.music.api;

import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonImpl;
import kotlinx.serialization.json.JsonObject;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.connection.RealCall;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class OpenRouterService$translate$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $apiKey;
    public final /* synthetic */ String $baseUrl;
    public final /* synthetic */ String $customSystemPrompt;
    public final /* synthetic */ byte $maxRetries;
    public final /* synthetic */ String $mode;
    public final /* synthetic */ String $model;
    public final /* synthetic */ String $targetLanguage;
    public final /* synthetic */ String $text;
    public int I$0;
    public int I$1;
    public int I$2;
    public String L$0;
    public String L$1;
    public String L$2;
    public String L$3;
    public String L$4;
    public String L$5;
    public String L$6;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OpenRouterService$translate$2(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, Continuation continuation) {
        super(2, continuation);
        this.$text = str;
        this.$maxRetries = i;
        this.$targetLanguage = str2;
        this.$model = str3;
        this.$mode = str4;
        this.$customSystemPrompt = str5;
        this.$baseUrl = str6;
        this.$apiKey = str7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OpenRouterService$translate$2(this.$text, this.$maxRetries, this.$targetLanguage, this.$model, this.$mode, this.$customSystemPrompt, this.$baseUrl, this.$apiKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenRouterService$translate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x01f6 -> B:90:0x01f9). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        byte b;
        byte b2;
        String str2;
        int i;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Throwable th;
        String contentOrNull;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        boolean z = this.label;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            String str10 = this.$text;
            if (StringsKt.isBlank(str10)) {
                return new Result(new Result.Failure(new Exception("Input text is empty")));
            }
            byte b3 = this.$maxRetries;
            String str11 = this.$targetLanguage;
            String str12 = this.$model;
            String str13 = this.$mode;
            String str14 = this.$customSystemPrompt;
            str = this.$baseUrl;
            b = b3;
            b2 = b;
            str2 = this.$apiKey;
            i = 0;
            str3 = str14;
            str4 = str13;
            str5 = str12;
            str6 = str11;
            str7 = str10;
            if (i >= b2) {
            }
        } else {
            if (!z) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i2 = this.I$2;
            ?? r5 = this.I$1;
            ?? r6 = this.I$0;
            String str15 = this.L$6;
            String str16 = this.L$5;
            String str17 = this.L$4;
            String str18 = this.L$3;
            String str19 = this.L$2;
            String str20 = this.L$1;
            String str21 = this.L$0;
            ResultKt.throwOnFailure(obj);
            str = str16;
            str5 = str19;
            str3 = str17;
            str4 = str18;
            b2 = r6;
            str2 = str15;
            str6 = str20;
            str7 = str21;
            b = r5;
            i = i2 + 1;
            if (i >= b2) {
                return new Result(new Result.Failure(new Exception("Max retries exceeded")));
            }
            try {
                try {
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
                str8 = str;
                str9 = str3;
            }
            boolean zIsBlank = StringsKt.isBlank(str);
            String str22 = str;
            str9 = str3;
            str8 = str22;
            try {
            } catch (Exception e3) {
                e = e3;
                if (i != b - 1) {
                }
            }
            JsonObject jsonObjectBuildTranslationRequest = OpenRouterServiceKt.buildTranslationRequest(str7, str6, str5, str4, str9, zIsBlank ? "https://openrouter.ai/api/v1/chat/completions" : str22, false);
            Request.Builder builder = new Request.Builder();
            builder.url(StringsKt.isBlank(str8) ? "https://openrouter.ai/api/v1/chat/completions" : str8);
            if (!StringsKt.isBlank(str2)) {
                builder.addHeader(HttpHeaders.Authorization, "Bearer " + StringsKt.trim(str2).toString());
            }
            builder.addHeader(HttpHeaders.ContentType, "application/json");
            builder.addHeader("HTTP-Referer", "https://github.com/MetrolistGroup/Metrolist");
            builder.addHeader("X-Title", "Auralys");
            RequestBody.Companion companion = RequestBody.Companion;
            String string = jsonObjectBuildTranslationRequest.toString();
            MediaType mediaType = OpenRouterService.jsonMediaType;
            companion.getClass();
            builder.method("POST", RequestBody.Companion.create(string, mediaType));
            Request request = new Request(builder);
            OkHttpClient okHttpClient = OpenRouterService.client;
            okHttpClient.getClass();
            try {
            } catch (Exception e4) {
                e = e4;
            }
            try {
            } catch (Exception e5) {
                e = e5;
                if (i != b - 1) {
                    return new Result(new Result.Failure(e));
                }
                this.L$0 = str7;
                this.L$1 = str6;
                this.L$2 = str5;
                this.L$3 = str4;
                this.L$4 = str9;
                String str23 = str8;
                this.L$5 = str23;
                this.L$6 = str2;
                this.I$0 = b2;
                this.I$1 = b;
                this.I$2 = i;
                this.label = true;
                Object objDelay = AwaitKt.delay((i + 1) * 1000, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objDelay == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i2 = i;
                str3 = str9;
                str = str23;
                i = i2 + 1;
                if (i >= b2) {
                }
            }
            Response responseExecute = new RealCall(okHttpClient, request, false).execute();
            try {
                String strString = responseExecute.body.string();
                if (!responseExecute.isSuccessful) {
                    try {
                        String strApiErrorMessage = OpenRouterServiceKt.apiErrorMessage(responseExecute.code, strString, responseExecute.message);
                        if (responseExecute.code >= 500) {
                            throw new Exception(strApiErrorMessage);
                        }
                        Result result = new Result(new Result.Failure(new Exception("Translation failed: " + strApiErrorMessage)));
                        responseExecute.close();
                        return result;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CharsKt.closeFinally(responseExecute, th);
                            throw th3;
                        }
                    }
                }
                JsonImpl jsonImpl = OpenRouterServiceKt.translationJson;
                String str24 = "";
                if (strString == null) {
                    strString = "";
                }
                JsonElement jsonElement3 = (JsonElement) JsonElementKt.getJsonObject(jsonImpl.parseToJsonElement(strString)).get("choices");
                if (jsonElement3 != null) {
                    try {
                        JsonElement jsonElement4 = (JsonElement) CollectionsKt.getOrNull(0, JsonElementKt.getJsonArray(jsonElement3));
                        if (jsonElement4 != null && (jsonElement = (JsonElement) JsonElementKt.getJsonObject(jsonElement4).get(ContentType.Message.TYPE)) != null && (jsonElement2 = (JsonElement) JsonElementKt.getJsonObject(jsonElement).get("content")) != null) {
                            contentOrNull = JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement2));
                        }
                        if (contentOrNull == null) {
                            str24 = contentOrNull;
                        }
                        Result result2 = new Result(OpenRouterServiceKt.parseTranslationContent(StringsKt.lines(str7).size(), str24));
                        responseExecute.close();
                        return result2;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        throw th;
                    }
                }
                contentOrNull = null;
                if (contentOrNull == null) {
                }
                Result result22 = new Result(OpenRouterServiceKt.parseTranslationContent(StringsKt.lines(str7).size(), str24));
                responseExecute.close();
                return result22;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }
}
