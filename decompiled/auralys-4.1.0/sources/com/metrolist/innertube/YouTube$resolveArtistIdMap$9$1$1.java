package com.metrolist.innertube;

import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.pages.SearchResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.SemaphoreImpl;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class YouTube$resolveArtistIdMap$9$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $name;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ SemaphoreImpl $semaphore;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YouTube$resolveArtistIdMap$9$1$1(SemaphoreImpl semaphoreImpl, String str, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$semaphore = semaphoreImpl;
        this.$name = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        String str = this.$name;
        SemaphoreImpl semaphoreImpl = this.$semaphore;
        switch (b) {
            case 0:
                return new YouTube$resolveArtistIdMap$9$1$1(semaphoreImpl, str, continuation, (byte) 0);
            default:
                return new YouTube$resolveArtistIdMap$9$1$1(semaphoreImpl, str, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
        }
        return ((YouTube$resolveArtistIdMap$9$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[Catch: all -> 0x0023, TryCatch #1 {all -> 0x0023, blocks: (B:8:0x001b, B:20:0x0049, B:23:0x004e, B:25:0x005a, B:26:0x0065, B:28:0x006b, B:30:0x0073, B:31:0x0077, B:33:0x007d, B:37:0x0098, B:39:0x009c, B:42:0x00a2, B:17:0x003d), top: B:96:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #1 {all -> 0x0023, blocks: (B:8:0x001b, B:20:0x0049, B:23:0x004e, B:25:0x005a, B:26:0x0065, B:28:0x006b, B:30:0x0073, B:31:0x0077, B:33:0x007d, B:37:0x0098, B:39:0x009c, B:42:0x00a2, B:17:0x003d), top: B:96:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f9 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:53:0x00ba, B:65:0x00e8, B:68:0x00ed, B:70:0x00f9, B:71:0x0104, B:73:0x010a, B:75:0x0112, B:76:0x0116, B:78:0x011c, B:82:0x0137, B:84:0x013b, B:87:0x0141, B:62:0x00dc), top: B:94:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0141 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #0 {all -> 0x00c2, blocks: (B:53:0x00ba, B:65:0x00e8, B:68:0x00ed, B:70:0x00f9, B:71:0x0104, B:73:0x010a, B:75:0x0112, B:76:0x0116, B:78:0x011c, B:82:0x0137, B:84:0x013b, B:87:0x0141, B:62:0x00dc), top: B:94:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0148  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM1039searchMVsJJCw;
        SearchResult searchResult;
        String str;
        Object obj2;
        Object objM1039searchMVsJJCw2;
        SearchResult searchResult2;
        String str2;
        Object obj3;
        byte b = this.$r8$classId;
        int i = 0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        SemaphoreImpl semaphoreImpl = this.$semaphore;
        String str3 = this.$name;
        switch (b) {
            case 0:
                byte b2 = this.label;
                try {
                    if (b2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        if (semaphoreImpl.acquire(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            objM1039searchMVsJJCw = ((Result) obj).value;
                            if (objM1039searchMVsJJCw instanceof Result.Failure) {
                                objM1039searchMVsJJCw = null;
                            }
                            searchResult = (SearchResult) objM1039searchMVsJJCw;
                            String string = StringsKt.trim(str3).toString();
                            if (searchResult == null) {
                                List list = searchResult.items;
                                ArrayList arrayList = new ArrayList();
                                for (Object obj4 : list) {
                                    if (obj4 instanceof ArtistItem) {
                                        arrayList.add(obj4);
                                    }
                                }
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        if (StringsKt__StringsJVMKt.equals(StringsKt.trim(((ArtistItem) obj2).title).toString(), string, true)) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                ArtistItem artistItem = (ArtistItem) obj2;
                                str = artistItem != null ? artistItem.id : null;
                            }
                            return str == null ? new Pair(str3, str) : null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    YouTube youTube = YouTube.INSTANCE;
                    this.label = (byte) 2;
                    objM1039searchMVsJJCw = YouTube.INSTANCE.m1039searchMVsJJCw(str3, "EgWKAQIgAWoKEAkQChAFEAMQBA%3D%3D", false, this);
                    if (objM1039searchMVsJJCw == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (objM1039searchMVsJJCw instanceof Result.Failure) {
                    }
                    searchResult = (SearchResult) objM1039searchMVsJJCw;
                    String string2 = StringsKt.trim(str3).toString();
                    if (searchResult == null) {
                    }
                    return str == null ? new Pair(str3, str) : null;
                } finally {
                }
            default:
                byte b3 = this.label;
                try {
                    if (b3 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        if (semaphoreImpl.acquire(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            objM1039searchMVsJJCw2 = ((Result) obj).value;
                            if (objM1039searchMVsJJCw2 instanceof Result.Failure) {
                                objM1039searchMVsJJCw2 = null;
                            }
                            searchResult2 = (SearchResult) objM1039searchMVsJJCw2;
                            String string3 = StringsKt.trim(str3).toString();
                            if (searchResult2 == null) {
                                List list2 = searchResult2.items;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj5 : list2) {
                                    if (obj5 instanceof ArtistItem) {
                                        arrayList2.add(obj5);
                                    }
                                }
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        obj3 = arrayList2.get(i);
                                        i++;
                                        if (StringsKt__StringsJVMKt.equals(StringsKt.trim(((ArtistItem) obj3).title).toString(), string3, true)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                ArtistItem artistItem2 = (ArtistItem) obj3;
                                str2 = artistItem2 != null ? artistItem2.id : null;
                            }
                            return str2 == null ? new Pair(str3, str2) : null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    YouTube youTube2 = YouTube.INSTANCE;
                    this.label = (byte) 2;
                    objM1039searchMVsJJCw2 = YouTube.INSTANCE.m1039searchMVsJJCw(str3, "EgWKAQIgAWoKEAkQChAFEAMQBA%3D%3D", false, this);
                    if (objM1039searchMVsJJCw2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (objM1039searchMVsJJCw2 instanceof Result.Failure) {
                    }
                    searchResult2 = (SearchResult) objM1039searchMVsJJCw2;
                    String string32 = StringsKt.trim(str3).toString();
                    if (searchResult2 == null) {
                    }
                    return str2 == null ? new Pair(str3, str2) : null;
                } finally {
                }
        }
    }
}
