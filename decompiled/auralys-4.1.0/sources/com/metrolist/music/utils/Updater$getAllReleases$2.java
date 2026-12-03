package com.metrolist.music.utils;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import com.metrolist.innertube.YouTube;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistSongMap;
import com.metrolist.music.listentogether.ListenTogetherClient;
import com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$12$1$1$1$1;
import com.metrolist.music.viewmodels.LocalPlaylistViewModel;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentDisposition;
import io.ktor.http.HttpMethod;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Updater$getAllReleases$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId = 2;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$2;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Updater$getAllReleases$2(MusicDatabase musicDatabase, LocalPlaylistViewModel localPlaylistViewModel, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.L$2 = musicDatabase;
        this.L$0 = localPlaylistViewModel;
        this.I$0 = i;
        this.I$1 = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Updater$getAllReleases$2 updater$getAllReleases$2 = new Updater$getAllReleases$2(2, continuation);
                updater$getAllReleases$2.L$0 = obj;
                return updater$getAllReleases$2;
            case 1:
                return new Updater$getAllReleases$2((ListenTogetherClient) this.L$0, continuation);
            case 2:
                return new Updater$getAllReleases$2(this.I$1, (ArrayList) this.L$2, (LazyGridState) this.L$0, continuation);
            default:
                return new Updater$getAllReleases$2((MusicDatabase) this.L$2, (LocalPlaylistViewModel) this.L$0, this.I$0, this.I$1, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case 1:
                ((Updater$getAllReleases$2) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return ((Updater$getAllReleases$2) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e6 A[Catch: all -> 0x023b, TryCatch #0 {all -> 0x023b, blocks: (B:73:0x0142, B:95:0x01d7, B:102:0x0238, B:98:0x01e6, B:100:0x01ed, B:101:0x0231, B:87:0x017c, B:91:0x01be, B:77:0x015a, B:80:0x0163, B:82:0x016b, B:83:0x016f), top: B:108:0x0134 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.metrolist.music.utils.Updater$getAllReleases$2, kotlin.coroutines.Continuation, kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.SuspendLambda] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.metrolist.music.utils.Updater$getAllReleases$2, kotlin.coroutines.jvm.internal.SuspendLambda] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r1v22, types: [com.metrolist.music.db.MusicDatabase] */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.metrolist.innertube.YouTube] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x010d -> B:64:0x0112). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x01d2 -> B:95:0x01d7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object failure;
        ArrayList arrayList;
        int i;
        int i2;
        Object objExecute;
        ArrayList arrayList2;
        int i3;
        int i4;
        Object objBodyAsText$default;
        int i5;
        ListenTogetherClient listenTogetherClient;
        ?? ScrollToItem$default = this;
        byte b = ScrollToItem$default.$r8$classId;
        Object obj2 = Unit.INSTANCE;
        int iMax = 0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (b) {
            case 0:
                byte b2 = ScrollToItem$default.label;
                try {
                } catch (Throwable th) {
                    failure = new Result.Failure(th);
                }
                if (b2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!Updater.cachedAllReleases.isEmpty()) {
                        failure = Updater.cachedAllReleases;
                        return new Result(failure);
                    }
                    arrayList = new ArrayList();
                    i = 1;
                    i2 = 1;
                    if (i != 0) {
                        HttpClient httpClient = Updater.client;
                        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                        HttpRequestKt.url(httpRequestBuilder, "https://api.github.com/repos/MetrolistGroup/Metrolist/releases?page=" + i2 + "&per_page=30");
                        httpRequestBuilder.setMethod(HttpMethod.Get);
                        ?? httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                        ScrollToItem$default.L$0 = null;
                        ScrollToItem$default.L$2 = arrayList;
                        ScrollToItem$default.I$0 = i2;
                        ScrollToItem$default.I$1 = i;
                        ScrollToItem$default.label = (byte) 1;
                        objExecute = httpStatement.execute(ScrollToItem$default);
                        if (objExecute != coroutineSingletons) {
                        }
                    }
                    List list = arrayList;
                    Updater.cachedAllReleases = list;
                    failure = list;
                    return new Result(failure);
                }
                if (b2 != 1) {
                    if (b2 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i6 = ScrollToItem$default.I$1;
                    i3 = ScrollToItem$default.I$0;
                    ?? r4 = (List) ScrollToItem$default.L$2;
                    ResultKt.throwOnFailure(obj);
                    int i7 = i6;
                    arrayList = r4;
                    objBodyAsText$default = obj;
                    JSONArray jSONArray = new JSONArray((String) objBodyAsText$default);
                    if (jSONArray.length() != 0) {
                        int length = jSONArray.length();
                        for (int i8 = iMax; i8 < length; i8++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i8);
                            String string = jSONObject.getString("tag_name");
                            string.getClass();
                            String string2 = jSONObject.getString(ContentDisposition.Parameters.Name);
                            string2.getClass();
                            String string3 = jSONObject.getString("body");
                            string3.getClass();
                            String string4 = jSONObject.getString("published_at");
                            string4.getClass();
                            Updater updater = Updater.INSTANCE;
                            JSONArray jSONArray2 = jSONObject.getJSONArray("assets");
                            jSONArray2.getClass();
                            arrayList.add(new ReleaseInfo(string, string2, string3, string4, Updater.parseAssets(jSONArray2)));
                        }
                        int i9 = i7;
                        i2 = i3 + 1;
                        i = i9;
                        iMax = 0;
                        if (i != 0 && i2 <= 10) {
                            HttpClient httpClient2 = Updater.client;
                            HttpRequestBuilder httpRequestBuilder2 = new HttpRequestBuilder();
                            HttpRequestKt.url(httpRequestBuilder2, "https://api.github.com/repos/MetrolistGroup/Metrolist/releases?page=" + i2 + "&per_page=30");
                            httpRequestBuilder2.setMethod(HttpMethod.Get);
                            ?? httpStatement2 = new HttpStatement(httpRequestBuilder2, httpClient2);
                            ScrollToItem$default.L$0 = null;
                            ScrollToItem$default.L$2 = arrayList;
                            ScrollToItem$default.I$0 = i2;
                            ScrollToItem$default.I$1 = i;
                            ScrollToItem$default.label = (byte) 1;
                            objExecute = httpStatement2.execute(ScrollToItem$default);
                            if (objExecute != coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            int i10 = i2;
                            arrayList2 = arrayList;
                            i4 = i;
                            i3 = i10;
                            ScrollToItem$default.L$0 = null;
                            ScrollToItem$default.L$2 = arrayList2;
                            ScrollToItem$default.I$0 = i3;
                            ScrollToItem$default.I$1 = i4;
                            ScrollToItem$default.label = (byte) 2;
                            objBodyAsText$default = HttpResponseKt.bodyAsText$default((HttpResponse) objExecute, null, ScrollToItem$default, 1, null);
                            if (objBodyAsText$default != coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            ArrayList arrayList3 = arrayList2;
                            i7 = i4;
                            arrayList = arrayList3;
                            JSONArray jSONArray3 = new JSONArray((String) objBodyAsText$default);
                            if (jSONArray3.length() != 0) {
                            }
                        }
                    }
                    List list2 = arrayList;
                    Updater.cachedAllReleases = list2;
                    failure = list2;
                    return new Result(failure);
                }
                i4 = ScrollToItem$default.I$1;
                i3 = ScrollToItem$default.I$0;
                ?? r42 = (List) ScrollToItem$default.L$2;
                ResultKt.throwOnFailure(obj);
                objExecute = obj;
                arrayList2 = r42;
                ScrollToItem$default.L$0 = null;
                ScrollToItem$default.L$2 = arrayList2;
                ScrollToItem$default.I$0 = i3;
                ScrollToItem$default.I$1 = i4;
                ScrollToItem$default.label = (byte) 2;
                objBodyAsText$default = HttpResponseKt.bodyAsText$default((HttpResponse) objExecute, null, ScrollToItem$default, 1, null);
                if (objBodyAsText$default != coroutineSingletons) {
                }
            case 1:
                ListenTogetherClient listenTogetherClient2 = (ListenTogetherClient) ScrollToItem$default.L$0;
                byte b3 = ScrollToItem$default.label;
                if (b3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    i5 = 3;
                    listenTogetherClient = listenTogetherClient2;
                    if (iMax < i5) {
                    }
                    do {
                        String str = ListenTogetherClient.DEFAULT_SERVER_URL;
                        listenTogetherClient2.acquireWakeLock();
                        listenTogetherClient2.sendTimeSyncPing();
                        ScrollToItem$default.L$2 = null;
                        ScrollToItem$default.label = (byte) 2;
                    } while (AwaitKt.delay(25000L, ScrollToItem$default) != coroutineSingletons);
                    return coroutineSingletons;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    do {
                        String str2 = ListenTogetherClient.DEFAULT_SERVER_URL;
                        listenTogetherClient2.acquireWakeLock();
                        listenTogetherClient2.sendTimeSyncPing();
                        ScrollToItem$default.L$2 = null;
                        ScrollToItem$default.label = (byte) 2;
                    } while (AwaitKt.delay(25000L, ScrollToItem$default) != coroutineSingletons);
                    return coroutineSingletons;
                }
                int i11 = ScrollToItem$default.I$1;
                int i12 = ScrollToItem$default.I$0;
                listenTogetherClient = (ListenTogetherClient) ScrollToItem$default.L$2;
                ResultKt.throwOnFailure(obj);
                int i13 = i12;
                iMax = i11 + 1;
                i5 = i13;
                if (iMax < i5) {
                    String str3 = ListenTogetherClient.DEFAULT_SERVER_URL;
                    listenTogetherClient.sendTimeSyncPing();
                    ScrollToItem$default.L$2 = listenTogetherClient;
                    ScrollToItem$default.I$0 = i5;
                    ScrollToItem$default.I$1 = iMax;
                    ScrollToItem$default.label = (byte) 1;
                    if (AwaitKt.delay(250L, ScrollToItem$default) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    int i14 = iMax;
                    i12 = i5;
                    i11 = i14;
                    int i132 = i12;
                    iMax = i11 + 1;
                    i5 = i132;
                    if (iMax < i5) {
                    }
                }
                do {
                    String str22 = ListenTogetherClient.DEFAULT_SERVER_URL;
                    listenTogetherClient2.acquireWakeLock();
                    listenTogetherClient2.sendTimeSyncPing();
                    ScrollToItem$default.L$2 = null;
                    ScrollToItem$default.label = (byte) 2;
                } while (AwaitKt.delay(25000L, ScrollToItem$default) != coroutineSingletons);
                return coroutineSingletons;
            case 2:
                LazyGridState lazyGridState = (LazyGridState) ScrollToItem$default.L$0;
                byte b4 = ScrollToItem$default.label;
                try {
                } catch (Exception unused) {
                    ScrollToItem$default.I$0 = iMax;
                    ScrollToItem$default.label = (byte) 2;
                    ScrollToItem$default = LazyGridState.scrollToItem$default(lazyGridState, iMax, ScrollToItem$default);
                    if (ScrollToItem$default != coroutineSingletons) {
                        return obj2;
                    }
                }
                if (b4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    iMax = Math.max(0, ScrollToItem$default.I$1);
                    if (iMax < 0 || iMax >= ((ArrayList) ScrollToItem$default.L$2).size()) {
                        return obj2;
                    }
                    ScrollToItem$default.I$0 = iMax;
                    ScrollToItem$default.label = (byte) 1;
                    ScrollToItem$default = LazyGridState.animateScrollToItem$default(lazyGridState, iMax, ScrollToItem$default);
                    obj2 = ScrollToItem$default == coroutineSingletons ? coroutineSingletons : coroutineSingletons;
                } else {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            ResultKt.throwOnFailure(obj);
                            return obj2;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iMax = ScrollToItem$default.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                return obj2;
            default:
                ?? r1 = (MusicDatabase) ScrollToItem$default.L$2;
                int i15 = ScrollToItem$default.I$0;
                LocalPlaylistViewModel localPlaylistViewModel = (LocalPlaylistViewModel) ScrollToItem$default.L$0;
                byte b5 = ScrollToItem$default.label;
                if (b5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LocalPlaylistScreenKt$LocalPlaylistScreen$12$1$1$1$1 localPlaylistScreenKt$LocalPlaylistScreen$12$1$1$1$1 = new LocalPlaylistScreenKt$LocalPlaylistScreen$12$1$1$1$1(localPlaylistViewModel, ScrollToItem$default.I$1, i15, null);
                    ScrollToItem$default.label = (byte) 1;
                    if (r1.withTransaction(localPlaylistScreenKt$LocalPlaylistScreen$12$1$1$1$1, ScrollToItem$default) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (b5 != 1) {
                    if (b5 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Object obj3 = ((Result) obj).value;
                    return obj2;
                }
                ResultKt.throwOnFailure(obj);
                Playlist playlist = (Playlist) localPlaylistViewModel.playlist.$$delegate_0.getValue();
                String str4 = playlist != null ? playlist.playlist.browseId : null;
                if (str4 == null) {
                    return obj2;
                }
                List listPlaylistSongMaps = r1.playlistSongMaps(localPlaylistViewModel.playlistId);
                PlaylistSongMap playlistSongMap = (PlaylistSongMap) CollectionsKt.getOrNull(i15, listPlaylistSongMaps);
                String str5 = playlistSongMap != null ? playlistSongMap.setVideoId : null;
                PlaylistSongMap playlistSongMap2 = (PlaylistSongMap) CollectionsKt.getOrNull(i15 + 1, listPlaylistSongMaps);
                String str6 = playlistSongMap2 != null ? playlistSongMap2.setVideoId : null;
                if (str5 == null) {
                    return obj2;
                }
                ?? r12 = YouTube.INSTANCE;
                ScrollToItem$default.label = (byte) 2;
                if (r12.m1019moveSongPlaylistBWLJW6A(str4, str5, str6, ScrollToItem$default) != coroutineSingletons) {
                    return obj2;
                }
                return coroutineSingletons;
        }
    }

    public /* synthetic */ Updater$getAllReleases$2(int i, Continuation continuation) {
        super(i, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Updater$getAllReleases$2(int i, ArrayList arrayList, LazyGridState lazyGridState, Continuation continuation) {
        super(2, continuation);
        this.I$1 = i;
        this.L$2 = arrayList;
        this.L$0 = lazyGridState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Updater$getAllReleases$2(ListenTogetherClient listenTogetherClient, Continuation continuation) {
        super(2, continuation);
        this.L$0 = listenTogetherClient;
    }
}
