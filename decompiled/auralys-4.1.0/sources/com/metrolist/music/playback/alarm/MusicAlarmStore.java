package com.metrolist.music.playback.alarm;

import android.content.Context;
import androidx.datastore.preferences.core.MutablePreferences;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.utils.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MusicAlarmStore {
    public static final MusicAlarmStore INSTANCE = new MusicAlarmStore();

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.alarm.MusicAlarmStore$load$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public Context L$0;
        public MusicAlarmStore L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MusicAlarmStore.this.load(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.alarm.MusicAlarmStore$save$1, reason: invalid class name and case insensitive filesystem */
    public final class C01781 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C01781(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MusicAlarmStore.this.save(null, null, this);
        }
    }

    public static ListBuilder parse(String str) {
        Object failure;
        Object failure2;
        try {
            failure = new JSONArray(str);
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (Result.m1866exceptionOrNullimpl(failure) != null) {
            return null;
        }
        JSONArray jSONArray = (JSONArray) failure;
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                try {
                    String strOptString = jSONObjectOptJSONObject.optString("id");
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = UUID.randomUUID().toString();
                    }
                    String str2 = strOptString;
                    str2.getClass();
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enabled", true);
                    int iCoerceIn = UuidKt.coerceIn(jSONObjectOptJSONObject.optInt("hour", 7), 0, 23);
                    int iCoerceIn2 = UuidKt.coerceIn(jSONObjectOptJSONObject.optInt("minute", 0), 0, 59);
                    String strOptString2 = jSONObjectOptJSONObject.optString("playlistId");
                    strOptString2.getClass();
                    failure2 = new MusicAlarmEntry(str2, zOptBoolean, iCoerceIn, iCoerceIn2, strOptString2, jSONObjectOptJSONObject.optBoolean("randomSong", false), jSONObjectOptJSONObject.optLong("nextTriggerAt", -1L));
                } catch (Throwable th2) {
                    failure2 = new Result.Failure(th2);
                }
                if (failure2 instanceof Result.Failure) {
                    failure2 = null;
                }
                MusicAlarmEntry musicAlarmEntry = (MusicAlarmEntry) failure2;
                if (musicAlarmEntry != null) {
                    listBuilderCreateListBuilder.add(musicAlarmEntry);
                }
            }
        }
        return CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder);
    }

    public static String serialize(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MusicAlarmEntry musicAlarmEntry = (MusicAlarmEntry) it.next();
            jSONArray.put(new JSONObject().put("id", musicAlarmEntry.id).put("enabled", musicAlarmEntry.enabled).put("hour", musicAlarmEntry.hour).put("minute", musicAlarmEntry.minute).put("playlistId", musicAlarmEntry.playlistId).put("randomSong", musicAlarmEntry.randomSong).put("nextTriggerAt", musicAlarmEntry.nextTriggerAt));
        }
        String string = jSONArray.toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:33:0x007c, B:36:0x0089, B:38:0x0092, B:40:0x009b, B:42:0x00a5, B:44:0x00ac, B:46:0x00b6, B:47:0x00ba, B:49:0x00c5, B:51:0x00cc, B:55:0x00db, B:57:0x00e5, B:59:0x00ee, B:61:0x00f8, B:62:0x00fc, B:65:0x0107, B:66:0x0114, B:68:0x011e, B:70:0x0125, B:72:0x012f, B:73:0x0133, B:75:0x013e, B:77:0x0145, B:81:0x0154, B:83:0x015e, B:85:0x0167, B:87:0x0171, B:88:0x0175, B:91:0x0181), top: B:107:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:33:0x007c, B:36:0x0089, B:38:0x0092, B:40:0x009b, B:42:0x00a5, B:44:0x00ac, B:46:0x00b6, B:47:0x00ba, B:49:0x00c5, B:51:0x00cc, B:55:0x00db, B:57:0x00e5, B:59:0x00ee, B:61:0x00f8, B:62:0x00fc, B:65:0x0107, B:66:0x0114, B:68:0x011e, B:70:0x0125, B:72:0x012f, B:73:0x0133, B:75:0x013e, B:77:0x0145, B:81:0x0154, B:83:0x015e, B:85:0x0167, B:87:0x0171, B:88:0x0175, B:91:0x0181), top: B:107:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object load(Context context, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        Context context2;
        Context context3;
        Flow data;
        ListBuilder listBuilder;
        Object failure;
        EmptyList emptyList;
        String str;
        MusicAlarmStore musicAlarmStore = this;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = musicAlarmStore.new AnonymousClass1(continuationImpl);
            }
        }
        Object objFirst = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        Object obj = EmptyList.INSTANCE;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            contextCreateDeviceProtectedStorageContext.getClass();
            String string = contextCreateDeviceProtectedStorageContext.getSharedPreferences("alarm_store", 0).getString("alarm_entries", null);
            if (string == null) {
                string = "";
            }
            if (!StringsKt.isBlank(string) && (listBuilder = parse(string)) != null) {
                return listBuilder;
            }
            try {
                data = UtilsKt.getDataStore(context).getData();
                context2 = context;
            } catch (Throwable th) {
                th = th;
                context2 = context;
            }
            try {
                anonymousClass1.L$0 = context2;
                anonymousClass1.L$2 = musicAlarmStore;
                anonymousClass1.label = 1;
                objFirst = StateFlowKt.first(data, anonymousClass1);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objFirst == coroutineSingletons) {
                    return coroutineSingletons;
                }
                context3 = context2;
                MutablePreferences mutablePreferences = (MutablePreferences) objFirst;
                str = (String) mutablePreferences.get(PreferenceKeysKt.AlarmEntriesKey);
                if (str == null) {
                }
                if (StringsKt.isBlank(str)) {
                }
            } catch (Throwable th2) {
                th = th2;
                context3 = context2;
                failure = new Result.Failure(th);
                if (Result.m1866exceptionOrNullimpl(failure) == null) {
                }
                emptyList = (List) obj;
                if (!emptyList.isEmpty()) {
                }
                return obj;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            musicAlarmStore = anonymousClass1.L$2;
            context3 = anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objFirst);
                MutablePreferences mutablePreferences2 = (MutablePreferences) objFirst;
                str = (String) mutablePreferences2.get(PreferenceKeysKt.AlarmEntriesKey);
                if (str == null) {
                    str = "";
                }
                if (StringsKt.isBlank(str)) {
                    musicAlarmStore.getClass();
                    failure = parse(str);
                    if (failure == null) {
                        Boolean bool = (Boolean) mutablePreferences2.get(PreferenceKeysKt.AlarmEnabledKey);
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        Integer num = (Integer) mutablePreferences2.get(PreferenceKeysKt.AlarmHourKey);
                        int iIntValue = num != null ? num.intValue() : 7;
                        Integer num2 = (Integer) mutablePreferences2.get(PreferenceKeysKt.AlarmMinuteKey);
                        int iIntValue2 = num2 != null ? num2.intValue() : 0;
                        String str2 = (String) mutablePreferences2.get(PreferenceKeysKt.AlarmPlaylistIdKey);
                        String str3 = str2 == null ? "" : str2;
                        Boolean bool2 = (Boolean) mutablePreferences2.get(PreferenceKeysKt.AlarmRandomSongKey);
                        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                        Long l = (Long) mutablePreferences2.get(PreferenceKeysKt.AlarmNextTriggerAtKey);
                        failure = StringsKt.isBlank(str3) ? obj : CollectionsKt__IterablesKt.listOf(new MusicAlarmEntry("legacy-main-alarm", zBooleanValue, iIntValue, iIntValue2, str3, zBooleanValue2, l != null ? l.longValue() : -1L));
                    }
                } else {
                    Boolean bool3 = (Boolean) mutablePreferences2.get(PreferenceKeysKt.AlarmEnabledKey);
                    boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                    Integer num3 = (Integer) mutablePreferences2.get(PreferenceKeysKt.AlarmHourKey);
                    int iIntValue3 = num3 != null ? num3.intValue() : 7;
                    Integer num4 = (Integer) mutablePreferences2.get(PreferenceKeysKt.AlarmMinuteKey);
                    int iIntValue4 = num4 != null ? num4.intValue() : 0;
                    String str4 = (String) mutablePreferences2.get(PreferenceKeysKt.AlarmPlaylistIdKey);
                    String str5 = str4 == null ? "" : str4;
                    Boolean bool4 = (Boolean) mutablePreferences2.get(PreferenceKeysKt.AlarmRandomSongKey);
                    boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
                    Long l2 = (Long) mutablePreferences2.get(PreferenceKeysKt.AlarmNextTriggerAtKey);
                    long jLongValue = l2 != null ? l2.longValue() : -1L;
                    musicAlarmStore.getClass();
                    if (!StringsKt.isBlank(str5)) {
                        failure = CollectionsKt__IterablesKt.listOf(new MusicAlarmEntry("legacy-main-alarm", zBooleanValue3, iIntValue3, iIntValue4, str5, zBooleanValue4, jLongValue));
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                failure = new Result.Failure(th);
                if (Result.m1866exceptionOrNullimpl(failure) == null) {
                }
                emptyList = (List) obj;
                if (!emptyList.isEmpty()) {
                }
                return obj;
            }
        }
        if (Result.m1866exceptionOrNullimpl(failure) == null) {
            obj = failure;
        }
        emptyList = (List) obj;
        if (!emptyList.isEmpty()) {
            Context contextCreateDeviceProtectedStorageContext2 = context3.createDeviceProtectedStorageContext();
            contextCreateDeviceProtectedStorageContext2.getClass();
            contextCreateDeviceProtectedStorageContext2.getSharedPreferences("alarm_store", 0).edit().putString("alarm_entries", serialize(emptyList)).apply();
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object save(Context context, ArrayList arrayList, ContinuationImpl continuationImpl) {
        C01781 c01781;
        if (continuationImpl instanceof C01781) {
            c01781 = (C01781) continuationImpl;
            int i = c01781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01781.label = i - Integer.MIN_VALUE;
            } else {
                c01781 = new C01781(continuationImpl);
            }
        }
        Object obj = c01781.result;
        int i2 = c01781.label;
        Continuation continuation = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            contextCreateDeviceProtectedStorageContext.getClass();
            contextCreateDeviceProtectedStorageContext.getSharedPreferences("alarm_store", 0).edit().putString("alarm_entries", serialize(arrayList)).apply();
            DownloadUtil.AnonymousClass2 anonymousClass2 = new DownloadUtil.AnonymousClass2((Object) arrayList, continuation, (byte) 21);
            c01781.label = 1;
            Object objSafeDataStoreEdit = UtilsKt.safeDataStoreEdit(context, anonymousClass2, c01781);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objSafeDataStoreEdit == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
