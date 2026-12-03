package com.metrolist.music.ui.screens.library;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.metrolist.innertube.YouTube;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda1;
import com.metrolist.music.viewmodels.AutoPlaylistViewModel;
import com.metrolist.music.viewmodels.AutoPlaylistViewModel$syncLikedSongs$1;
import com.metrolist.music.viewmodels.LibrarySongsViewModel;
import com.metrolist.music.viewmodels.LibrarySongsViewModel$syncLikedSongs$1;
import com.yalantis.ucrop.view.CropImageView;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ MutableState $currentFileName$delegate;
    public final /* synthetic */ ParcelableSnapshotMutableIntState $currentUploadIndex$delegate;
    public final /* synthetic */ MutableState $isUploading$delegate;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MutableState $showUploadDialog$delegate;
    public final /* synthetic */ ParcelableSnapshotMutableIntState $totalUploads$delegate;
    public final /* synthetic */ String $uploadCompleteStr;
    public final /* synthetic */ String $uploadFailedStr;
    public final /* synthetic */ String $uploadFileTooLargeStr;
    public final /* synthetic */ ParcelableSnapshotMutableFloatState $uploadProgress$delegate;
    public final /* synthetic */ String $uploadUnsupportedFormatStr;
    public final /* synthetic */ List $uris;
    public final /* synthetic */ ViewModel $viewModel;
    public int I$0;
    public int I$1;
    public Ref$IntRef L$0;
    public Uri L$11;
    public Context L$2;
    public String L$3;
    public String L$4;
    public String L$5;
    public ParcelableSnapshotMutableIntState L$6;
    public ParcelableSnapshotMutableFloatState L$7;
    public MutableState L$8;
    public Iterator L$9;
    public byte label;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ String $uploadCompleteStr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Context context, String str, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$context = context;
            this.$uploadCompleteStr = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new AnonymousClass2(this.$context, this.$uploadCompleteStr, continuation, (byte) 0);
                default:
                    return new AnonymousClass2(this.$context, this.$uploadCompleteStr, continuation, (byte) 1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case 0:
                    ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            String str = this.$uploadCompleteStr;
            Context context = this.$context;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Toast.makeText(context, str, 0).show();
                    break;
                default:
                    ResultKt.throwOnFailure(obj);
                    Toast.makeText(context, str, 0).show();
                    break;
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2(List list, String str, ViewModel viewModel, MutableState mutableState, MutableState mutableState2, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, Context context, String str2, String str3, String str4, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, MutableState mutableState3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$uris = list;
        this.$uploadCompleteStr = str;
        this.$viewModel = viewModel;
        this.$isUploading$delegate = mutableState;
        this.$showUploadDialog$delegate = mutableState2;
        this.$totalUploads$delegate = parcelableSnapshotMutableIntState;
        this.$context = context;
        this.$uploadUnsupportedFormatStr = str2;
        this.$uploadFileTooLargeStr = str3;
        this.$uploadFailedStr = str4;
        this.$currentUploadIndex$delegate = parcelableSnapshotMutableIntState2;
        this.$uploadProgress$delegate = parcelableSnapshotMutableFloatState;
        this.$currentFileName$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        ViewModel viewModel = this.$viewModel;
        switch (b) {
            case 0:
                return new LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2(this.$uris, this.$uploadCompleteStr, (LibrarySongsViewModel) viewModel, this.$isUploading$delegate, this.$showUploadDialog$delegate, this.$totalUploads$delegate, this.$context, this.$uploadUnsupportedFormatStr, this.$uploadFileTooLargeStr, this.$uploadFailedStr, this.$currentUploadIndex$delegate, this.$uploadProgress$delegate, this.$currentFileName$delegate, continuation, (byte) 0);
            default:
                return new LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2(this.$uris, this.$uploadCompleteStr, (AutoPlaylistViewModel) viewModel, this.$isUploading$delegate, this.$showUploadDialog$delegate, this.$totalUploads$delegate, this.$context, this.$uploadUnsupportedFormatStr, this.$uploadFileTooLargeStr, this.$uploadFailedStr, this.$currentUploadIndex$delegate, this.$uploadProgress$delegate, this.$currentFileName$delegate, continuation, (byte) 1);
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
        return ((LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:16|(3:280|17|18)|263|69|(1:71)|75|95|59|96|28|(2:30|(11:32|269|33|34|257|35|36|271|37|38|(1:286)(14:41|278|42|43|44|45|244|46|(2:52|(2:55|(1:57)(9:60|61|236|62|63|248|64|65|(2:67|285)(10:68|263|69|(0)|75|95|59|96|28|(2:100|(7:102|(1:287)|105|(0)|108|110|111)(3:109|110|111))(0))))(1:54))(3:48|282|49)|58|59|96|28|(0)(0)))(2:98|99))(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:32|(1:269)|33|34|257|35|36|271|37|38|(1:286)(14:41|278|42|43|44|45|244|46|(2:52|(2:55|(1:57)(9:60|61|236|62|63|248|64|65|(2:67|285)(10:68|263|69|(0)|75|95|59|96|28|(2:100|(7:102|(1:287)|105|(0)|108|110|111)(3:109|110|111))(0))))(1:54))(3:48|282|49)|58|59|96|28|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:32|269|33|34|257|35|36|271|37|38|(1:286)(14:41|278|42|43|44|45|244|46|(2:52|(2:55|(1:57)(9:60|61|236|62|63|248|64|65|(2:67|285)(10:68|263|69|(0)|75|95|59|96|28|(2:100|(7:102|(1:287)|105|(0)|108|110|111)(3:109|110|111))(0))))(1:54))(3:48|282|49)|58|59|96|28|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:152|(1:259)|153|154|155|156|238|157|(2:163|(2:166|(1:168)(9:171|172|242|173|174|253|175|176|(2:178|290)(10:179|250|180|(0)(0)|191|217|170|218|135|(2:222|(7:224|(1:292)|227|(0)|230|232|233)(3:231|232|233))(0))))(1:165))(3:159|276|160)|169|170|218|135|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:41|(1:278)|42|43|44|45|244|46|(2:52|(2:55|(1:57)(9:60|61|236|62|63|248|64|65|(2:67|285)(10:68|263|69|(0)|75|95|59|96|28|(2:100|(7:102|(1:287)|105|(0)|108|110|111)(3:109|110|111))(0))))(1:54))(3:48|282|49)|58|59|96|28|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:139|(1:240)|140|141|234|142|143|265|144|145|251|146|147|148|149|(1:291)(14:152|259|153|154|155|156|238|157|(2:163|(2:166|(1:168)(9:171|172|242|173|174|253|175|176|(2:178|290)(10:179|250|180|(0)(0)|191|217|170|218|135|(2:222|(7:224|(1:292)|227|(0)|230|232|233)(3:231|232|233))(0))))(1:165))(3:159|276|160)|169|170|218|135|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:139|240|140|141|234|142|143|265|144|145|251|146|147|148|149|(1:291)(14:152|259|153|154|155|156|238|157|(2:163|(2:166|(1:168)(9:171|172|242|173|174|253|175|176|(2:178|290)(10:179|250|180|(0)(0)|191|217|170|218|135|(2:222|(7:224|(1:292)|227|(0)|230|232|233)(3:231|232|233))(0))))(1:165))(3:159|276|160)|169|170|218|135|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:182|183|267|184) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:171|172|242|173|174|253|175|176|(2:178|290)(10:179|250|180|(0)(0)|191|217|170|218|135|(2:222|(7:224|(1:292)|227|(0)|230|232|233)(3:231|232|233))(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:60|61|236|62|63|248|64|65|(2:67|285)(10:68|263|69|(0)|75|95|59|96|28|(2:100|(7:102|(1:287)|105|(0)|108|110|111)(3:109|110|111))(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0594, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0595, code lost:
    
        r10 = r1;
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x05a2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x05a3, code lost:
    
        r1 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x05a7, code lost:
    
        r2 = r13;
        r4 = r14;
        r3 = r15;
        r5 = r17;
        r15 = r7;
        r17 = r10;
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x05b1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x05b2, code lost:
    
        r17 = r1;
        r11 = r3;
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x05b7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x05b8, code lost:
    
        r11 = r3;
        r7 = r4;
        r10 = r17;
        r17 = r1;
        r1 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x05d5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05d6, code lost:
    
        r10 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x05da, code lost:
    
        r17 = r5;
        r5 = r2;
        r2 = r17;
        r17 = r9;
        r9 = r1;
        r1 = r3;
        r3 = r15;
        r15 = r14;
        r14 = r4;
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x05e8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x05e9, code lost:
    
        r10 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x05ee, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0257, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0258, code lost:
    
        r10 = r1;
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x025f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0260, code lost:
    
        r1 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0262, code lost:
    
        r2 = r13;
        r4 = r14;
        r3 = r15;
        r5 = r17;
        r15 = r10;
        r10 = r1;
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x026b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x026c, code lost:
    
        r17 = r1;
        r8 = r3;
        r10 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0271, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0272, code lost:
    
        r8 = r3;
        r10 = r4;
        r12 = r17;
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0280, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0281, code lost:
    
        r10 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0283, code lost:
    
        r8 = r11;
        r11 = r1;
        r1 = r3;
        r3 = r15;
        r15 = r4;
        r4 = r8;
        r8 = r5;
        r5 = r2;
        r2 = r8;
        r8 = r9;
        r9 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x028f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x058b A[Catch: Exception -> 0x0599, CancellationException -> 0x05f0, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x05f0, blocks: (B:125:0x03a0, B:180:0x0580, B:182:0x058b, B:184:0x0591, B:140:0x047d, B:142:0x0483, B:144:0x048b, B:146:0x04a7, B:148:0x04ab, B:153:0x04bf, B:157:0x04de, B:160:0x04f2, B:165:0x0510, B:168:0x051f, B:171:0x0536, B:173:0x055a, B:175:0x056c, B:130:0x03f3), top: B:246:0x0362 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x024e A[Catch: Exception -> 0x0257, CancellationException -> 0x0291, TRY_LEAVE, TryCatch #15 {Exception -> 0x0257, blocks: (B:69:0x0243, B:71:0x024e), top: B:263:0x0243 }] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v21, types: [kotlin.coroutines.Continuation, kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v49, types: [kotlin.coroutines.Continuation, kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x0527 -> B:170:0x0530). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x0577 -> B:250:0x0580). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:216:0x05f6 -> B:217:0x0617). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01ed -> B:59:0x01f7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x023b -> B:263:0x0243). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0297 -> B:95:0x02ba). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Iterator it;
        String str;
        MutableState mutableState;
        Context context;
        Context context2;
        MutableState mutableState2;
        String str2;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
        String str3;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        Ref$IntRef ref$IntRef;
        int i;
        MutableState mutableState3;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2;
        MutableState mutableState4;
        String str4;
        int i2;
        String str5;
        String str6;
        Ref$IntRef ref$IntRef2;
        final Context context3;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState3;
        MutableState mutableState5;
        Iterator it2;
        CoroutineSingletons coroutineSingletons;
        Exception e;
        Context context4;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState4;
        Iterator it3;
        int i3;
        Object objWithContext;
        String str7;
        String str8;
        final Uri uri;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState3;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState4;
        String str9;
        int i4;
        String str10;
        List list;
        String lowerCase;
        Object objM1047uploadSongyxL6bBk;
        ?? r2;
        HandlerContext handlerContext;
        AnonymousClass2 anonymousClass2;
        Iterator it4;
        String str11;
        Context context5;
        Context context6;
        MutableState mutableState6;
        MutableState mutableState7;
        String str12;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState5;
        String str13;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState5;
        Ref$IntRef ref$IntRef3;
        int i5;
        MutableState mutableState8;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState6;
        MutableState mutableState9;
        String str14;
        int i6;
        String str15;
        Ref$IntRef ref$IntRef4;
        String str16;
        String str17;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState6;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState7;
        MutableState mutableState10;
        Iterator it5;
        Context context7;
        Exception e2;
        int i7;
        final Context context8;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState8;
        Iterator it6;
        Object objWithContext2;
        String str18;
        final Uri uri2;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState7;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState8;
        String str19;
        List list2;
        String lowerCase2;
        Object objM1047uploadSongyxL6bBk2;
        CoroutineSingletons coroutineSingletons2;
        ?? r22;
        String str20;
        HandlerContext handlerContext2;
        AnonymousClass2 anonymousClass22;
        byte b = this.$r8$classId;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState9 = this.$currentUploadIndex$delegate;
        String str21 = this.$uploadFailedStr;
        String str22 = this.$uploadFileTooLargeStr;
        String str23 = this.$uploadUnsupportedFormatStr;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState10 = this.$totalUploads$delegate;
        CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        MutableState mutableState11 = this.$showUploadDialog$delegate;
        MutableState mutableState12 = this.$isUploading$delegate;
        List list3 = this.$uris;
        Context context9 = this.$context;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState9 = this.$uploadProgress$delegate;
        MutableState mutableState13 = this.$currentFileName$delegate;
        String str24 = this.$uploadCompleteStr;
        switch (b) {
            case 0:
                MutableState mutableState14 = mutableState12;
                MutableState mutableState15 = mutableState13;
                String str25 = str24;
                byte b2 = this.label;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            i = this.I$1;
                            int i8 = this.I$0;
                            uri = this.L$11;
                            Iterator it7 = this.L$9;
                            MutableState mutableState16 = this.L$8;
                            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState10 = this.L$7;
                            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState11 = this.L$6;
                            String str26 = this.L$5;
                            i2 = i8;
                            String str27 = this.L$4;
                            String str28 = this.L$3;
                            Context context10 = this.L$2;
                            Ref$IntRef ref$IntRef5 = this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                it3 = it7;
                                str8 = str26;
                                mutableState = mutableState16;
                                str7 = str27;
                                mutableState2 = mutableState11;
                                context2 = context9;
                                str2 = str28;
                                mutableState3 = mutableState14;
                                parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState9;
                                mutableState4 = mutableState15;
                                context3 = context10;
                                objWithContext = obj;
                                ref$IntRef2 = ref$IntRef5;
                                str4 = str25;
                                parcelableSnapshotMutableIntState3 = parcelableSnapshotMutableIntState11;
                                i3 = i2;
                                parcelableSnapshotMutableFloatState4 = parcelableSnapshotMutableFloatState10;
                            } catch (Exception e3) {
                                e = e3;
                                context2 = context9;
                                str2 = str28;
                                it2 = it7;
                                mutableState5 = mutableState16;
                                parcelableSnapshotMutableFloatState3 = parcelableSnapshotMutableFloatState10;
                                mutableState3 = mutableState14;
                                parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState9;
                                mutableState4 = mutableState15;
                                parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState11;
                                str6 = str26;
                                str5 = str27;
                                ref$IntRef2 = ref$IntRef5;
                                mutableState2 = mutableState11;
                                context4 = context10;
                                str4 = str25;
                            }
                            Pair pair = (Pair) objWithContext;
                            String str29 = (String) pair.first;
                            long jLongValue = ((Number) pair.second).longValue();
                            mutableState.setValue(str29);
                            YouTube youTube = YouTube.INSTANCE;
                            list = YouTube.SUPPORTED_UPLOAD_TYPES;
                            CoroutineSingletons coroutineSingletons4 = coroutineSingletons3;
                            i2 = i3;
                            lowerCase = StringsKt.substringAfterLast('.', str29, "").toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (!list.contains(lowerCase)) {
                            }
                            parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
                            it = it3;
                            parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState4;
                            coroutineSingletons3 = coroutineSingletons4;
                            str = str7;
                            str3 = str8;
                            ref$IntRef = ref$IntRef2;
                            i = i2;
                            context = context3;
                            str25 = str4;
                            mutableState15 = mutableState4;
                            parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState2;
                            mutableState14 = mutableState3;
                            if (!it.hasNext()) {
                            }
                        } else {
                            if (b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 != 4) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.throwOnFailure(obj);
                                    mutableState2 = mutableState11;
                                    mutableState2.setValue(Boolean.FALSE);
                                    LibrarySongsViewModel librarySongsViewModel = (LibrarySongsViewModel) this.$viewModel;
                                    CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(librarySongsViewModel);
                                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                                    AwaitKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, null, new LibrarySongsViewModel$syncLikedSongs$1(librarySongsViewModel, null, (byte) 2), 2);
                                    return Unit.INSTANCE;
                                }
                                ResultKt.throwOnFailure(obj);
                                context2 = context9;
                                mutableState2 = mutableState11;
                                r2 = 0;
                                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                handlerContext = MainDispatcherLoader.dispatcher;
                                anonymousClass2 = new AnonymousClass2(context2, str25, r2, (byte) 0);
                                this.L$0 = r2;
                                this.label = (byte) 4;
                                if (AwaitKt.withContext(handlerContext, anonymousClass2, this) == coroutineSingletons3) {
                                    return coroutineSingletons3;
                                }
                                mutableState2.setValue(Boolean.FALSE);
                                LibrarySongsViewModel librarySongsViewModel2 = (LibrarySongsViewModel) this.$viewModel;
                                CloseableCoroutineScope viewModelScope2 = ViewModelKt.getViewModelScope(librarySongsViewModel2);
                                DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                                AwaitKt.launch$default(viewModelScope2, DefaultIoScheduler.INSTANCE, null, new LibrarySongsViewModel$syncLikedSongs$1(librarySongsViewModel2, null, (byte) 2), 2);
                                return Unit.INSTANCE;
                            }
                            int i9 = this.I$0;
                            it2 = this.L$9;
                            mutableState5 = this.L$8;
                            parcelableSnapshotMutableFloatState3 = this.L$7;
                            parcelableSnapshotMutableIntState2 = this.L$6;
                            str6 = this.L$5;
                            str5 = this.L$4;
                            i2 = i9;
                            String str30 = this.L$3;
                            Context context11 = this.L$2;
                            Ref$IntRef ref$IntRef6 = this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                objM1047uploadSongyxL6bBk = ((Result) obj).value;
                                mutableState3 = mutableState14;
                                parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState9;
                                mutableState4 = mutableState15;
                                str4 = str25;
                                context3 = context11;
                                ref$IntRef2 = ref$IntRef6;
                                coroutineSingletons = coroutineSingletons3;
                                context2 = context9;
                                str2 = str30;
                                mutableState2 = mutableState11;
                            } catch (Exception e4) {
                                e = e4;
                                mutableState3 = mutableState14;
                                parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState9;
                                mutableState4 = mutableState15;
                                str4 = str25;
                                ref$IntRef2 = ref$IntRef6;
                                context4 = context11;
                                context2 = context9;
                                str2 = str30;
                                mutableState2 = mutableState11;
                            }
                            try {
                            } catch (Exception e5) {
                                e = e5;
                                break;
                            }
                            ResultKt.throwOnFailure(objM1047uploadSongyxL6bBk);
                            if (!((Boolean) objM1047uploadSongyxL6bBk).booleanValue()) {
                                ref$IntRef2.element++;
                            }
                            coroutineSingletons3 = coroutineSingletons;
                            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState12 = parcelableSnapshotMutableIntState2;
                            it = it2;
                            parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState12;
                            parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState3;
                            str3 = str6;
                            str = str5;
                            mutableState = mutableState5;
                            ref$IntRef = ref$IntRef2;
                            i = i2;
                            context = context3;
                            str25 = str4;
                            mutableState15 = mutableState4;
                            parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState2;
                            mutableState14 = mutableState3;
                            if (!it.hasNext()) {
                                Object next = it.next();
                                mutableState4 = mutableState15;
                                int i10 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                    throw null;
                                }
                                str4 = str25;
                                Uri uri3 = (Uri) next;
                                parcelableSnapshotMutableIntState.setIntValue(i10);
                                parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState9;
                                parcelableSnapshotMutableFloatState.setFloatValue(CropImageView.DEFAULT_ASPECT_RATIO);
                                try {
                                } catch (Exception e6) {
                                    e = e6;
                                    mutableState3 = mutableState14;
                                    break;
                                }
                                DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                                mutableState3 = mutableState14;
                                CoroutineSingletons coroutineSingletons5 = coroutineSingletons3;
                                LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$1$1 librarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$1$1 = new LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$1$1(context, uri3, null, (byte) 0);
                                this.L$0 = ref$IntRef;
                                this.L$2 = context;
                                this.L$3 = str2;
                                this.L$4 = str;
                                this.L$5 = str3;
                                this.L$6 = parcelableSnapshotMutableIntState;
                                this.L$7 = parcelableSnapshotMutableFloatState;
                                this.L$8 = mutableState;
                                this.L$9 = it;
                                this.L$11 = uri3;
                                this.I$0 = i10;
                                this.I$1 = i;
                                this.label = (byte) 1;
                                objWithContext = AwaitKt.withContext(defaultIoScheduler, librarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$1$1, this);
                                coroutineSingletons3 = coroutineSingletons5;
                                if (objWithContext == coroutineSingletons3) {
                                    return coroutineSingletons3;
                                }
                                ref$IntRef2 = ref$IntRef;
                                parcelableSnapshotMutableIntState3 = parcelableSnapshotMutableIntState;
                                uri = uri3;
                                i3 = i10;
                                context3 = context;
                                str8 = str3;
                                str7 = str;
                                parcelableSnapshotMutableFloatState4 = parcelableSnapshotMutableFloatState;
                                it3 = it;
                                try {
                                } catch (Exception e7) {
                                    e = e7;
                                    parcelableSnapshotMutableIntState4 = parcelableSnapshotMutableIntState3;
                                    str9 = str7;
                                    coroutineSingletons = coroutineSingletons3;
                                    i4 = i3;
                                    str10 = str8;
                                    break;
                                }
                                Pair pair2 = (Pair) objWithContext;
                                String str292 = (String) pair2.first;
                                long jLongValue2 = ((Number) pair2.second).longValue();
                                mutableState.setValue(str292);
                                YouTube youTube2 = YouTube.INSTANCE;
                                list = YouTube.SUPPORTED_UPLOAD_TYPES;
                                CoroutineSingletons coroutineSingletons42 = coroutineSingletons3;
                                i2 = i3;
                                lowerCase = StringsKt.substringAfterLast('.', str292, "").toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (!list.contains(lowerCase)) {
                                    try {
                                    } catch (Exception e8) {
                                        e = e8;
                                        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState11 = parcelableSnapshotMutableFloatState4;
                                        str6 = str8;
                                        mutableState5 = mutableState;
                                        str5 = str7;
                                        parcelableSnapshotMutableFloatState3 = parcelableSnapshotMutableFloatState11;
                                        parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState3;
                                        context4 = context3;
                                        it2 = it3;
                                        coroutineSingletons3 = coroutineSingletons42;
                                    }
                                    Toast.makeText(context3, str2, 0).show();
                                } else if (jLongValue2 >= 314572800) {
                                    Toast.makeText(context3, str7, 0).show();
                                } else if (jLongValue2 <= 0) {
                                    Toast.makeText(context3, str8, 0).show();
                                } else {
                                    final byte b3 = 0;
                                    Function0 function0 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() throws FileNotFoundException {
                                            byte b4 = b3;
                                            Uri uri4 = uri;
                                            Context context12 = context3;
                                            switch (b4) {
                                                case 0:
                                                    InputStream inputStreamOpenInputStream = context12.getContentResolver().openInputStream(uri4);
                                                    if (inputStreamOpenInputStream == null) {
                                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Required value was null.");
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                default:
                                                    InputStream inputStreamOpenInputStream2 = context12.getContentResolver().openInputStream(uri4);
                                                    if (inputStreamOpenInputStream2 == null) {
                                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Required value was null.");
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                            }
                                            return null;
                                        }
                                    };
                                    PlayerKt$$ExternalSyntheticLambda1 playerKt$$ExternalSyntheticLambda1 = new PlayerKt$$ExternalSyntheticLambda1(parcelableSnapshotMutableFloatState4, (byte) 6);
                                    this.L$0 = ref$IntRef2;
                                    this.L$2 = context3;
                                    this.L$3 = str2;
                                    this.L$4 = str7;
                                    this.L$5 = str8;
                                    this.L$6 = parcelableSnapshotMutableIntState3;
                                    this.L$7 = parcelableSnapshotMutableFloatState4;
                                    this.L$8 = mutableState;
                                    this.L$9 = it3;
                                    this.L$11 = null;
                                    i4 = i2;
                                    this.I$0 = i4;
                                    this.I$1 = i;
                                    this.label = (byte) 2;
                                    str9 = str7;
                                    parcelableSnapshotMutableIntState4 = parcelableSnapshotMutableIntState3;
                                    str10 = str8;
                                    objM1047uploadSongyxL6bBk = youTube2.m1047uploadSongyxL6bBk(str292, jLongValue2, function0, playerKt$$ExternalSyntheticLambda1, this);
                                    coroutineSingletons = coroutineSingletons42;
                                    if (objM1047uploadSongyxL6bBk == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    it2 = it3;
                                    parcelableSnapshotMutableFloatState3 = parcelableSnapshotMutableFloatState4;
                                    mutableState5 = mutableState;
                                    parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState4;
                                    str5 = str9;
                                    i2 = i4;
                                    str6 = str10;
                                    ResultKt.throwOnFailure(objM1047uploadSongyxL6bBk);
                                    if (!((Boolean) objM1047uploadSongyxL6bBk).booleanValue()) {
                                    }
                                    coroutineSingletons3 = coroutineSingletons;
                                    ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState122 = parcelableSnapshotMutableIntState2;
                                    it = it2;
                                    parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState122;
                                    parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState3;
                                    str3 = str6;
                                    str = str5;
                                    mutableState = mutableState5;
                                    ref$IntRef = ref$IntRef2;
                                    i = i2;
                                    context = context3;
                                    str25 = str4;
                                    mutableState15 = mutableState4;
                                    parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState2;
                                    mutableState14 = mutableState3;
                                    if (!it.hasNext()) {
                                        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState12 = parcelableSnapshotMutableFloatState9;
                                        MutableState mutableState17 = mutableState15;
                                        String str31 = str25;
                                        r2 = 0;
                                        Boolean bool = Boolean.FALSE;
                                        mutableState14.setValue(bool);
                                        if (ref$IntRef.element <= 0) {
                                            mutableState2.setValue(bool);
                                            return Unit.INSTANCE;
                                        }
                                        parcelableSnapshotMutableFloatState12.setFloatValue(1.0f);
                                        str25 = str31;
                                        mutableState17.setValue(str25);
                                        this.L$0 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$11 = null;
                                        this.label = (byte) 3;
                                        if (AwaitKt.delay(1000L, this) == coroutineSingletons3) {
                                            return coroutineSingletons3;
                                        }
                                        DefaultScheduler defaultScheduler22 = Dispatchers.Default;
                                        handlerContext = MainDispatcherLoader.dispatcher;
                                        anonymousClass2 = new AnonymousClass2(context2, str25, r2, (byte) 0);
                                        this.L$0 = r2;
                                        this.label = (byte) 4;
                                        if (AwaitKt.withContext(handlerContext, anonymousClass2, this) == coroutineSingletons3) {
                                        }
                                        mutableState2.setValue(Boolean.FALSE);
                                        LibrarySongsViewModel librarySongsViewModel22 = (LibrarySongsViewModel) this.$viewModel;
                                        CloseableCoroutineScope viewModelScope22 = ViewModelKt.getViewModelScope(librarySongsViewModel22);
                                        DefaultScheduler defaultScheduler32 = Dispatchers.Default;
                                        AwaitKt.launch$default(viewModelScope22, DefaultIoScheduler.INSTANCE, null, new LibrarySongsViewModel$syncLikedSongs$1(librarySongsViewModel22, null, (byte) 2), 2);
                                        return Unit.INSTANCE;
                                    }
                                }
                                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
                                it = it3;
                                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState4;
                                coroutineSingletons3 = coroutineSingletons42;
                                str = str7;
                                str3 = str8;
                                ref$IntRef = ref$IntRef2;
                                i = i2;
                                context = context3;
                                str25 = str4;
                                mutableState15 = mutableState4;
                                parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState2;
                                mutableState14 = mutableState3;
                                if (!it.hasNext()) {
                                }
                            }
                        }
                        Toast.makeText(context4, str6 + ": " + e.getMessage(), 0).show();
                        context3 = context4;
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState1222 = parcelableSnapshotMutableIntState2;
                        it = it2;
                        parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState1222;
                        parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState3;
                        str3 = str6;
                        str = str5;
                        mutableState = mutableState5;
                        ref$IntRef = ref$IntRef2;
                        i = i2;
                        context = context3;
                        str25 = str4;
                        mutableState15 = mutableState4;
                        parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState2;
                        mutableState14 = mutableState3;
                        if (!it.hasNext()) {
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        Boolean bool2 = Boolean.TRUE;
                        mutableState14.setValue(bool2);
                        mutableState11.setValue(bool2);
                        parcelableSnapshotMutableIntState10.setIntValue(list3.size());
                        Ref$IntRef ref$IntRef7 = new Ref$IntRef();
                        it = list3.iterator();
                        str = str22;
                        mutableState = mutableState15;
                        context = context9;
                        context2 = context;
                        mutableState2 = mutableState11;
                        str2 = str23;
                        parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState9;
                        str3 = str21;
                        parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState9;
                        ref$IntRef = ref$IntRef7;
                        i = 0;
                        if (!it.hasNext()) {
                        }
                    }
                } catch (CancellationException e9) {
                    throw e9;
                }
            default:
                byte b4 = this.label;
                try {
                    if (b4 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Boolean bool3 = Boolean.TRUE;
                        mutableState12.setValue(bool3);
                        mutableState11.setValue(bool3);
                        parcelableSnapshotMutableIntState10.setIntValue(list3.size());
                        Ref$IntRef ref$IntRef8 = new Ref$IntRef();
                        it4 = list3.iterator();
                        str11 = str22;
                        context5 = context9;
                        context6 = context5;
                        mutableState6 = mutableState11;
                        mutableState7 = mutableState13;
                        str12 = str23;
                        parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState9;
                        str13 = str21;
                        parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState9;
                        ref$IntRef3 = ref$IntRef8;
                        i5 = 0;
                        if (it4.hasNext()) {
                        }
                    } else if (b4 == 1) {
                        i5 = this.I$1;
                        int i11 = this.I$0;
                        uri2 = this.L$11;
                        Iterator it8 = this.L$9;
                        MutableState mutableState18 = this.L$8;
                        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState13 = this.L$7;
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState13 = this.L$6;
                        str15 = this.L$5;
                        i6 = i11;
                        String str32 = this.L$4;
                        String str33 = this.L$3;
                        Context context12 = this.L$2;
                        Ref$IntRef ref$IntRef9 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            mutableState7 = mutableState18;
                            str13 = str15;
                            parcelableSnapshotMutableFloatState6 = parcelableSnapshotMutableFloatState9;
                            mutableState9 = mutableState13;
                            mutableState8 = mutableState12;
                            objWithContext2 = obj;
                            it6 = it8;
                            parcelableSnapshotMutableFloatState8 = parcelableSnapshotMutableFloatState13;
                            str18 = str32;
                            mutableState6 = mutableState11;
                            ref$IntRef4 = ref$IntRef9;
                            parcelableSnapshotMutableIntState7 = parcelableSnapshotMutableIntState13;
                            str16 = str33;
                            context6 = context9;
                            context8 = context12;
                            str14 = str24;
                            i7 = i6;
                        } catch (Exception e10) {
                            e2 = e10;
                            it5 = it8;
                            mutableState10 = mutableState18;
                            parcelableSnapshotMutableFloatState7 = parcelableSnapshotMutableFloatState13;
                            parcelableSnapshotMutableFloatState6 = parcelableSnapshotMutableFloatState9;
                            parcelableSnapshotMutableIntState6 = parcelableSnapshotMutableIntState13;
                            mutableState9 = mutableState13;
                            mutableState8 = mutableState12;
                            str17 = str32;
                            str16 = str33;
                            context6 = context9;
                            mutableState6 = mutableState11;
                            ref$IntRef4 = ref$IntRef9;
                            context7 = context12;
                            str14 = str24;
                            i7 = i6;
                            Toast.makeText(context7, str15 + ": " + e2.getMessage(), 0).show();
                            context8 = context7;
                            i6 = i7;
                            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState14 = parcelableSnapshotMutableIntState6;
                            it4 = it5;
                            parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState14;
                            ref$IntRef3 = ref$IntRef4;
                            parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState7;
                            str13 = str15;
                            mutableState7 = mutableState10;
                            context5 = context8;
                            str12 = str16;
                            str11 = str17;
                            i5 = i6;
                            str24 = str14;
                            mutableState13 = mutableState9;
                            parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState6;
                            mutableState12 = mutableState8;
                            if (it4.hasNext()) {
                            }
                        }
                        Pair pair3 = (Pair) objWithContext2;
                        String str34 = (String) pair3.first;
                        long jLongValue3 = ((Number) pair3.second).longValue();
                        mutableState7.setValue(str34);
                        YouTube youTube3 = YouTube.INSTANCE;
                        list2 = YouTube.SUPPORTED_UPLOAD_TYPES;
                        CoroutineSingletons coroutineSingletons6 = coroutineSingletons3;
                        i6 = i7;
                        lowerCase2 = StringsKt.substringAfterLast('.', str34, "").toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (!list2.contains(lowerCase2)) {
                        }
                        String str35 = str16;
                        str11 = str18;
                        context5 = context8;
                        str12 = str35;
                        parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState7;
                        ref$IntRef3 = ref$IntRef4;
                        it4 = it6;
                        parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState8;
                        coroutineSingletons3 = coroutineSingletons6;
                        i5 = i6;
                        str24 = str14;
                        mutableState13 = mutableState9;
                        parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState6;
                        mutableState12 = mutableState8;
                        if (it4.hasNext()) {
                        }
                    } else {
                        if (b4 != 2) {
                            if (b4 != 3) {
                                if (b4 != 4) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.throwOnFailure(obj);
                                mutableState6 = mutableState11;
                                mutableState6.setValue(Boolean.FALSE);
                                AutoPlaylistViewModel autoPlaylistViewModel = (AutoPlaylistViewModel) this.$viewModel;
                                CloseableCoroutineScope viewModelScope3 = ViewModelKt.getViewModelScope(autoPlaylistViewModel);
                                DefaultScheduler defaultScheduler5 = Dispatchers.Default;
                                AwaitKt.launch$default(viewModelScope3, DefaultIoScheduler.INSTANCE, null, new AutoPlaylistViewModel$syncLikedSongs$1(autoPlaylistViewModel, null, (byte) 1), 2);
                                return Unit.INSTANCE;
                            }
                            ResultKt.throwOnFailure(obj);
                            context6 = context9;
                            mutableState6 = mutableState11;
                            str20 = str24;
                            r22 = 0;
                            DefaultScheduler defaultScheduler6 = Dispatchers.Default;
                            handlerContext2 = MainDispatcherLoader.dispatcher;
                            anonymousClass22 = new AnonymousClass2(context6, str20, r22, (byte) 1);
                            this.L$0 = r22;
                            this.label = (byte) 4;
                            if (AwaitKt.withContext(handlerContext2, anonymousClass22, this) == coroutineSingletons3) {
                                return coroutineSingletons3;
                            }
                            mutableState6.setValue(Boolean.FALSE);
                            AutoPlaylistViewModel autoPlaylistViewModel2 = (AutoPlaylistViewModel) this.$viewModel;
                            CloseableCoroutineScope viewModelScope32 = ViewModelKt.getViewModelScope(autoPlaylistViewModel2);
                            DefaultScheduler defaultScheduler52 = Dispatchers.Default;
                            AwaitKt.launch$default(viewModelScope32, DefaultIoScheduler.INSTANCE, null, new AutoPlaylistViewModel$syncLikedSongs$1(autoPlaylistViewModel2, null, (byte) 1), 2);
                            return Unit.INSTANCE;
                        }
                        int i12 = this.I$0;
                        it5 = this.L$9;
                        mutableState10 = this.L$8;
                        parcelableSnapshotMutableFloatState7 = this.L$7;
                        parcelableSnapshotMutableIntState6 = this.L$6;
                        str15 = this.L$5;
                        String str36 = this.L$4;
                        i6 = i12;
                        String str37 = this.L$3;
                        Context context13 = this.L$2;
                        Ref$IntRef ref$IntRef10 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objM1047uploadSongyxL6bBk2 = ((Result) obj).value;
                            context6 = context9;
                            context8 = context13;
                            parcelableSnapshotMutableFloatState6 = parcelableSnapshotMutableFloatState9;
                            str17 = str36;
                            str14 = str24;
                            mutableState9 = mutableState13;
                            mutableState8 = mutableState12;
                            str16 = str37;
                            mutableState6 = mutableState11;
                            ref$IntRef4 = ref$IntRef10;
                            coroutineSingletons2 = coroutineSingletons3;
                        } catch (Exception e11) {
                            e2 = e11;
                            parcelableSnapshotMutableFloatState6 = parcelableSnapshotMutableFloatState9;
                            str17 = str36;
                            str14 = str24;
                            mutableState9 = mutableState13;
                            mutableState8 = mutableState12;
                            i7 = i6;
                            str16 = str37;
                            mutableState6 = mutableState11;
                            ref$IntRef4 = ref$IntRef10;
                            context7 = context13;
                            context6 = context9;
                            Toast.makeText(context7, str15 + ": " + e2.getMessage(), 0).show();
                            context8 = context7;
                            i6 = i7;
                            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState142 = parcelableSnapshotMutableIntState6;
                            it4 = it5;
                            parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState142;
                            ref$IntRef3 = ref$IntRef4;
                            parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState7;
                            str13 = str15;
                            mutableState7 = mutableState10;
                            context5 = context8;
                            str12 = str16;
                            str11 = str17;
                            i5 = i6;
                            str24 = str14;
                            mutableState13 = mutableState9;
                            parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState6;
                            mutableState12 = mutableState8;
                            if (it4.hasNext()) {
                            }
                        }
                        ResultKt.throwOnFailure(objM1047uploadSongyxL6bBk2);
                        if (((Boolean) objM1047uploadSongyxL6bBk2).booleanValue()) {
                            ref$IntRef4.element++;
                        }
                        coroutineSingletons3 = coroutineSingletons2;
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState1422 = parcelableSnapshotMutableIntState6;
                        it4 = it5;
                        parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState1422;
                        ref$IntRef3 = ref$IntRef4;
                        parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState7;
                        str13 = str15;
                        mutableState7 = mutableState10;
                        context5 = context8;
                        str12 = str16;
                        str11 = str17;
                        i5 = i6;
                        str24 = str14;
                        mutableState13 = mutableState9;
                        parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState6;
                        mutableState12 = mutableState8;
                        if (it4.hasNext()) {
                            Object next2 = it4.next();
                            str14 = str24;
                            i7 = i5 + 1;
                            if (i5 < 0) {
                                CollectionsKt__IterablesKt.throwIndexOverflow();
                                throw null;
                            }
                            mutableState9 = mutableState13;
                            Uri uri4 = (Uri) next2;
                            parcelableSnapshotMutableIntState5.setIntValue(i7);
                            parcelableSnapshotMutableFloatState6 = parcelableSnapshotMutableFloatState9;
                            parcelableSnapshotMutableFloatState5.setFloatValue(CropImageView.DEFAULT_ASPECT_RATIO);
                            try {
                            } catch (Exception e12) {
                                e2 = e12;
                                mutableState8 = mutableState12;
                                break;
                            }
                            DefaultScheduler defaultScheduler7 = Dispatchers.Default;
                            DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
                            mutableState8 = mutableState12;
                            CoroutineSingletons coroutineSingletons7 = coroutineSingletons3;
                            LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$1$1 librarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$1$12 = new LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$1$1(context5, uri4, null, (byte) 1);
                            this.L$0 = ref$IntRef3;
                            this.L$2 = context5;
                            this.L$3 = str12;
                            this.L$4 = str11;
                            this.L$5 = str13;
                            this.L$6 = parcelableSnapshotMutableIntState5;
                            this.L$7 = parcelableSnapshotMutableFloatState5;
                            this.L$8 = mutableState7;
                            this.L$9 = it4;
                            this.L$11 = uri4;
                            this.I$0 = i7;
                            this.I$1 = i5;
                            this.label = (byte) 1;
                            objWithContext2 = AwaitKt.withContext(defaultIoScheduler2, librarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$1$12, this);
                            coroutineSingletons3 = coroutineSingletons7;
                            if (objWithContext2 == coroutineSingletons3) {
                                return coroutineSingletons3;
                            }
                            String str38 = str12;
                            context8 = context5;
                            str18 = str11;
                            str16 = str38;
                            parcelableSnapshotMutableFloatState8 = parcelableSnapshotMutableFloatState5;
                            ref$IntRef4 = ref$IntRef3;
                            parcelableSnapshotMutableIntState7 = parcelableSnapshotMutableIntState5;
                            uri2 = uri4;
                            it6 = it4;
                            try {
                            } catch (Exception e13) {
                                e2 = e13;
                                parcelableSnapshotMutableIntState8 = parcelableSnapshotMutableIntState7;
                                str17 = str18;
                                CoroutineSingletons coroutineSingletons8 = coroutineSingletons3;
                                str19 = str13;
                                break;
                            }
                            Pair pair32 = (Pair) objWithContext2;
                            String str342 = (String) pair32.first;
                            long jLongValue32 = ((Number) pair32.second).longValue();
                            mutableState7.setValue(str342);
                            YouTube youTube32 = YouTube.INSTANCE;
                            list2 = YouTube.SUPPORTED_UPLOAD_TYPES;
                            CoroutineSingletons coroutineSingletons62 = coroutineSingletons3;
                            i6 = i7;
                            lowerCase2 = StringsKt.substringAfterLast('.', str342, "").toLowerCase(Locale.ROOT);
                            lowerCase2.getClass();
                            if (!list2.contains(lowerCase2)) {
                                try {
                                } catch (Exception e14) {
                                    e2 = e14;
                                    parcelableSnapshotMutableIntState6 = parcelableSnapshotMutableIntState7;
                                    str17 = str18;
                                    context7 = context8;
                                    it5 = it6;
                                    mutableState10 = mutableState7;
                                    i7 = i6;
                                    coroutineSingletons3 = coroutineSingletons62;
                                    str15 = str13;
                                    parcelableSnapshotMutableFloatState7 = parcelableSnapshotMutableFloatState8;
                                    Toast.makeText(context7, str15 + ": " + e2.getMessage(), 0).show();
                                    context8 = context7;
                                    i6 = i7;
                                    ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState14222 = parcelableSnapshotMutableIntState6;
                                    it4 = it5;
                                    parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState14222;
                                    ref$IntRef3 = ref$IntRef4;
                                    parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState7;
                                    str13 = str15;
                                    mutableState7 = mutableState10;
                                    context5 = context8;
                                    str12 = str16;
                                    str11 = str17;
                                    i5 = i6;
                                    str24 = str14;
                                    mutableState13 = mutableState9;
                                    parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState6;
                                    mutableState12 = mutableState8;
                                    if (it4.hasNext()) {
                                    }
                                }
                                Toast.makeText(context8, str16, 0).show();
                            } else if (jLongValue32 >= 314572800) {
                                Toast.makeText(context8, str18, 0).show();
                            } else if (jLongValue32 <= 0) {
                                Toast.makeText(context8, str13, 0).show();
                            } else {
                                final byte b5 = 1;
                                Function0 function02 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$LibrarySongsScreen$filePickerLauncher$1$1$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() throws FileNotFoundException {
                                        byte b42 = b5;
                                        Uri uri42 = uri2;
                                        Context context122 = context8;
                                        switch (b42) {
                                            case 0:
                                                InputStream inputStreamOpenInputStream = context122.getContentResolver().openInputStream(uri42);
                                                if (inputStreamOpenInputStream == null) {
                                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Required value was null.");
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            default:
                                                InputStream inputStreamOpenInputStream2 = context122.getContentResolver().openInputStream(uri42);
                                                if (inputStreamOpenInputStream2 == null) {
                                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Required value was null.");
                                                    break;
                                                } else {
                                                    break;
                                                }
                                        }
                                        return null;
                                    }
                                };
                                PlayerKt$$ExternalSyntheticLambda1 playerKt$$ExternalSyntheticLambda12 = new PlayerKt$$ExternalSyntheticLambda1(parcelableSnapshotMutableFloatState8, (byte) 7);
                                this.L$0 = ref$IntRef4;
                                this.L$2 = context8;
                                this.L$3 = str16;
                                this.L$4 = str18;
                                this.L$5 = str13;
                                this.L$6 = parcelableSnapshotMutableIntState7;
                                this.L$7 = parcelableSnapshotMutableFloatState8;
                                this.L$8 = mutableState7;
                                this.L$9 = it6;
                                this.L$11 = null;
                                i7 = i6;
                                this.I$0 = i7;
                                this.I$1 = i5;
                                this.label = (byte) 2;
                                parcelableSnapshotMutableIntState8 = parcelableSnapshotMutableIntState7;
                                str19 = str13;
                                str17 = str18;
                                objM1047uploadSongyxL6bBk2 = youTube32.m1047uploadSongyxL6bBk(str342, jLongValue32, function02, playerKt$$ExternalSyntheticLambda12, this);
                                coroutineSingletons2 = coroutineSingletons62;
                                if (objM1047uploadSongyxL6bBk2 == coroutineSingletons2) {
                                    return coroutineSingletons2;
                                }
                                it5 = it6;
                                parcelableSnapshotMutableFloatState7 = parcelableSnapshotMutableFloatState8;
                                mutableState10 = mutableState7;
                                parcelableSnapshotMutableIntState6 = parcelableSnapshotMutableIntState8;
                                str15 = str19;
                                i6 = i7;
                                ResultKt.throwOnFailure(objM1047uploadSongyxL6bBk2);
                                if (((Boolean) objM1047uploadSongyxL6bBk2).booleanValue()) {
                                }
                                coroutineSingletons3 = coroutineSingletons2;
                                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState142222 = parcelableSnapshotMutableIntState6;
                                it4 = it5;
                                parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState142222;
                                ref$IntRef3 = ref$IntRef4;
                                parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState7;
                                str13 = str15;
                                mutableState7 = mutableState10;
                                context5 = context8;
                                str12 = str16;
                                str11 = str17;
                                i5 = i6;
                                str24 = str14;
                                mutableState13 = mutableState9;
                                parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState6;
                                mutableState12 = mutableState8;
                                if (it4.hasNext()) {
                                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState14 = parcelableSnapshotMutableFloatState9;
                                    String str39 = str24;
                                    MutableState mutableState19 = mutableState13;
                                    r22 = 0;
                                    Boolean bool4 = Boolean.FALSE;
                                    mutableState12.setValue(bool4);
                                    if (ref$IntRef3.element <= 0) {
                                        mutableState6.setValue(bool4);
                                        return Unit.INSTANCE;
                                    }
                                    parcelableSnapshotMutableFloatState14.setFloatValue(1.0f);
                                    str20 = str39;
                                    mutableState19.setValue(str20);
                                    this.L$0 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$11 = null;
                                    this.label = (byte) 3;
                                    if (AwaitKt.delay(1000L, this) == coroutineSingletons3) {
                                        return coroutineSingletons3;
                                    }
                                    DefaultScheduler defaultScheduler62 = Dispatchers.Default;
                                    handlerContext2 = MainDispatcherLoader.dispatcher;
                                    anonymousClass22 = new AnonymousClass2(context6, str20, r22, (byte) 1);
                                    this.L$0 = r22;
                                    this.label = (byte) 4;
                                    if (AwaitKt.withContext(handlerContext2, anonymousClass22, this) == coroutineSingletons3) {
                                    }
                                    mutableState6.setValue(Boolean.FALSE);
                                    AutoPlaylistViewModel autoPlaylistViewModel22 = (AutoPlaylistViewModel) this.$viewModel;
                                    CloseableCoroutineScope viewModelScope322 = ViewModelKt.getViewModelScope(autoPlaylistViewModel22);
                                    DefaultScheduler defaultScheduler522 = Dispatchers.Default;
                                    AwaitKt.launch$default(viewModelScope322, DefaultIoScheduler.INSTANCE, null, new AutoPlaylistViewModel$syncLikedSongs$1(autoPlaylistViewModel22, null, (byte) 1), 2);
                                    return Unit.INSTANCE;
                                }
                            }
                            String str352 = str16;
                            str11 = str18;
                            context5 = context8;
                            str12 = str352;
                            parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState7;
                            ref$IntRef3 = ref$IntRef4;
                            it4 = it6;
                            parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState8;
                            coroutineSingletons3 = coroutineSingletons62;
                            i5 = i6;
                            str24 = str14;
                            mutableState13 = mutableState9;
                            parcelableSnapshotMutableFloatState9 = parcelableSnapshotMutableFloatState6;
                            mutableState12 = mutableState8;
                            if (it4.hasNext()) {
                            }
                        }
                    }
                } catch (CancellationException e15) {
                    throw e15;
                }
        }
    }
}
