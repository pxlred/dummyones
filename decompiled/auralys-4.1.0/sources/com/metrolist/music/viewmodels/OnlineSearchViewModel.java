package com.metrolist.music.viewmodels;

import android.content.Context;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.compose.NavHostKt$NavHost$29$1;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.pages.SearchSummary;
import com.metrolist.innertube.pages.SearchSummaryPage;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.utils.UtilsKt;
import dev.chrisbanes.haze.HazeSourceNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/metrolist/music/viewmodels/OnlineSearchViewModel;", "Landroidx/lifecycle/ViewModel;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class OnlineSearchViewModel extends ViewModel {
    public final Context context;
    public final StateFlowImpl filter;
    public final String query;
    public final ParcelableSnapshotMutableState summaryPage$delegate;
    public final SnapshotStateMap viewStateMap;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.OnlineSearchViewModel$loadSummaryPage$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public SearchSummaryPage L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnlineSearchViewModel.this.loadSummaryPage(this);
        }
    }

    public OnlineSearchViewModel(Context context, SavedStateHandle savedStateHandle) {
        savedStateHandle.getClass();
        this.context = context;
        String str = (String) savedStateHandle.get("query");
        this.query = StringsKt.removePrefix(str == null ? "" : str, "__metrolist_search_query__");
        this.filter = StateFlowKt.MutableStateFlow(null);
        this.summaryPage$delegate = Stack.mutableStateOf$default(null);
        this.viewStateMap = new SnapshotStateMap();
        AwaitKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new HazeSourceNode.AnonymousClass1(this, null, (byte) 6), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4 A[LOOP:0: B:32:0x00be->B:34:0x00c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadSummaryPage(ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        Object objM1042searchSummary0E7RQCE;
        Object obj;
        SearchSummaryPage searchSummaryPage;
        Throwable thM1866exceptionOrNullimpl;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object obj2 = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.summaryPage$delegate;
        Continuation continuation = null;
        Context context = this.context;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (((SearchSummaryPage) parcelableSnapshotMutableState.getValue()) == null) {
                YouTube youTube = YouTube.INSTANCE;
                boolean z = !((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.PauseSearchHistoryKey, Boolean.FALSE)).booleanValue();
                anonymousClass1.label = 1;
                objM1042searchSummary0E7RQCE = youTube.m1042searchSummary0E7RQCE(this.query, z, anonymousClass1);
                if (objM1042searchSummary0E7RQCE != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            searchSummaryPage = anonymousClass1.L$1;
            obj = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj2);
            List list = (List) obj2;
            List<SearchSummary> list2 = searchSummaryPage.summaries;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            int i3 = 0;
            int i4 = 0;
            for (SearchSummary searchSummary : list2) {
                int size = searchSummary.items.size() + i4;
                List listSubList = list.subList(i4, size);
                String str = searchSummary.title;
                str.getClass();
                listSubList.getClass();
                arrayList.add(new SearchSummary(str, listSubList));
                i4 = size;
            }
            SearchSummaryPage searchSummaryPage2 = new SearchSummaryPage(arrayList);
            DataStore dataStore = UtilsKt.getDataStore(context);
            Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
            Boolean bool = Boolean.FALSE;
            zBooleanValue = ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue();
            zBooleanValue2 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue();
            zBooleanValue3 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool)).booleanValue();
            if (zBooleanValue) {
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                while (i3 < size2) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    SearchSummary searchSummary2 = (SearchSummary) obj3;
                    String str2 = searchSummary2.title;
                    List listFilterExplicit = HexFormatKt.filterExplicit(searchSummary2.items, true);
                    SearchSummary searchSummary3 = listFilterExplicit.isEmpty() ? null : new SearchSummary(str2, listFilterExplicit);
                    if (searchSummary3 != null) {
                        arrayList2.add(searchSummary3);
                    }
                }
                searchSummaryPage2 = new SearchSummaryPage(arrayList2);
            }
            if (zBooleanValue2) {
                ArrayList arrayList3 = new ArrayList();
                for (SearchSummary searchSummary4 : searchSummaryPage2.summaries) {
                    String str3 = searchSummary4.title;
                    List listFilterVideoSongs = HexFormatKt.filterVideoSongs(searchSummary4.items, true);
                    SearchSummary searchSummary5 = listFilterVideoSongs.isEmpty() ? null : new SearchSummary(str3, listFilterVideoSongs);
                    if (searchSummary5 != null) {
                        arrayList3.add(searchSummary5);
                    }
                }
                searchSummaryPage2 = new SearchSummaryPage(arrayList3);
            }
            if (zBooleanValue3) {
                ArrayList arrayList4 = new ArrayList();
                for (SearchSummary searchSummary6 : searchSummaryPage2.summaries) {
                    String str4 = searchSummary6.title;
                    List listFilterYoutubeShorts = HexFormatKt.filterYoutubeShorts(searchSummary6.items, true);
                    SearchSummary searchSummary7 = listFilterYoutubeShorts.isEmpty() ? null : new SearchSummary(str4, listFilterYoutubeShorts);
                    if (searchSummary7 != null) {
                        arrayList4.add(searchSummary7);
                    }
                }
                searchSummaryPage2 = new SearchSummaryPage(arrayList4);
            }
            parcelableSnapshotMutableState.setValue(searchSummaryPage2);
            objM1042searchSummary0E7RQCE = obj;
            thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM1042searchSummary0E7RQCE);
            if (thM1866exceptionOrNullimpl != null) {
                thM1866exceptionOrNullimpl.printStackTrace();
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj2);
        objM1042searchSummary0E7RQCE = ((Result) obj2).value;
        if (!(objM1042searchSummary0E7RQCE instanceof Result.Failure)) {
            SearchSummaryPage searchSummaryPage3 = (SearchSummaryPage) objM1042searchSummary0E7RQCE;
            List list3 = searchSummaryPage3.summaries;
            ArrayList arrayList5 = new ArrayList();
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(((SearchSummary) it.next()).items, arrayList5);
            }
            anonymousClass1.L$0 = objM1042searchSummary0E7RQCE;
            anonymousClass1.L$1 = searchSummaryPage3;
            anonymousClass1.label = 2;
            Object objCoroutineScope = AwaitKt.coroutineScope(new NavHostKt$NavHost$29$1(arrayList5, continuation, (byte) 14), anonymousClass1);
            if (objCoroutineScope != coroutineSingletons) {
                obj = objM1042searchSummary0E7RQCE;
                searchSummaryPage = searchSummaryPage3;
                obj2 = objCoroutineScope;
                List list4 = (List) obj2;
                List<SearchSummary> list22 = searchSummaryPage.summaries;
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list22, 10));
                int i32 = 0;
                int i42 = 0;
                while (r12.hasNext()) {
                }
                SearchSummaryPage searchSummaryPage22 = new SearchSummaryPage(arrayList6);
                DataStore dataStore2 = UtilsKt.getDataStore(context);
                Preferences$Key preferences$Key2 = PreferenceKeysKt.HideExplicitKey;
                Boolean bool2 = Boolean.FALSE;
                zBooleanValue = ((Boolean) UtilsKt.get(dataStore2, preferences$Key2, bool2)).booleanValue();
                zBooleanValue2 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideVideoSongsKey, bool2)).booleanValue();
                zBooleanValue3 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context), PreferenceKeysKt.HideYoutubeShortsKey, bool2)).booleanValue();
                if (zBooleanValue) {
                }
                if (zBooleanValue2) {
                }
                if (zBooleanValue3) {
                }
                parcelableSnapshotMutableState.setValue(searchSummaryPage22);
                objM1042searchSummary0E7RQCE = obj;
            }
            return coroutineSingletons;
        }
        thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM1042searchSummary0E7RQCE);
        if (thM1866exceptionOrNullimpl != null) {
        }
        return Unit.INSTANCE;
    }
}
