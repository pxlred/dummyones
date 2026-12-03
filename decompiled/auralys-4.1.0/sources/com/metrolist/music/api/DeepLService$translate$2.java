package com.metrolist.music.api;

import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.connection.RealCall;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DeepLService$translate$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $apiKey;
    public final /* synthetic */ String $formality;
    public final /* synthetic */ byte $maxRetries;
    public final /* synthetic */ String $targetLanguage;
    public final /* synthetic */ String $text;
    public int I$0;
    public int I$1;
    public List L$0;
    public String L$1;
    public String L$2;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DeepLService$translate$2(String str, String str2, String str3, int i, String str4, Continuation continuation) {
        super(2, continuation);
        this.$text = str;
        this.$targetLanguage = str2;
        this.$apiKey = str3;
        this.$maxRetries = i;
        this.$formality = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeepLService$translate$2(this.$text, this.$targetLanguage, this.$apiKey, this.$maxRetries, this.$formality, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepLService$translate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(16:142|64|(3:67|68|65)|147|69|(1:71)|72|73|146|74|(1:76)(1:79)|80|81|(1:(2:103|(5:125|126|133|(3:136|137|(2:138|139)(0))|135)(5:107|(2:110|108)|148|111|(2:113|114)(2:115|(2:117|118)(5:119|(2:122|120)|149|123|124))))(1:102))(3:83|84|(2:86|87)(7:140|91|(1:93)|94|(1:96)|99|100))|90|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01c2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c3, code lost:
    
        r6 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ea, code lost:
    
        if (kotlinx.coroutines.AwaitKt.delay(r9, r23) == r13) goto L135;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x0306 -> B:137:0x030b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x01ee -> B:63:0x011c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws JSONException {
        long j;
        int size;
        List list;
        String str;
        int i;
        String str2;
        boolean z;
        String str3;
        int i2;
        char c;
        Exception e;
        String strOptString;
        byte b = this.label;
        byte b2 = this.$maxRetries;
        String str4 = this.$apiKey;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b == 0) {
            j = 1000;
            ResultKt.throwOnFailure(obj);
            String str5 = this.$text;
            if (StringsKt.isBlank(str5)) {
                return new Result(new Result.Failure(new Exception("Input text is empty")));
            }
            List listLines = StringsKt.lines(str5);
            size = listLines.size();
            Locale locale = Locale.ROOT;
            String str6 = this.$targetLanguage;
            String lowerCase = str6.toLowerCase(locale);
            lowerCase.getClass();
            String strTake = "ZH";
            switch (lowerCase.hashCode()) {
                case -371515459:
                    if (!lowerCase.equals("zh-hans")) {
                        String upperCase = str6.toUpperCase(locale);
                        upperCase.getClass();
                        strTake = StringsKt.take(2, upperCase);
                        break;
                    }
                    break;
                case -371515458:
                    if (!lowerCase.equals("zh-hant")) {
                    }
                    break;
                case 3241:
                    if (lowerCase.equals("en")) {
                        strTake = "EN-US";
                        break;
                    }
                    break;
                case 3588:
                    if (lowerCase.equals("pt")) {
                        strTake = "PT-PT";
                        break;
                    }
                    break;
                case 3886:
                    if (!lowerCase.equals("zh")) {
                    }
                    break;
                case 96599167:
                    if (lowerCase.equals("en-gb")) {
                        strTake = "EN-GB";
                        break;
                    }
                    break;
                case 96599618:
                    if (!lowerCase.equals("en-us")) {
                    }
                    break;
                case 106936505:
                    if (lowerCase.equals("pt-br")) {
                        strTake = "PT-BR";
                        break;
                    }
                    break;
                case 106936941:
                    if (!lowerCase.equals("pt-pt")) {
                    }
                    break;
                case 115814250:
                    if (!lowerCase.equals("zh-cn")) {
                    }
                    break;
                case 115814786:
                    if (!lowerCase.equals("zh-tw")) {
                    }
                    break;
            }
            list = listLines;
            str = StringsKt__StringsJVMKt.endsWith(str4, ":fx", false) ? "https://api-free.deepl.com/v2/translate" : "https://api.deepl.com/v2/translate";
            i = 0;
            str2 = strTake;
            if (i < b2) {
            }
        } else if (b == 1) {
            j = 1000;
            size = this.I$1;
            i = this.I$0;
            str = this.L$2;
            str2 = this.L$1;
            list = this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                e = e2;
                if (i == b2 - 1) {
                    return new Result(new Result.Failure(e));
                }
                int i3 = size;
                String str7 = str2;
                z = true;
                str3 = str;
                i2 = i + 1;
                this.L$0 = list;
                this.L$1 = str7;
                this.L$2 = str3;
                this.I$0 = i2;
                this.I$1 = i3;
                c = 2;
                this.label = (byte) 2;
                if (AwaitKt.delay(i2 * j, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i < b2) {
            }
        } else {
            if (b != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = this.I$1;
            i2 = this.I$0;
            str3 = this.L$2;
            j = 1000;
            String str8 = this.L$1;
            List list2 = this.L$0;
            ResultKt.throwOnFailure(obj);
            size = i4;
            String str9 = str8;
            list = list2;
            c = 2;
            z = true;
            i = i2;
            str = str3;
            str2 = str9;
            if (i < b2) {
                try {
                } catch (Exception e3) {
                    e = e3;
                }
                JSONObject jSONObject = new JSONObject();
                String str10 = this.$formality;
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put(ContentType.Text.TYPE, jSONArray);
                jSONObject.put("target_lang", str2);
                if (!Intrinsics.areEqual(str10, "default")) {
                    jSONObject.put("formality", str10);
                }
                jSONObject.put("preserve_formatting", true);
                Request.Builder builder = new Request.Builder();
                builder.url(str);
                String string = StringsKt.trim(str4).toString();
                StringBuilder sb = new StringBuilder();
                int i5 = i;
                sb.append("DeepL-Auth-Key ");
                sb.append(string);
                builder.addHeader(HttpHeaders.Authorization, sb.toString());
                builder.addHeader(HttpHeaders.ContentType, "application/json");
                RequestBody.Companion companion = RequestBody.Companion;
                String string2 = jSONObject.toString();
                string2.getClass();
                MediaType mediaType = DeepLService.JSON;
                companion.getClass();
                builder.method("POST", RequestBody.Companion.create(string2, mediaType));
                Request request = new Request(builder);
                OkHttpClient okHttpClient = DeepLService.client;
                okHttpClient.getClass();
                Response responseExecute = new RealCall(okHttpClient, request, false).execute();
                ResponseBody responseBody = responseExecute.body;
                String strString = responseBody != null ? responseBody.string() : null;
                if (responseExecute.isSuccessful) {
                    if (strString != null) {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(strString).optJSONArray("translations");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            IntRange intRangeUntil = UuidKt.until(0, jSONArrayOptJSONArray.length());
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                            Iterator it2 = intRangeUntil.iterator();
                            while (((IntProgressionIterator) it2).hasNext) {
                                arrayList.add(jSONArrayOptJSONArray.getJSONObject(((IntIterator) it2).nextInt()).optString(ContentType.Text.TYPE, ""));
                            }
                            if (arrayList.size() == size) {
                                return new Result(arrayList);
                            }
                            if (arrayList.size() > size) {
                                return new Result(CollectionsKt.take(arrayList, size));
                            }
                            ArrayList arrayList2 = new ArrayList(arrayList);
                            while (arrayList2.size() < size) {
                                arrayList2.add("");
                            }
                            return new Result(arrayList2);
                        }
                        i = i5;
                        int i32 = size;
                        String str72 = str2;
                        z = true;
                        str3 = str;
                        i2 = i + 1;
                        this.L$0 = list;
                        this.L$1 = str72;
                        this.L$2 = str3;
                        this.I$0 = i2;
                        this.I$1 = i32;
                        c = 2;
                        this.label = (byte) 2;
                        if (AwaitKt.delay(i2 * j, this) != coroutineSingletons) {
                            size = i32;
                            str9 = str72;
                            i = i2;
                            str = str3;
                            str2 = str9;
                            if (i < b2) {
                                return new Result(new Result.Failure(new Exception("Max retries exceeded")));
                            }
                        }
                        return coroutineSingletons;
                    }
                    i = i5 + 1;
                } else {
                    if (responseExecute.code < 500) {
                        try {
                            if (strString == null) {
                                strString = "";
                            }
                            strOptString = new JSONObject(strString).optString(ContentType.Message.TYPE);
                            if (strOptString == null) {
                                strOptString = "HTTP " + responseExecute.code + ": " + responseExecute.message;
                            }
                        } catch (Exception unused) {
                            strOptString = "HTTP " + responseExecute.code + ": " + responseExecute.message;
                        }
                        return new Result(new Result.Failure(new Exception("Translation failed: " + strOptString)));
                    }
                    i = i5 + 1;
                    long j2 = i * j;
                    this.L$0 = list;
                    this.L$1 = str2;
                    this.L$2 = str;
                    this.I$0 = i;
                    this.I$1 = size;
                    this.label = (byte) 1;
                }
                if (i < b2) {
                }
            }
        }
    }
}
