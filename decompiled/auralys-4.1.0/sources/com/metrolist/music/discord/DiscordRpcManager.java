package com.metrolist.music.discord;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.animation.core.SeekableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.runtime.MutableState;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.pages.ArtistPage;
import com.metrolist.innertube.pages.ArtistSection;
import com.metrolist.innertubex.cipher.EjsChallengeSolver;
import com.metrolist.innertubex.extraction.InnerTubeExtractor;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.discord.GatewayEvent;
import com.metrolist.music.eq.data.EQProfileRepository;
import com.metrolist.music.eq.data.Entry;
import com.metrolist.music.eq.data.ParametricEQ;
import com.metrolist.music.eq.data.SavedEQProfile;
import com.metrolist.music.lyrics.LyricsEntry;
import com.metrolist.music.lyrics.LyricsUtils;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.component.OriginalLyricsKt;
import com.metrolist.music.ui.screens.equalizer.wizard.DeviceModel;
import com.metrolist.music.ui.screens.equalizer.wizard.EQProfileVariant;
import com.metrolist.music.ui.screens.equalizer.wizard.WizardState;
import com.metrolist.music.ui.screens.equalizer.wizard.WizardViewModel;
import com.metrolist.music.utils.InnerTubeXPlayer;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.viewmodels.ArtistItemsViewModel;
import io.ktor.client.utils.CIOKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.ParametersKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.HexFormatKt;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__IndentKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001^B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010.\u001a\u00020/J\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0006\u00101\u001a\u00020\u0007J\u0006\u00102\u001a\u00020\u0007J\u0006\u00103\u001a\u00020\u0007J\u0016\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0007J\u0006\u00107\u001a\u00020/J\u0010\u0010?\u001a\u00020>2\u0006\u00108\u001a\u000209H\u0002J\b\u0010@\u001a\u00020/H\u0002J\u000e\u0010A\u001a\u00020/2\u0006\u0010B\u001a\u00020CJ\"\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020F2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020/0HJ\u0006\u0010I\u001a\u00020/J\u0010\u0010J\u001a\u0004\u0018\u00010'2\u0006\u0010K\u001a\u00020\u0005J.\u0010L\u001a\u00020/2\u0006\u0010E\u001a\u00020M2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u00106\u001a\u00020\u00072\b\b\u0002\u0010N\u001a\u00020OJ\u0006\u0010P\u001a\u00020/J\u000e\u0010Q\u001a\u00020/2\u0006\u0010K\u001a\u00020\u0005J\u000e\u0010R\u001a\u00020/H\u0082@¢\u0006\u0002\u0010SJ\u0006\u0010T\u001a\u00020/J\u0006\u0010U\u001a\u00020/J\u0006\u0010V\u001a\u00020/J\u0016\u0010W\u001a\u00020/2\u0006\u0010X\u001a\u00020YH\u0082@¢\u0006\u0002\u0010ZJ\u0010\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020+H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0016\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001c¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0016\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u001c¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u001c¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b`\u0012\b\ba\u0012\u0004\b\u0003\u0010\u0002¨\u0006_"}, d2 = {"Lcom/metrolist/music/discord/DiscordRpcManager;", "", "<init>", "()V", "TAG", "", "initialized", "", "_ready", "_authorized", "accessToken", "authorizeInProgress", "lastActivitySentAtMs", "", "lastActivity", "Lcom/metrolist/music/discord/ActivityPayload;", "currentSongId", "currentIsPlaying", "currentActivityId", "Ljava/util/concurrent/atomic/AtomicLong;", "imageResolutionJob", "Lkotlinx/coroutines/Job;", "currentActivityHadImages", "reconnectMutex", "Lkotlinx/coroutines/sync/Mutex;", "_accessTokenFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "accessTokenFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getAccessTokenFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_connectionStatus", "Lcom/metrolist/music/discord/DiscordRpcManager$Status;", "connectionStatus", "getConnectionStatus", "_lastError", "lastError", "getLastError", "_currentUser", "Lcom/metrolist/music/discord/DiscordUser;", "currentUser", "getCurrentUser", "_settingsChanged", "", "settingsChanged", "getSettingsChanged", "notifySettingsChanged", "", "getAccessToken", "isInitialized", "isAuthorized", "isReady", "isShowingSong", "songId", "isPlaying", "clearLastError", "scope", "Lkotlinx/coroutines/CoroutineScope;", "appId", "auth", "Lcom/metrolist/music/discord/DiscordAuth;", "gateway", "Lcom/metrolist/music/discord/DiscordGateway;", "createGateway", "startEventCollection", "init", "context", "Landroid/content/Context;", "authorize", "activity", "Landroid/app/Activity;", "onComplete", "Lkotlin/Function1;", "cancelAuthorize", "fetchCurrentUser", "token", "setActivity", "Lcom/metrolist/music/discord/DiscordActivity;", "status", "Lcom/metrolist/music/discord/PresenceStatus;", "clear", "reconnectWithToken", "refreshAndReconnect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnect", "destroy", "logout", "handleGatewayEvent", "event", "Lcom/metrolist/music/discord/GatewayEvent;", "(Lcom/metrolist/music/discord/GatewayEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activityTypeToEnum", "Lcom/metrolist/music/discord/ActivityType;", "code", "Status", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DiscordRpcManager {
    public static final int $stable = 0;
    public static final DiscordRpcManager INSTANCE;
    private static final String TAG = "DiscordSvc";
    private static final MutableStateFlow _accessTokenFlow;
    private static volatile boolean _authorized;
    private static final MutableStateFlow _connectionStatus;
    private static final MutableStateFlow _currentUser;
    private static final MutableStateFlow _lastError;
    private static volatile boolean _ready;
    private static final MutableStateFlow _settingsChanged;
    private static volatile String accessToken;
    private static final StateFlow accessTokenFlow;
    private static final String appId;
    private static final DiscordAuth auth;
    private static volatile boolean authorizeInProgress;
    private static final StateFlow connectionStatus;
    private static volatile boolean currentActivityHadImages;
    private static final AtomicLong currentActivityId;
    private static volatile boolean currentIsPlaying;
    private static volatile String currentSongId;
    private static final StateFlow currentUser;
    private static DiscordGateway gateway;
    private static volatile Job imageResolutionJob;
    private static volatile boolean initialized;
    private static volatile ActivityPayload lastActivity;
    private static volatile long lastActivitySentAtMs;
    private static final StateFlow lastError;
    private static final Mutex reconnectMutex;
    private static CoroutineScope scope;
    private static final StateFlow settingsChanged;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Status {
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status Authorizing;
        public static final Status Connected;
        public static final Status Disconnected;

        static {
            Status status = new Status("Disconnected", 0);
            Disconnected = status;
            Status status2 = new Status("Authorizing", 1);
            Authorizing = status2;
            Status status3 = new Status("Connected", 2);
            Connected = status3;
            $VALUES = new Status[]{status, status2, status3};
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.discord.DiscordRpcManager$authorize$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Function1 $onComplete;
        public final /* synthetic */ byte $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(byte b, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$onComplete = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Function1 function1 = this.$onComplete;
            switch (b) {
                case 0:
                    return new AnonymousClass1((byte) 0, continuation, function1);
                case 1:
                    return new AnonymousClass1((byte) 1, continuation, function1);
                case 2:
                    return new AnonymousClass1((byte) 2, continuation, function1);
                case 3:
                    return new AnonymousClass1((byte) 3, continuation, function1);
                default:
                    return new AnonymousClass1((byte) 4, continuation, function1);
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
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 1:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 2:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 3:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Function1 function1 = this.$onComplete;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    function1.invoke(Boolean.FALSE);
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    function1.invoke(Boolean.TRUE);
                    break;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    function1.invoke(Boolean.TRUE);
                    break;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    function1.invoke(Boolean.FALSE);
                    break;
                default:
                    ResultKt.throwOnFailure(obj);
                    function1.invoke(Boolean.FALSE);
                    break;
            }
            return unit;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.discord.DiscordRpcManager$reconnectWithToken$1, reason: invalid class name and case insensitive filesystem */
    public final class C01451 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $token;
        public int I$0;
        public long J$0;
        public long J$1;
        public /* synthetic */ Object L$0;
        public Mutex L$1;
        public String L$2;
        public byte label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01451(String str, Continuation continuation) {
            super(2, continuation);
            this.$token = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C01451 c01451 = new C01451(this.$token, continuation);
            c01451.L$0 = obj;
            return c01451;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C01451) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:(1:(1:(6:(1:(7:8|122|9|10|81|102|103)(2:13|14))(8:15|120|16|17|88|(1:90)(1:91)|92|93)|12|131|101|102|103)(13:19|141|20|21|143|67|(2:124|74)|77|126|84|85|(1:87)(4:88|(0)(0)|92|93)|95))(1:26))(3:27|(0)|95)|133|30|118|31|(1:33)(1:34)|35|(5:139|37|(1:44)(1:46)|47|(11:49|(1:53)(1:52)|54|55|56|116|57|58|137|59|(6:61|62|145|63|(9:66|143|67|(0)|77|126|84|85|(0)(0))|95)(6:83|126|84|85|(0)(0)|95))(0))(0)|102|103) */
        /* JADX WARN: Can't wrap try/catch for region: R(10:19|(3:141|20|21)|(2:143|67)|(2:124|74)|77|126|84|85|(1:87)(4:88|(0)(0)|92|93)|95) */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x0264, code lost:
        
            r0 = r1;
            r1 = com.metrolist.music.discord.DiscordRpcManager.TAG;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x0259, code lost:
        
            if (r0 != r4) goto L81;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:124:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0229  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x022a A[Catch: all -> 0x01ce, PHI: r1 r3 r5 r7 r13 r15 r17 r18
          0x022a: PHI (r1v24 ??) = (r1v32 ??), (r1v29 ??) binds: [B:86:0x0227, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x022a: PHI (r3v14 int) = (r3v11 int), (r3v17 int) binds: [B:86:0x0227, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x022a: PHI (r5v15 java.lang.String) = (r5v12 java.lang.String), (r5v22 java.lang.String) binds: [B:86:0x0227, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x022a: PHI (r7v7 long) = (r7v2 long), (r7v8 long) binds: [B:86:0x0227, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x022a: PHI (r13v11 long) = (r13v8 long), (r13v15 long) binds: [B:86:0x0227, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x022a: PHI (r15v27 kotlinx.coroutines.sync.Mutex) = (r15v23 kotlinx.coroutines.sync.Mutex), (r15v32 kotlinx.coroutines.sync.Mutex) binds: [B:86:0x0227, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x022a: PHI (r17v14 kotlin.coroutines.intrinsics.CoroutineSingletons) = (r17v10 kotlin.coroutines.intrinsics.CoroutineSingletons), (r17v18 kotlin.coroutines.intrinsics.CoroutineSingletons) binds: [B:86:0x0227, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x022a: PHI (r18v6 java.lang.String) = (r18v3 java.lang.String), (r18v9 java.lang.String) binds: [B:86:0x0227, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {all -> 0x01ce, blocks: (B:88:0x022a, B:92:0x0236, B:74:0x018e, B:85:0x020f), top: B:124:0x018e }] */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0234  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0235  */
        /* JADX WARN: Type inference failed for: r15v12 */
        /* JADX WARN: Type inference failed for: r15v14, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r15v17 */
        /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.Unit] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r1v24 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v28 */
        /* JADX WARN: Type inference failed for: r1v29 */
        /* JADX WARN: Type inference failed for: r1v32 */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v34 */
        /* JADX WARN: Type inference failed for: r1v35 */
        /* JADX WARN: Type inference failed for: r1v37 */
        /* JADX WARN: Type inference failed for: r1v38 */
        /* JADX WARN: Type inference failed for: r2v12, types: [okhttp3.ConnectionPool] */
        /* JADX WARN: Type inference failed for: r2v9, types: [okhttp3.ConnectionPool] */
        /* JADX WARN: Type inference failed for: r5v0, types: [byte] */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r5v20 */
        /* JADX WARN: Type inference failed for: r5v23 */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v5, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r6v6, types: [okhttp3.ConnectionPool] */
        /* JADX WARN: Type inference failed for: r9v1, types: [okhttp3.ConnectionPool] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            CoroutineSingletons coroutineSingletons;
            CoroutineSingletons coroutineSingletons2;
            Throwable th;
            String str;
            Object obj2;
            String str2;
            boolean z;
            long j;
            long j2;
            String str3;
            Object obj3;
            long j3;
            int i;
            String str4;
            long j4;
            long j5;
            Mutex mutex2;
            Object objPerformTokenExchange;
            DiscordAuthResult discordAuthResult;
            DiscordGateway discordGateway;
            String str5;
            ?? r1 = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r5 = this.label;
            try {
            } catch (Throwable unused) {
                mutex = r5;
            }
            try {
                if (r5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex mutex3 = DiscordRpcManager.reconnectMutex;
                    str2 = this.$token;
                    this.L$0 = coroutineScope;
                    this.L$1 = mutex3;
                    this.L$2 = str2;
                    this.label = (byte) 1;
                    Object objLock = mutex3.lock(this);
                    r5 = mutex3;
                    if (objLock != coroutineSingletons3) {
                    }
                    return coroutineSingletons3;
                }
                if (r5 == 1) {
                    String str6 = this.L$2;
                    Mutex mutex4 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    str2 = str6;
                    r5 = mutex4;
                } else {
                    if (r5 == 2) {
                        i = this.I$0;
                        j5 = this.J$1;
                        j4 = this.J$0;
                        str4 = this.L$2;
                        mutex = this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            coroutineSingletons = r1;
                            str3 = "Bearer ";
                            r1 = DiscordRpcManager.TAG;
                            objPerformTokenExchange = obj;
                        } catch (DiscordAuthException$InvalidGrant unused2) {
                            coroutineSingletons = r1;
                            r1 = DiscordRpcManager.TAG;
                            mutex2 = mutex;
                            r1 = r1;
                            try {
                                Timber.Forest.tag(r1);
                                ConnectionPool.w$1(new Object[0]);
                                StateFlowImpl stateFlowImpl = (StateFlowImpl) DiscordRpcManager._lastError;
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, "discord_error_token_refresh_failed");
                                DiscordRpcManager.INSTANCE.logout();
                                mutex = mutex2;
                                coroutineSingletons2 = coroutineSingletons;
                                obj2 = null;
                            } catch (Throwable unused3) {
                                mutex = mutex2;
                                coroutineSingletons2 = coroutineSingletons;
                                str = r1;
                                Timber.Forest.tag(str);
                                ConnectionPool.e$1(new Object[0]);
                                StateFlowImpl stateFlowImpl2 = (StateFlowImpl) DiscordRpcManager._lastError;
                                stateFlowImpl2.getClass();
                                obj2 = null;
                                stateFlowImpl2.updateState(null, "discord_error_loopback_timeout");
                                MutableStateFlow mutableStateFlow = DiscordRpcManager._connectionStatus;
                                Status status = Status.Disconnected;
                                StateFlowImpl stateFlowImpl3 = (StateFlowImpl) mutableStateFlow;
                                stateFlowImpl3.getClass();
                                stateFlowImpl3.updateState(null, status);
                                mutex.unlock(obj2);
                                return coroutineSingletons2;
                            }
                            mutex.unlock(obj2);
                            return coroutineSingletons2;
                        } catch (Throwable unused4) {
                            coroutineSingletons = r1;
                            str3 = "Bearer ";
                            r1 = DiscordRpcManager.TAG;
                            j2 = j4;
                            str2 = str4;
                            r5 = mutex;
                            Timber.Forest.tag(r1);
                            ConnectionPool.w$1(new Object[0]);
                            mutex = r5;
                            str4 = str2;
                            discordAuthResult = null;
                            j4 = j2;
                            r1 = r1;
                            if (discordAuthResult != null) {
                            }
                            j3 = j5;
                            obj3 = r1;
                            DiscordRpcManager.gateway.close(4000, "reconnecting");
                            discordGateway = DiscordRpcManager.gateway;
                            this.L$0 = null;
                            this.L$1 = mutex;
                            this.L$2 = str4;
                            this.J$0 = j4;
                            this.J$1 = j3;
                            this.I$0 = i;
                            this.label = (byte) 3;
                            r1 = obj3;
                            if (discordGateway.connect(this) == coroutineSingletons3) {
                            }
                            return coroutineSingletons3;
                        }
                        try {
                            discordAuthResult = (DiscordAuthResult) objPerformTokenExchange;
                            r1 = r1;
                        } catch (DiscordAuthException$InvalidGrant unused5) {
                            mutex2 = mutex;
                            r1 = r1;
                            Timber.Forest.tag(r1);
                            ConnectionPool.w$1(new Object[0]);
                            StateFlowImpl stateFlowImpl4 = (StateFlowImpl) DiscordRpcManager._lastError;
                            stateFlowImpl4.getClass();
                            stateFlowImpl4.updateState(null, "discord_error_token_refresh_failed");
                            DiscordRpcManager.INSTANCE.logout();
                            mutex = mutex2;
                            coroutineSingletons2 = coroutineSingletons;
                            obj2 = null;
                            mutex.unlock(obj2);
                            return coroutineSingletons2;
                        } catch (Throwable unused6) {
                            j2 = j4;
                            str2 = str4;
                            r5 = mutex;
                            Timber.Forest.tag(r1);
                            ConnectionPool.w$1(new Object[0]);
                            mutex = r5;
                            str4 = str2;
                            discordAuthResult = null;
                            j4 = j2;
                            r1 = r1;
                            if (discordAuthResult != null) {
                            }
                            j3 = j5;
                            obj3 = r1;
                            DiscordRpcManager.gateway.close(4000, "reconnecting");
                            discordGateway = DiscordRpcManager.gateway;
                            this.L$0 = null;
                            this.L$1 = mutex;
                            this.L$2 = str4;
                            this.J$0 = j4;
                            this.J$1 = j3;
                            this.I$0 = i;
                            this.label = (byte) 3;
                            r1 = obj3;
                            if (discordGateway.connect(this) == coroutineSingletons3) {
                            }
                            return coroutineSingletons3;
                        }
                        if (discordAuthResult != null) {
                            try {
                                Timber.Forest.tag(r1);
                                ConnectionPool.i(new Integer(discordAuthResult.accessToken.length()), new Long(discordAuthResult.expiresInSec));
                                DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
                                DiscordRpcManager.accessToken = discordAuthResult.accessToken;
                                MutableStateFlow mutableStateFlow2 = DiscordRpcManager._accessTokenFlow;
                                String str7 = discordAuthResult.accessToken;
                                StateFlowImpl stateFlowImpl5 = (StateFlowImpl) mutableStateFlow2;
                                stateFlowImpl5.getClass();
                                stateFlowImpl5.updateState(null, str7);
                                DiscordTokenStore discordTokenStore = DiscordTokenStore.INSTANCE;
                                DiscordTokenStore.storeFull(discordAuthResult.expiresInSec, discordAuthResult.accessToken, discordAuthResult.refreshToken);
                            } catch (Throwable unused7) {
                                coroutineSingletons2 = coroutineSingletons;
                                str = r1;
                                Timber.Forest.tag(str);
                                ConnectionPool.e$1(new Object[0]);
                                StateFlowImpl stateFlowImpl22 = (StateFlowImpl) DiscordRpcManager._lastError;
                                stateFlowImpl22.getClass();
                                obj2 = null;
                                stateFlowImpl22.updateState(null, "discord_error_loopback_timeout");
                                MutableStateFlow mutableStateFlow3 = DiscordRpcManager._connectionStatus;
                                Status status2 = Status.Disconnected;
                                StateFlowImpl stateFlowImpl32 = (StateFlowImpl) mutableStateFlow3;
                                stateFlowImpl32.getClass();
                                stateFlowImpl32.updateState(null, status2);
                                mutex.unlock(obj2);
                                return coroutineSingletons2;
                            }
                        }
                        j3 = j5;
                        obj3 = r1;
                        DiscordRpcManager.gateway.close(4000, "reconnecting");
                        discordGateway = DiscordRpcManager.gateway;
                        this.L$0 = null;
                        this.L$1 = mutex;
                        this.L$2 = str4;
                        this.J$0 = j4;
                        this.J$1 = j3;
                        this.I$0 = i;
                        this.label = (byte) 3;
                        r1 = obj3;
                        if (discordGateway.connect(this) == coroutineSingletons3) {
                            DiscordGateway discordGateway2 = DiscordRpcManager.gateway;
                            str5 = DiscordRpcManager.accessToken;
                            if (str5 == null) {
                            }
                            this.L$0 = null;
                            this.L$1 = mutex;
                            this.L$2 = null;
                            this.J$0 = j4;
                            this.J$1 = j3;
                            this.I$0 = i;
                            this.label = (byte) 4;
                            discordGateway2.identify(str3 + str4);
                            coroutineSingletons2 = coroutineSingletons;
                        }
                        return coroutineSingletons3;
                    }
                    try {
                        if (r5 != 3) {
                            if (r5 != 4) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Mutex mutex5 = this.L$1;
                            try {
                                ResultKt.throwOnFailure(obj);
                                mutex = mutex5;
                                coroutineSingletons2 = r1;
                                obj2 = null;
                            } catch (Throwable unused8) {
                                mutex = mutex5;
                                coroutineSingletons2 = r1;
                            }
                            mutex.unlock(obj2);
                            return coroutineSingletons2;
                        }
                        i = this.I$0;
                        j3 = this.J$1;
                        j4 = this.J$0;
                        str4 = this.L$2;
                        Mutex mutex6 = this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            coroutineSingletons = r1;
                            str3 = "Bearer ";
                            mutex = mutex6;
                            r1 = DiscordRpcManager.TAG;
                            DiscordGateway discordGateway22 = DiscordRpcManager.gateway;
                            str5 = DiscordRpcManager.accessToken;
                            if (str5 == null) {
                                str4 = str5;
                            }
                            this.L$0 = null;
                            this.L$1 = mutex;
                            this.L$2 = null;
                            this.J$0 = j4;
                            this.J$1 = j3;
                            this.I$0 = i;
                            this.label = (byte) 4;
                            discordGateway22.identify(str3 + str4);
                            coroutineSingletons2 = coroutineSingletons;
                        } catch (Throwable unused9) {
                            coroutineSingletons2 = r1;
                            mutex = mutex6;
                        }
                        Timber.Forest.tag(str);
                        ConnectionPool.e$1(new Object[0]);
                        StateFlowImpl stateFlowImpl222 = (StateFlowImpl) DiscordRpcManager._lastError;
                        stateFlowImpl222.getClass();
                        obj2 = null;
                        stateFlowImpl222.updateState(null, "discord_error_loopback_timeout");
                        MutableStateFlow mutableStateFlow32 = DiscordRpcManager._connectionStatus;
                        Status status22 = Status.Disconnected;
                        StateFlowImpl stateFlowImpl322 = (StateFlowImpl) mutableStateFlow32;
                        stateFlowImpl322.getClass();
                        stateFlowImpl322.updateState(null, status22);
                        mutex.unlock(obj2);
                        return coroutineSingletons2;
                    } catch (Throwable th2) {
                        th = th2;
                        r5 = mutex;
                        r5.unlock(null);
                        throw th;
                    }
                    str = DiscordRpcManager.TAG;
                }
                DiscordRpcManager.accessToken = str2;
                ((StateFlowImpl) DiscordRpcManager._accessTokenFlow).setValue(str2);
                DiscordTokenStore discordTokenStore2 = DiscordTokenStore.INSTANCE;
                DiscordTokenStore.storeAccessToken(str2);
                MutableStateFlow mutableStateFlow4 = DiscordRpcManager._connectionStatus;
                Status status3 = Status.Authorizing;
                StateFlowImpl stateFlowImpl6 = (StateFlowImpl) mutableStateFlow4;
                stateFlowImpl6.getClass();
                stateFlowImpl6.updateState(null, status3);
                String refreshToken = DiscordTokenStore.getRefreshToken();
                SharedPreferences sharedPreferences = DiscordTokenStore.prefs;
                if (sharedPreferences != null) {
                    z = true;
                    j = sharedPreferences.getLong("expires_at", 0L);
                } else {
                    z = true;
                    j = 0;
                }
                ?? r9 = Timber.Forest;
                r9.tag(DiscordRpcManager.TAG);
                ConnectionPool.d(Long.valueOf(j));
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                if (refreshToken != null) {
                    try {
                        ?? r15 = (refreshToken.length() != 0 && j > 0 && j - jCurrentTimeMillis < 3600) ? z : 0;
                        r9.tag(DiscordRpcManager.TAG);
                        if (refreshToken != null) {
                            boolean z2 = refreshToken.length() == 0 ? z : false;
                            j2 = j;
                            try {
                                coroutineSingletons = r1;
                            } catch (Throwable unused10) {
                                coroutineSingletons2 = r1;
                            }
                            try {
                                str3 = "Bearer ";
                                ConnectionPool.i(Boolean.valueOf(!z2), new Long(j2), new Long(jCurrentTimeMillis), Boolean.valueOf((boolean) r15));
                                if (r15 == 0) {
                                    obj3 = DiscordRpcManager.TAG;
                                    j3 = jCurrentTimeMillis;
                                    i = r15;
                                    mutex = r5;
                                    str4 = str2;
                                    j4 = j2;
                                    DiscordRpcManager.gateway.close(4000, "reconnecting");
                                    discordGateway = DiscordRpcManager.gateway;
                                    this.L$0 = null;
                                    this.L$1 = mutex;
                                    this.L$2 = str4;
                                    this.J$0 = j4;
                                    this.J$1 = j3;
                                    this.I$0 = i;
                                    this.label = (byte) 3;
                                    r1 = obj3;
                                    if (discordGateway.connect(this) == coroutineSingletons3) {
                                    }
                                    return coroutineSingletons3;
                                }
                                r1 = DiscordRpcManager.TAG;
                                r9.tag(r1);
                                ConnectionPool.i(new Object[0]);
                                try {
                                    DiscordAuth discordAuth = DiscordRpcManager.auth;
                                    this.L$0 = coroutineScope;
                                    this.L$1 = r5;
                                    this.L$2 = str2;
                                    this.J$0 = j2;
                                    this.J$1 = jCurrentTimeMillis;
                                    this.I$0 = r15;
                                    this.label = (byte) 2;
                                    discordAuth.getClass();
                                    objPerformTokenExchange = discordAuth.performTokenExchange("refresh_token", ParametersKt.parameters(new StringsKt__IndentKt$$ExternalSyntheticLambda0(refreshToken, (byte) 12)), this);
                                } catch (DiscordAuthException$InvalidGrant unused11) {
                                    mutex2 = r5;
                                    r1 = r1;
                                    Timber.Forest.tag(r1);
                                    ConnectionPool.w$1(new Object[0]);
                                    StateFlowImpl stateFlowImpl42 = (StateFlowImpl) DiscordRpcManager._lastError;
                                    stateFlowImpl42.getClass();
                                    stateFlowImpl42.updateState(null, "discord_error_token_refresh_failed");
                                    DiscordRpcManager.INSTANCE.logout();
                                    mutex = mutex2;
                                    coroutineSingletons2 = coroutineSingletons;
                                    obj2 = null;
                                    mutex.unlock(obj2);
                                    return coroutineSingletons2;
                                } catch (Throwable unused12) {
                                    j5 = jCurrentTimeMillis;
                                    i = r15;
                                    Timber.Forest.tag(r1);
                                    ConnectionPool.w$1(new Object[0]);
                                    mutex = r5;
                                    str4 = str2;
                                    discordAuthResult = null;
                                    j4 = j2;
                                    r1 = r1;
                                    if (discordAuthResult != null) {
                                    }
                                    j3 = j5;
                                    obj3 = r1;
                                    DiscordRpcManager.gateway.close(4000, "reconnecting");
                                    discordGateway = DiscordRpcManager.gateway;
                                    this.L$0 = null;
                                    this.L$1 = mutex;
                                    this.L$2 = str4;
                                    this.J$0 = j4;
                                    this.J$1 = j3;
                                    this.I$0 = i;
                                    this.label = (byte) 3;
                                    r1 = obj3;
                                    if (discordGateway.connect(this) == coroutineSingletons3) {
                                    }
                                    return coroutineSingletons3;
                                }
                                if (objPerformTokenExchange != coroutineSingletons3) {
                                    j5 = jCurrentTimeMillis;
                                    i = r15;
                                    mutex = r5;
                                    str4 = str2;
                                    j4 = j2;
                                    r1 = r1;
                                    discordAuthResult = (DiscordAuthResult) objPerformTokenExchange;
                                    r1 = r1;
                                    if (discordAuthResult != null) {
                                    }
                                    j3 = j5;
                                    obj3 = r1;
                                    DiscordRpcManager.gateway.close(4000, "reconnecting");
                                    discordGateway = DiscordRpcManager.gateway;
                                    this.L$0 = null;
                                    this.L$1 = mutex;
                                    this.L$2 = str4;
                                    this.J$0 = j4;
                                    this.J$1 = j3;
                                    this.I$0 = i;
                                    this.label = (byte) 3;
                                    r1 = obj3;
                                    if (discordGateway.connect(this) == coroutineSingletons3) {
                                    }
                                }
                                return coroutineSingletons3;
                            } catch (Throwable unused13) {
                                coroutineSingletons2 = coroutineSingletons;
                                String str8 = DiscordRpcManager.TAG;
                                mutex = r5;
                                str = str8;
                                Timber.Forest.tag(str);
                                ConnectionPool.e$1(new Object[0]);
                                StateFlowImpl stateFlowImpl2222 = (StateFlowImpl) DiscordRpcManager._lastError;
                                stateFlowImpl2222.getClass();
                                obj2 = null;
                                stateFlowImpl2222.updateState(null, "discord_error_loopback_timeout");
                                MutableStateFlow mutableStateFlow322 = DiscordRpcManager._connectionStatus;
                                Status status222 = Status.Disconnected;
                                StateFlowImpl stateFlowImpl3222 = (StateFlowImpl) mutableStateFlow322;
                                stateFlowImpl3222.getClass();
                                stateFlowImpl3222.updateState(null, status222);
                                mutex.unlock(obj2);
                                return coroutineSingletons2;
                            }
                        }
                    } catch (Throwable unused14) {
                        coroutineSingletons2 = r1;
                        mutex = r5;
                    }
                }
                mutex.unlock(obj2);
                return coroutineSingletons2;
            } catch (Throwable th3) {
                th = th3;
                r5.unlock(null);
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.discord.DiscordRpcManager$refreshAndReconnect$1, reason: invalid class name and case insensitive filesystem */
    public final class C01461 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C01461(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DiscordRpcManager.this.refreshAndReconnect(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.discord.DiscordRpcManager$setActivity$1, reason: invalid class name and case insensitive filesystem */
    public final class C01471 extends SuspendLambda implements Function2 {
        public final /* synthetic */ DiscordActivity $activity;
        public final /* synthetic */ long $activityIdAtLaunch;
        public final /* synthetic */ List $buttons;
        public final /* synthetic */ String $currentToken;
        public final /* synthetic */ String $largeImageUrl;
        public final /* synthetic */ String $smallImageUrl;
        public final /* synthetic */ String $songIdAtLaunch;
        public final /* synthetic */ PresenceStatus $status;
        public String L$0;
        public String L$1;
        public byte label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01471(String str, String str2, String str3, long j, DiscordActivity discordActivity, List list, PresenceStatus presenceStatus, String str4, Continuation continuation) {
            super(2, continuation);
            this.$currentToken = str;
            this.$largeImageUrl = str2;
            this.$smallImageUrl = str3;
            this.$activityIdAtLaunch = j;
            this.$activity = discordActivity;
            this.$buttons = list;
            this.$status = presenceStatus;
            this.$songIdAtLaunch = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C01471(this.$currentToken, this.$largeImageUrl, this.$smallImageUrl, this.$activityIdAtLaunch, this.$activity, this.$buttons, this.$status, this.$songIdAtLaunch, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C01471) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
        
            if (r3 == r5) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
        
            if (r2 == r5) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
        
            return r5;
         */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String strConcat;
            String str;
            String str2;
            Object objResolve;
            String str3;
            String str4;
            Object objResolve2;
            String str5;
            long j;
            long j2;
            byte b = this.label;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                strConcat = "Bearer ".concat(this.$currentToken);
                String str6 = this.$largeImageUrl;
                if (str6 == null || str6.length() == 0) {
                    str = strConcat;
                    str2 = null;
                    str3 = this.$smallImageUrl;
                    if (str3 != null || str3.length() == 0) {
                        str4 = null;
                        str5 = str2;
                        Unit unit = Unit.INSTANCE;
                        if (str5 != null) {
                        }
                        j = DiscordRpcManager.currentActivityId.get();
                        j2 = this.$activityIdAtLaunch;
                        if (j2 != j) {
                        }
                    } else {
                        DiscordExternalAssets discordExternalAssets = DiscordExternalAssets.INSTANCE;
                        String str7 = DiscordRpcManager.appId;
                        this.L$0 = null;
                        this.L$1 = str2;
                        this.label = (byte) 2;
                        objResolve2 = discordExternalAssets.resolve(str3, str7, str, this);
                    }
                } else {
                    DiscordExternalAssets discordExternalAssets2 = DiscordExternalAssets.INSTANCE;
                    String str8 = DiscordRpcManager.appId;
                    this.L$0 = strConcat;
                    this.label = (byte) 1;
                    objResolve = discordExternalAssets2.resolve(str6, str8, strConcat, this);
                }
            } else {
                if (b != 1) {
                    if (b != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objResolve2 = obj;
                    str4 = (String) objResolve2;
                    str5 = str2;
                    Unit unit2 = Unit.INSTANCE;
                    if (str5 != null && str4 == null) {
                        Timber.Forest.tag(DiscordRpcManager.TAG);
                        ConnectionPool.i(new Object[0]);
                        return unit2;
                    }
                    j = DiscordRpcManager.currentActivityId.get();
                    j2 = this.$activityIdAtLaunch;
                    if (j2 != j) {
                        Timber.Forest.tag(DiscordRpcManager.TAG);
                        ConnectionPool.i(new Long(j2), new Long(DiscordRpcManager.currentActivityId.get()));
                        return unit2;
                    }
                    DiscordActivity discordActivity = this.$activity;
                    String str9 = discordActivity.name;
                    ActivityType activityTypeActivityTypeToEnum = DiscordRpcManager.INSTANCE.activityTypeToEnum(discordActivity.activityType);
                    String str10 = discordActivity.details;
                    String str11 = discordActivity.state;
                    String str12 = discordActivity.largeText;
                    String str13 = discordActivity.smallText;
                    Long l = new Long(discordActivity.startTimestamp);
                    if (l.longValue() <= 0) {
                        l = null;
                    }
                    Long l2 = discordActivity.endTimestamp;
                    ActivityPayload activityPayloadBuildActivity$default = DiscordPresence.buildActivity$default(str9, activityTypeActivityTypeToEnum, str10, str11, str5, str12, str4, str13, l, (l2 == null || l2.longValue() <= 0) ? null : l2, this.$buttons, 16);
                    DiscordRpcManager.lastActivity = activityPayloadBuildActivity$default;
                    try {
                        String strBuildPresenceUpdate$default = DiscordPresence.buildPresenceUpdate$default(this.$status, CollectionsKt__IterablesKt.listOf(activityPayloadBuildActivity$default));
                        Timber.Forest.tag(DiscordRpcManager.TAG);
                        ConnectionPool.i(this.$songIdAtLaunch);
                        DiscordGateway discordGateway = DiscordRpcManager.gateway;
                        discordGateway.getClass();
                        discordGateway.send(strBuildPresenceUpdate$default);
                        return unit2;
                    } catch (IllegalStateException unused) {
                        Timber.Forest.tag(DiscordRpcManager.TAG);
                        ConnectionPool.w$1(new Object[0]);
                        return unit2;
                    } catch (Throwable unused2) {
                        Timber.Forest.tag(DiscordRpcManager.TAG);
                        ConnectionPool.e$1(new Object[0]);
                        return unit2;
                    }
                }
                strConcat = this.L$0;
                ResultKt.throwOnFailure(obj);
                objResolve = obj;
            }
            String str14 = (String) objResolve;
            str = strConcat;
            str2 = str14;
            str3 = this.$smallImageUrl;
            if (str3 != null) {
            }
            str4 = null;
            str5 = str2;
            Unit unit22 = Unit.INSTANCE;
            if (str5 != null) {
            }
            j = DiscordRpcManager.currentActivityId.get();
            j2 = this.$activityIdAtLaunch;
            if (j2 != j) {
            }
        }
    }

    static {
        DiscordRpcManager discordRpcManager = new DiscordRpcManager();
        INSTANCE = discordRpcManager;
        currentActivityId = new AtomicLong(0L);
        reconnectMutex = new MutexImpl();
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        _accessTokenFlow = stateFlowImplMutableStateFlow;
        accessTokenFlow = stateFlowImplMutableStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(Status.Disconnected);
        _connectionStatus = stateFlowImplMutableStateFlow2;
        connectionStatus = stateFlowImplMutableStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        _lastError = stateFlowImplMutableStateFlow3;
        lastError = stateFlowImplMutableStateFlow3;
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        _currentUser = stateFlowImplMutableStateFlow4;
        currentUser = stateFlowImplMutableStateFlow4;
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(0);
        _settingsChanged = stateFlowImplMutableStateFlow5;
        settingsChanged = stateFlowImplMutableStateFlow5;
        SupervisorJobImpl supervisorJobImplSupervisorJob$default = AwaitKt.SupervisorJob$default();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        scope = AwaitKt.CoroutineScope(StringsKt__IndentKt.plus(supervisorJobImplSupervisorJob$default, DefaultIoScheduler.INSTANCE));
        appId = BuildConfigProvider.appId;
        auth = new DiscordAuth();
        gateway = discordRpcManager.createGateway(scope);
    }

    private DiscordRpcManager() {
    }

    public static final /* synthetic */ void access$authorize$completeWith(Function1 function1, boolean z) {
        authorize$completeWith(function1, z);
    }

    public static final /* synthetic */ DiscordAuth access$getAuth$p() {
        return auth;
    }

    public static final /* synthetic */ DiscordGateway access$getGateway$p() {
        return gateway;
    }

    public static final /* synthetic */ Mutex access$getReconnectMutex$p() {
        return reconnectMutex;
    }

    public static final /* synthetic */ MutableStateFlow access$get_accessTokenFlow$p() {
        return _accessTokenFlow;
    }

    public static final /* synthetic */ MutableStateFlow access$get_connectionStatus$p() {
        return _connectionStatus;
    }

    public static final /* synthetic */ MutableStateFlow access$get_lastError$p() {
        return _lastError;
    }

    public static final /* synthetic */ void access$setAccessToken$p(String str) {
        accessToken = str;
    }

    public static final /* synthetic */ void access$setAuthorizeInProgress$p(boolean z) {
        authorizeInProgress = z;
    }

    public static final /* synthetic */ void access$set_authorized$p(boolean z) {
        _authorized = z;
    }

    public static final /* synthetic */ void access$set_ready$p(boolean z) {
        _ready = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActivityType activityTypeToEnum(int code) {
        if (code == 0) {
            return ActivityType.Playing;
        }
        if (code == 1) {
            return ActivityType.Streaming;
        }
        ActivityType activityType = ActivityType.Listening;
        return code != 2 ? code != 3 ? code != 4 ? code != 5 ? activityType : ActivityType.Competing : ActivityType.Custom : ActivityType.Watching : activityType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void authorize$completeWith(Function1 function1, boolean z) {
        CoroutineScope coroutineScope = scope;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        AwaitKt.launch$default(coroutineScope, MainDispatcherLoader.dispatcher, null, new DiscordRpcManager$authorize$completeWith$1(function1, z, null), 2);
    }

    private final DiscordGateway createGateway(CoroutineScope scope2) {
        return new DiscordGateway(appId, new EjsChallengeSolver.AnonymousClass2(1, null, (byte) 1), scope2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleGatewayEvent(GatewayEvent gatewayEvent, Continuation continuation) {
        Status status = Status.Connected;
        Unit unit = Unit.INSTANCE;
        Continuation continuation2 = null;
        if (gatewayEvent != null) {
            byte b = 1;
            if (gatewayEvent instanceof GatewayEvent.Ready) {
                Timber.Forest.tag(TAG);
                ConnectionPool.i(StringsKt.take(8, ((GatewayEvent.Ready) gatewayEvent).sessionId));
                _ready = true;
                _authorized = true;
                StateFlowImpl stateFlowImpl = (StateFlowImpl) _connectionStatus;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, status);
                ((StateFlowImpl) _lastError).setValue(null);
                String str = accessToken;
                if (str != null) {
                    AwaitKt.launch$default(scope, null, null, new LyricsUtils.AnonymousClass2(str, continuation2, b), 3);
                    return unit;
                }
            } else {
                if (gatewayEvent instanceof GatewayEvent.Resumed) {
                    Timber.Forest.tag(TAG);
                    ConnectionPool.i(new Object[0]);
                    _ready = true;
                    _authorized = true;
                    StateFlowImpl stateFlowImpl2 = (StateFlowImpl) _connectionStatus;
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, status);
                    ((StateFlowImpl) _lastError).setValue(null);
                    return unit;
                }
                if (gatewayEvent instanceof GatewayEvent.Disconnected) {
                    Timber.Forest.tag(TAG);
                    GatewayEvent.Disconnected disconnected = (GatewayEvent.Disconnected) gatewayEvent;
                    ConnectionPool.i(new Integer(disconnected.code), Boolean.valueOf(disconnected.remote), disconnected.reason);
                    _ready = false;
                    _authorized = false;
                    MutableStateFlow mutableStateFlow = _connectionStatus;
                    Status status2 = Status.Disconnected;
                    StateFlowImpl stateFlowImpl3 = (StateFlowImpl) mutableStateFlow;
                    stateFlowImpl3.getClass();
                    stateFlowImpl3.updateState(null, status2);
                    currentSongId = null;
                    currentIsPlaying = false;
                    Job job = imageResolutionJob;
                    if (job != null) {
                        job.cancel(null);
                    }
                    imageResolutionJob = null;
                    if (ArraysKt.toSet(new Integer[]{new Integer(4001), new Integer(4004)}).contains(new Integer(disconnected.code)) && StringsKt.contains(disconnected.reason, "max reconnect", true)) {
                        MutableStateFlow mutableStateFlow2 = _lastError;
                        int i = disconnected.code;
                        ((StateFlowImpl) mutableStateFlow2).setValue(i != 4001 ? i != 4004 ? (String) ((StateFlowImpl) mutableStateFlow2).getValue() : "discord_error_token_refresh_failed" : "discord_error_invalid_scope");
                        return unit;
                    }
                } else {
                    if (gatewayEvent instanceof GatewayEvent.InvalidSession) {
                        Timber.Forest.tag(TAG);
                        ConnectionPool.w(Boolean.valueOf(((GatewayEvent.InvalidSession) gatewayEvent).resumable));
                        Job job2 = imageResolutionJob;
                        if (job2 != null) {
                            job2.cancel(null);
                        }
                        imageResolutionJob = null;
                        return unit;
                    }
                    if (gatewayEvent instanceof GatewayEvent.RefreshToken) {
                        Timber.Forest.tag(TAG);
                        ConnectionPool.w(new Object[0]);
                        AwaitKt.launch$default(scope, null, null, new C01441(2, continuation2, b), 3);
                        return unit;
                    }
                    if (!(gatewayEvent instanceof GatewayEvent.Hello) && !(gatewayEvent instanceof GatewayEvent.HeartbeatAck)) {
                        if (gatewayEvent instanceof GatewayEvent.TextDispatch) {
                            Timber.Forest.tag(TAG);
                            GatewayEvent.TextDispatch textDispatch = (GatewayEvent.TextDispatch) gatewayEvent;
                            ConnectionPool.v(new Integer(textDispatch.op), textDispatch.t);
                            return unit;
                        }
                    }
                }
            }
            return unit;
        }
        PathKt$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshAndReconnect(Continuation continuation) {
        C01461 c01461;
        if (continuation instanceof C01461) {
            c01461 = (C01461) continuation;
            int i = c01461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01461.label = i - Integer.MIN_VALUE;
            } else {
                c01461 = new C01461(continuation);
            }
        }
        Object objPerformTokenExchange = c01461.result;
        int i2 = c01461.label;
        Unit unit = Unit.INSTANCE;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objPerformTokenExchange);
                DiscordTokenStore discordTokenStore = DiscordTokenStore.INSTANCE;
                String refreshToken = DiscordTokenStore.getRefreshToken();
                if (refreshToken == null || refreshToken.length() == 0) {
                    Timber.Forest.tag(TAG);
                    ConnectionPool.w(new Object[0]);
                    StateFlowImpl stateFlowImpl = (StateFlowImpl) _lastError;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, "discord_error_token_refresh_failed");
                    logout();
                    return unit;
                }
                DiscordAuth discordAuth = auth;
                c01461.label = 1;
                discordAuth.getClass();
                objPerformTokenExchange = discordAuth.performTokenExchange("refresh_token", ParametersKt.parameters(new StringsKt__IndentKt$$ExternalSyntheticLambda0(refreshToken, (byte) 12)), c01461);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objPerformTokenExchange == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(objPerformTokenExchange);
            }
            DiscordAuthResult discordAuthResult = (DiscordAuthResult) objPerformTokenExchange;
            Timber.Forest.tag(TAG);
            String str = discordAuthResult.accessToken;
            long j = discordAuthResult.expiresInSec;
            ConnectionPool.i(new Integer(str.length()), new Long(j));
            DiscordTokenStore discordTokenStore2 = DiscordTokenStore.INSTANCE;
            DiscordTokenStore.storeFull(j, str, discordAuthResult.refreshToken);
            reconnectWithToken(str);
            return unit;
        } catch (DiscordAuthException$InvalidGrant unused) {
            Timber.Forest.tag(TAG);
            ConnectionPool.w$1(new Object[0]);
            StateFlowImpl stateFlowImpl2 = (StateFlowImpl) _lastError;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, "discord_error_token_refresh_failed");
            logout();
            return unit;
        } catch (Throwable unused2) {
            Timber.Forest.tag(TAG);
            ConnectionPool.e$1(new Object[0]);
            StateFlowImpl stateFlowImpl3 = (StateFlowImpl) _lastError;
            stateFlowImpl3.getClass();
            stateFlowImpl3.updateState(null, "discord_error_token_refresh_failed");
            return unit;
        }
    }

    public static /* synthetic */ void setActivity$default(DiscordRpcManager discordRpcManager, DiscordActivity discordActivity, String str, boolean z, PresenceStatus presenceStatus, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            presenceStatus = PresenceStatus.Online;
        }
        discordRpcManager.setActivity(discordActivity, str, z, presenceStatus);
    }

    private final void startEventCollection() {
        AwaitKt.launch$default(scope, null, null, new C01441(2, null, (byte) 2), 3);
    }

    public final void authorize(Activity activity, Function1 onComplete) {
        activity.getClass();
        onComplete.getClass();
        byte b = 2;
        byte b2 = 0;
        Continuation continuation = null;
        if (authorizeInProgress) {
            Timber.Forest.tag(TAG);
            ConnectionPool.w(new Object[0]);
            CoroutineScope coroutineScope = scope;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            AwaitKt.launch$default(coroutineScope, MainDispatcherLoader.dispatcher, null, new AnonymousClass1(b2, continuation, onComplete), 2);
            return;
        }
        byte b3 = 1;
        authorizeInProgress = true;
        if (_ready && _authorized) {
            Timber.Forest.tag(TAG);
            ConnectionPool.d(new Object[0]);
            authorizeInProgress = false;
            CoroutineScope coroutineScope2 = scope;
            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
            AwaitKt.launch$default(coroutineScope2, MainDispatcherLoader.dispatcher, null, new AnonymousClass1(b3, continuation, onComplete), 2);
            return;
        }
        if (!_authorized) {
            MutableStateFlow mutableStateFlow = _connectionStatus;
            Status status = Status.Authorizing;
            StateFlowImpl stateFlowImpl = (StateFlowImpl) mutableStateFlow;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, status);
            ((StateFlowImpl) _lastError).setValue(null);
            AwaitKt.launch$default(scope, null, null, new AnonymousClass4(activity, onComplete, continuation, b2), 3);
            return;
        }
        Timber.Forest.tag(TAG);
        ConnectionPool.d(new Object[0]);
        authorizeInProgress = false;
        String str = accessToken;
        if (str == null) {
            str = "";
        }
        reconnectWithToken(str);
        CoroutineScope coroutineScope3 = scope;
        DefaultScheduler defaultScheduler3 = Dispatchers.Default;
        AwaitKt.launch$default(coroutineScope3, MainDispatcherLoader.dispatcher, null, new AnonymousClass1(b, continuation, onComplete), 2);
    }

    public final void cancelAuthorize() {
        Timber.Forest.tag(TAG);
        ConnectionPool.i(new Object[0]);
        auth.getClass();
        CompletableDeferredImpl completableDeferredImpl = DiscordOAuthActivity.deferred;
        CompletableDeferredImpl completableDeferredImpl2 = DiscordOAuthActivity.deferred;
        if (completableDeferredImpl2 == null || completableDeferredImpl2.isCompleted()) {
            return;
        }
        completableDeferredImpl2.completeExceptionally(new CancellationException("Authorization cancelled by user"));
    }

    public final void clear() {
        if (!_ready) {
            Timber.Forest.tag(TAG);
            ConnectionPool.w(new Object[0]);
            return;
        }
        if (lastActivity == null && currentSongId == null) {
            Timber.Forest.tag(TAG);
            ConnectionPool.d(new Object[0]);
            return;
        }
        lastActivity = null;
        currentSongId = null;
        currentIsPlaying = false;
        currentActivityHadImages = false;
        currentActivityId.incrementAndGet();
        Job job = imageResolutionJob;
        if (job != null) {
            job.cancel(null);
        }
        try {
            DiscordGateway discordGateway = gateway;
            String strBuildPresenceUpdate$default = DiscordPresence.buildPresenceUpdate$default(PresenceStatus.Online, EmptyList.INSTANCE);
            discordGateway.getClass();
            discordGateway.send(strBuildPresenceUpdate$default);
        } catch (IllegalStateException unused) {
            Timber.Forest.tag(TAG);
            ConnectionPool.w$1(new Object[0]);
        } catch (Throwable unused2) {
            Timber.Forest.tag(TAG);
            ConnectionPool.e$1(new Object[0]);
        }
    }

    public final void clearLastError() {
        ((StateFlowImpl) _lastError).setValue(null);
    }

    public final void destroy() {
        Timber.Forest.tag(TAG);
        ConnectionPool.i(Boolean.valueOf(initialized));
        currentActivityId.incrementAndGet();
        Job job = imageResolutionJob;
        if (job != null) {
            job.cancel(null);
        }
        try {
            gateway.close(CIOKt.DEFAULT_HTTP_POOL_SIZE, "destroy");
        } catch (Throwable unused) {
        }
        try {
            OkHttpClient okHttpClient = gateway.httpClient;
            okHttpClient.dispatcher.executorService().shutdown();
            okHttpClient.connectionPool.evictAll();
        } catch (Throwable unused2) {
        }
        AwaitKt.cancel(scope, (CancellationException) null);
        _ready = false;
        _authorized = false;
        initialized = false;
        MutableStateFlow mutableStateFlow = _connectionStatus;
        Status status = Status.Disconnected;
        StateFlowImpl stateFlowImpl = (StateFlowImpl) mutableStateFlow;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, status);
        lastActivity = null;
        currentSongId = null;
        currentIsPlaying = false;
        currentActivityHadImages = false;
    }

    public final void disconnect() {
        Timber.Forest.tag(TAG);
        ConnectionPool.i(new Object[0]);
        currentActivityId.incrementAndGet();
        Job job = imageResolutionJob;
        if (job != null) {
            job.cancel(null);
        }
        try {
            gateway.close(CIOKt.DEFAULT_HTTP_POOL_SIZE, "user disconnect");
        } catch (Throwable unused) {
        }
        MutableStateFlow mutableStateFlow = _connectionStatus;
        Status status = Status.Disconnected;
        StateFlowImpl stateFlowImpl = (StateFlowImpl) mutableStateFlow;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, status);
        _ready = false;
        _authorized = false;
        currentSongId = null;
        currentIsPlaying = false;
        currentActivityHadImages = false;
    }

    public final DiscordUser fetchCurrentUser(String token) throws JSONException, IOException {
        String text;
        String str;
        token.getClass();
        try {
            URLConnection uRLConnectionOpenConnection = new URL("https://discord.com/api/v10/users/@me").openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty(HttpHeaders.Authorization, "Bearer ".concat(token));
            httpURLConnection.setRequestProperty(HttpHeaders.Accept, "application/json");
            int responseCode = httpURLConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                InputStream errorStream = httpURLConnection.getErrorStream();
                text = errorStream != null ? RegexKt.readText(new BufferedReader(new InputStreamReader(errorStream, Charsets.UTF_8), 8192)) : "";
            } else {
                InputStream inputStream = httpURLConnection.getInputStream();
                inputStream.getClass();
                text = RegexKt.readText(new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192));
            }
            httpURLConnection.disconnect();
            if (200 > responseCode || responseCode >= 300) {
                Timber.Forest.tag(TAG);
                ConnectionPool.w(new Object[0]);
                return null;
            }
            JSONObject jSONObject = new JSONObject(text);
            String string = jSONObject.getString("id");
            String string2 = jSONObject.getString("username");
            String strOptString = jSONObject.optString("global_name", string2);
            String strOptString2 = jSONObject.optString("avatar");
            strOptString2.getClass();
            if (strOptString2.length() <= 0 || strOptString2.equals("null")) {
                str = null;
            } else {
                str = "https://cdn.discordapp.com/avatars/" + string + "/" + strOptString2 + ".png";
            }
            string.getClass();
            string2.getClass();
            strOptString.getClass();
            return new DiscordUser(string, string2, strOptString, str);
        } catch (Exception unused) {
            Timber.Forest.tag(TAG);
            ConnectionPool.e$1(new Object[0]);
            return null;
        }
    }

    public final String getAccessToken() {
        return accessToken;
    }

    public final StateFlow getAccessTokenFlow() {
        return accessTokenFlow;
    }

    public final StateFlow getConnectionStatus() {
        return connectionStatus;
    }

    public final StateFlow getCurrentUser() {
        return currentUser;
    }

    public final StateFlow getLastError() {
        return lastError;
    }

    public final StateFlow getSettingsChanged() {
        return settingsChanged;
    }

    public final void init(Context context) {
        context.getClass();
        DiscordTokenStore discordTokenStore = DiscordTokenStore.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        byte b = 0;
        if (DiscordTokenStore.prefs == null) {
            synchronized (discordTokenStore) {
                if (DiscordTokenStore.prefs == null) {
                    try {
                        DiscordPresence.INSTANCE.getOrCreateKey();
                        DiscordTokenStore.prefs = applicationContext.getApplicationContext().getSharedPreferences("discord_token", 0);
                        DiscordTokenStore.initDeferred.makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
                    } catch (Exception e) {
                        Timber.Forest.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        DiscordTokenStore.initDeferred.completeExceptionally(e);
                    }
                }
            }
        }
        if (initialized && AwaitKt.isActive(scope)) {
            Timber.Forest.tag(TAG);
            ConnectionPool.i(new Object[0]);
            return;
        }
        if (!AwaitKt.isActive(scope)) {
            Timber.Forest.tag(TAG);
            ConnectionPool.i(new Object[0]);
            SupervisorJobImpl supervisorJobImplSupervisorJob$default = AwaitKt.SupervisorJob$default();
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            ContextScope contextScopeCoroutineScope = AwaitKt.CoroutineScope(StringsKt__IndentKt.plus(supervisorJobImplSupervisorJob$default, DefaultIoScheduler.INSTANCE));
            scope = contextScopeCoroutineScope;
            gateway = createGateway(contextScopeCoroutineScope);
        }
        initialized = true;
        MutableStateFlow mutableStateFlow = _connectionStatus;
        Status status = Status.Disconnected;
        StateFlowImpl stateFlowImpl = (StateFlowImpl) mutableStateFlow;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, status);
        startEventCollection();
        Timber.Forest.tag(TAG);
        ConnectionPool.i(new Object[0]);
        AwaitKt.launch$default(scope, null, null, new C01441(2, null, b), 3);
    }

    public final boolean isAuthorized() {
        return _authorized;
    }

    public final boolean isInitialized() {
        return initialized;
    }

    public final boolean isReady() {
        return _ready;
    }

    public final boolean isShowingSong(String songId, boolean isPlaying) {
        Job job;
        songId.getClass();
        if (!Intrinsics.areEqual(currentSongId, songId) || currentIsPlaying != isPlaying || lastActivity == null) {
            return false;
        }
        if (currentActivityHadImages) {
            ActivityPayload activityPayload = lastActivity;
            if ((activityPayload != null ? activityPayload.largeImage : null) == null) {
                ActivityPayload activityPayload2 = lastActivity;
                if ((activityPayload2 != null ? activityPayload2.smallImage : null) == null && (imageResolutionJob == null || ((job = imageResolutionJob) != null && job.isCompleted()))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void logout() {
        ConnectionPool connectionPool = Timber.Forest;
        connectionPool.tag(TAG);
        ConnectionPool.i(new Object[0]);
        disconnect();
        accessToken = null;
        ((StateFlowImpl) _accessTokenFlow).setValue(null);
        ((StateFlowImpl) _currentUser).setValue(null);
        DiscordTokenStore discordTokenStore = DiscordTokenStore.INSTANCE;
        SharedPreferences sharedPreferences = DiscordTokenStore.prefs;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("access_token");
            editorEdit.remove("refresh_token");
            editorEdit.remove("expires_at");
            editorEdit.remove("device_vendor_id");
            editorEdit.remove("client_uuid");
            editorEdit.apply();
        }
        connectionPool.tag(TAG);
        ConnectionPool.d(new Object[0]);
        HexFormatKt._superProperties = null;
        HexFormatKt._base64 = null;
        ((StateFlowImpl) _lastError).setValue(null);
        lastActivity = null;
        currentActivityHadImages = false;
    }

    public final void notifySettingsChanged() {
        Timber.Forest.tag(TAG);
        StateFlowImpl stateFlowImpl = (StateFlowImpl) _settingsChanged;
        ConnectionPool.d(Integer.valueOf(((Number) stateFlowImpl.getValue()).intValue() + 1));
        stateFlowImpl.updateState(null, Integer.valueOf(((Number) stateFlowImpl.getValue()).intValue() + 1));
        currentSongId = null;
        currentIsPlaying = false;
    }

    public final void reconnectWithToken(String token) {
        token.getClass();
        if (initialized) {
            AwaitKt.launch$default(scope, null, null, new C01451(token, null), 3);
        } else {
            Timber.Forest.tag(TAG);
            ConnectionPool.w(new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setActivity(DiscordActivity activity, String songId, boolean isPlaying, PresenceStatus status) {
        boolean z;
        String str;
        ConnectionPool connectionPool;
        Job job;
        String str2;
        String str3;
        String str4;
        activity.getClass();
        status.getClass();
        if (!_ready) {
            Timber.Forest.tag(TAG);
            ConnectionPool.w(activity.name);
            return;
        }
        boolean z2 = true;
        if (Intrinsics.areEqual(songId, currentSongId) && isPlaying == currentIsPlaying) {
            String str5 = activity.largeImage;
            if (str5 == null) {
                String str6 = activity.smallImage;
                if (str6 != null) {
                    ActivityPayload activityPayload = lastActivity;
                    if (!str6.equals(activityPayload != null ? activityPayload.smallImage : null)) {
                    }
                }
                z = false;
            } else {
                ActivityPayload activityPayload2 = lastActivity;
                if (str5.equals(activityPayload2 != null ? activityPayload2.largeImage : null)) {
                }
            }
        } else {
            z = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z && lastActivitySentAtMs > 0 && jCurrentTimeMillis - lastActivitySentAtMs < 2000) {
            Timber.Forest.tag(TAG);
            ConnectionPool.v(Boolean.valueOf(z));
            return;
        }
        lastActivitySentAtMs = jCurrentTimeMillis;
        currentSongId = songId;
        currentIsPlaying = isPlaying;
        currentActivityId.incrementAndGet();
        String str7 = activity.largeImage;
        if ((str7 == null || str7.length() == 0) && ((str = activity.smallImage) == null || str.length() == 0)) {
            z2 = false;
        }
        currentActivityHadImages = z2;
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
        String str8 = activity.button1Label;
        if (str8 != null && str8.length() != 0 && (str4 = activity.button1Url) != null && str4.length() != 0) {
            listBuilderCreateListBuilder.add(new Pair(activity.button1Label, activity.button1Url));
        }
        String str9 = activity.button2Label;
        if (str9 != null && str9.length() != 0 && (str3 = activity.button2Url) != null && str3.length() != 0) {
            listBuilderCreateListBuilder.add(new Pair(activity.button2Label, activity.button2Url));
        }
        ListBuilder listBuilderBuild = CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder);
        String str10 = activity.name;
        ActivityType activityTypeActivityTypeToEnum = activityTypeToEnum(activity.activityType);
        String str11 = activity.details;
        String str12 = activity.state;
        long j = activity.startTimestamp;
        Long lValueOf = j > 0 ? Long.valueOf(j) : null;
        Long l = activity.endTimestamp;
        ActivityPayload activityPayloadBuildActivity$default = DiscordPresence.buildActivity$default(str10, activityTypeActivityTypeToEnum, str11, str12, null, null, null, null, lValueOf, (l == null || l.longValue() <= 0) ? null : l, listBuilderBuild, 496);
        lastActivity = activityPayloadBuildActivity$default;
        try {
            String strBuildPresenceUpdate$default = DiscordPresence.buildPresenceUpdate$default(status, CollectionsKt__IterablesKt.listOf(activityPayloadBuildActivity$default));
            connectionPool = Timber.Forest;
            connectionPool.tag(TAG);
            ConnectionPool.i(Integer.valueOf(activity.activityType), activity.name, activity.details, activity.state, songId, Boolean.valueOf(isPlaying), Integer.valueOf(listBuilderBuild.getSize()));
            DiscordGateway discordGateway = gateway;
            discordGateway.getClass();
            discordGateway.send(strBuildPresenceUpdate$default);
        } catch (IllegalStateException unused) {
            connectionPool = Timber.Forest;
            connectionPool.tag(TAG);
            ConnectionPool.w$1(new Object[0]);
            job = imageResolutionJob;
            if (job != null) {
            }
            str2 = accessToken;
            if (str2 == null) {
            }
        } catch (Throwable unused2) {
            connectionPool = Timber.Forest;
            connectionPool.tag(TAG);
            ConnectionPool.e$1(new Object[0]);
            job = imageResolutionJob;
            if (job != null) {
            }
            str2 = accessToken;
            if (str2 == null) {
            }
        }
        job = imageResolutionJob;
        if (job != null) {
            job.cancel(null);
        }
        str2 = accessToken;
        if (str2 == null) {
            return;
        }
        String str13 = activity.largeImage;
        String str14 = activity.smallImage;
        if ((str13 == null || str13.length() == 0) && (str14 == null || str14.length() == 0)) {
            return;
        }
        connectionPool.tag(TAG);
        ConnectionPool.d(str13 != null ? StringsKt.take(80, str13) : null, str14 != null ? StringsKt.take(80, str14) : null);
        imageResolutionJob = AwaitKt.launch$default(scope, null, null, new C01471(str2, str13, str14, currentActivityId.get(), activity, listBuilderBuild, status, songId, null), 3);
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.discord.DiscordRpcManager$init$1, reason: invalid class name and case insensitive filesystem */
    public final class C01441 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01441() {
            super(2, null);
            this.$r8$classId = (byte) 8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new C01441(2, continuation, (byte) 0);
                case 1:
                    return new C01441(2, continuation, (byte) 1);
                case 2:
                    return new C01441(2, continuation, (byte) 2);
                case 3:
                    C01441 c01441 = new C01441(2, continuation, (byte) 3);
                    c01441.label = ((Boolean) obj).booleanValue();
                    return c01441;
                case 4:
                    C01441 c014412 = new C01441(2, continuation, (byte) 4);
                    c014412.label = ((Boolean) obj).booleanValue();
                    return c014412;
                case 5:
                    return new C01441(2, continuation, (byte) 5);
                case 6:
                    C01441 c014413 = new C01441(2, continuation, (byte) 6);
                    c014413.label = ((Boolean) obj).booleanValue();
                    return c014413;
                case 7:
                    C01441 c014414 = new C01441(2, continuation, (byte) 7);
                    c014414.label = ((Boolean) obj).booleanValue();
                    return c014414;
                default:
                    return new C01441(2, continuation, (byte) 8);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    return ((C01441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 1:
                    return ((C01441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 2:
                    ((C01441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                case 3:
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C01441) create(bool, (Continuation) obj2)).invokeSuspend(unit);
                case 4:
                    Boolean bool2 = (Boolean) obj;
                    bool2.booleanValue();
                    return ((C01441) create(bool2, (Continuation) obj2)).invokeSuspend(unit);
                case 5:
                    return ((C01441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 6:
                    Boolean bool3 = (Boolean) obj;
                    bool3.booleanValue();
                    return ((C01441) create(bool3, (Continuation) obj2)).invokeSuspend(unit);
                case 7:
                    Boolean bool4 = (Boolean) obj;
                    bool4.booleanValue();
                    return ((C01441) create(bool4, (Continuation) obj2)).invokeSuspend(unit);
                default:
                    return ((C01441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        DiscordTokenStore discordTokenStore = DiscordTokenStore.INSTANCE;
                        this.label = true;
                        obj = discordTokenStore.retrieveSuspend(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (!z) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    String str = (String) obj;
                    if (str == null || str.length() == 0) {
                        Timber.Forest.tag(DiscordRpcManager.TAG);
                        ConnectionPool.i(new Object[0]);
                    } else {
                        Timber.Forest.tag(DiscordRpcManager.TAG);
                        ConnectionPool.i(new Object[0]);
                        DiscordRpcManager.INSTANCE.reconnectWithToken(str);
                    }
                    return Unit.INSTANCE;
                case 1:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
                        this.label = true;
                        if (discordRpcManager.refreshAndReconnect(this) == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    } else {
                        if (!z2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 2:
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z3 = this.label;
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlySharedFlow readonlySharedFlow = DiscordRpcManager.gateway.events;
                        DiscordRpcManager$startEventCollection$1$1 discordRpcManager$startEventCollection$1$1 = DiscordRpcManager$startEventCollection$1$1.INSTANCE;
                        this.label = true;
                        if (readonlySharedFlow.$$delegate_0.collect(discordRpcManager$startEventCollection$1$1, this) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    } else {
                        if (!z3) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    return null;
                case 3:
                    boolean z4 = this.label;
                    ResultKt.throwOnFailure(obj);
                    return Boolean.valueOf(z4);
                case 4:
                    boolean z5 = this.label;
                    ResultKt.throwOnFailure(obj);
                    return Boolean.valueOf(z5);
                case 5:
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z6 = this.label;
                    if (!z6) {
                        ResultKt.throwOnFailure(obj);
                        InnerTubeXPlayer innerTubeXPlayer = InnerTubeXPlayer.INSTANCE;
                        this.label = true;
                        obj = innerTubeXPlayer.refreshAfterStreamRejection(this);
                        if (obj == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    } else {
                        if (!z6) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.d(new Object[0]);
                        InnerTubeXPlayer.streamClientFailures.clear();
                    }
                    return Unit.INSTANCE;
                case 6:
                    boolean z7 = this.label;
                    ResultKt.throwOnFailure(obj);
                    return Boolean.valueOf(z7);
                case 7:
                    boolean z8 = this.label;
                    ResultKt.throwOnFailure(obj);
                    return Boolean.valueOf(z8);
                default:
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z9 = this.label;
                    if (!z9) {
                        ResultKt.throwOnFailure(obj);
                        boolean z10 = MusicService.isRunning;
                        CompletableDeferredImpl completableDeferredImpl = MusicService.shutdownDeferred;
                        this.label = true;
                        if (completableDeferredImpl.awaitInternal(this) == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                    } else {
                        if (!z9) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C01441(int i, Continuation continuation, byte b) {
            super(i, continuation);
            this.$r8$classId = b;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.discord.DiscordRpcManager$authorize$4, reason: invalid class name */
    public final class AnonymousClass4 extends SuspendLambda implements Function2 {
        public Object $activity;
        public final /* synthetic */ Object $onComplete;
        public final /* synthetic */ byte $r8$classId;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public byte label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.L$1 = obj;
            this.L$2 = obj2;
            this.L$0 = obj3;
            this.$activity = obj4;
            this.$onComplete = obj5;
        }

        /* JADX WARN: Code restructure failed: missing block: B:107:0x01c2, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00a7, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00cc, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00eb, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x010a, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0129, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0148, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x0168, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x0186, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x01a4, code lost:
        
            if (r9 == r5) goto L108;
         */
        /* JADX WARN: Removed duplicated region for block: B:102:0x01aa  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00f3  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0131  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x016e  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x018c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$component$OriginalLyricsKt$OriginalLyrics$lines$1$1$1(Object obj) throws Throwable {
            String str;
            ArrayList arrayList = (ArrayList) this.L$0;
            String str2 = ((LyricsEntry) this.L$1).text;
            Continuation continuation = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableState mutableState = (MutableState) this.$onComplete;
                    int i = OriginalLyricsKt.$r8$clinit;
                    String str3 = ((Boolean) mutableState.getValue()).booleanValue() ? str2 : (String) this.L$2;
                    boolean zContains = arrayList.contains("Japanese");
                    byte b = 3;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (zContains) {
                        LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                        if (LyricsUtils.isJapanese(str3) && !LyricsUtils.isChinese(str3)) {
                            this.label = (byte) 1;
                            obj = AwaitKt.withContext(Dispatchers.Default, new LyricsUtils.AnonymousClass2(str2, continuation, b), this);
                            break;
                        } else {
                            byte b2 = 2;
                            if (arrayList.contains("Korean")) {
                                LyricsUtils lyricsUtils2 = LyricsUtils.INSTANCE;
                                if (LyricsUtils.isKorean(str3)) {
                                    this.label = (byte) 2;
                                    obj = lyricsUtils2.romanizeKorean(str2, this);
                                    break;
                                } else if (arrayList.contains("Chinese")) {
                                    LyricsUtils lyricsUtils3 = LyricsUtils.INSTANCE;
                                    if (LyricsUtils.isChinese(str3)) {
                                        this.label = (byte) 3;
                                        obj = AwaitKt.withContext(Dispatchers.Default, new LyricsUtils.AnonymousClass2(str2, continuation, b2), this);
                                        break;
                                    } else if (arrayList.contains("Hindi")) {
                                        LyricsUtils lyricsUtils4 = LyricsUtils.INSTANCE;
                                        if (LyricsUtils.isHindi(str3)) {
                                            this.label = (byte) 4;
                                            obj = lyricsUtils4.romanizeHindi(str2, this);
                                            break;
                                        } else if (arrayList.contains("Ukrainian")) {
                                            LyricsUtils lyricsUtils5 = LyricsUtils.INSTANCE;
                                            if (LyricsUtils.isUkrainian(str3)) {
                                                this.label = (byte) 5;
                                                obj = LyricsUtils.romanizeCyrillic(str2, "Ukrainian", this);
                                                break;
                                            } else if (arrayList.contains("Russian")) {
                                                LyricsUtils lyricsUtils6 = LyricsUtils.INSTANCE;
                                                if (LyricsUtils.isRussian(str3)) {
                                                    this.label = (byte) 6;
                                                    obj = LyricsUtils.romanizeCyrillic(str2, "Russian", this);
                                                    break;
                                                } else if (arrayList.contains("Serbian")) {
                                                    LyricsUtils lyricsUtils7 = LyricsUtils.INSTANCE;
                                                    if (LyricsUtils.isSerbian(str3)) {
                                                        this.label = (byte) 7;
                                                        obj = LyricsUtils.romanizeCyrillic(str2, "Serbian", this);
                                                        break;
                                                    } else if (arrayList.contains("Bulgarian")) {
                                                        LyricsUtils lyricsUtils8 = LyricsUtils.INSTANCE;
                                                        if (LyricsUtils.isBulgarian(str3)) {
                                                            this.label = (byte) 8;
                                                            obj = LyricsUtils.romanizeCyrillic(str2, "Bulgarian", this);
                                                            break;
                                                        } else if (arrayList.contains("Belarusian")) {
                                                            LyricsUtils lyricsUtils9 = LyricsUtils.INSTANCE;
                                                            if (LyricsUtils.isBelarusian(str3)) {
                                                                this.label = (byte) 9;
                                                                obj = LyricsUtils.romanizeCyrillic(str2, "Belarusian", this);
                                                                break;
                                                            } else if (arrayList.contains("Kyrgyz")) {
                                                                LyricsUtils lyricsUtils10 = LyricsUtils.INSTANCE;
                                                                if (LyricsUtils.isKyrgyz(str3)) {
                                                                    this.label = (byte) 10;
                                                                    obj = LyricsUtils.romanizeCyrillic(str2, "Kyrgyz", this);
                                                                    break;
                                                                } else {
                                                                    if (arrayList.contains("Macedonian")) {
                                                                        LyricsUtils lyricsUtils11 = LyricsUtils.INSTANCE;
                                                                        if (LyricsUtils.isMacedonian(str3)) {
                                                                            this.label = (byte) 11;
                                                                            obj = LyricsUtils.romanizeCyrillic(str2, "Macedonian", this);
                                                                            break;
                                                                        }
                                                                    }
                                                                    str = "";
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return coroutineSingletons;
                            }
                        }
                    }
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 1:
                case 11:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 7:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 8:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 9:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                case 10:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) ((LyricsEntry) this.$activity).romanizedTextFlow).setValue(str);
                    return Unit.INSTANCE;
                default:
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:100:0x01c0, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x01df, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00e1, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0101, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0121, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0141, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x0161, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0182, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x01a1, code lost:
        
            if (r11 == r7) goto L109;
         */
        /* JADX WARN: Removed duplicated region for block: B:103:0x01c7  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x010a  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x016a  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0189  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x01a8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$component$OriginalLyricsKt$OriginalLyrics$lines$1$3$1(Object obj) throws Throwable {
            String str;
            MutableStateFlow mutableStateFlow = ((LyricsEntry) this.L$0).romanizedTextFlow;
            ArrayList arrayList = (ArrayList) this.$activity;
            String str2 = (String) this.L$1;
            Continuation continuation = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableState mutableState = (MutableState) this.$onComplete;
                    int i = OriginalLyricsKt.$r8$clinit;
                    String str3 = ((Boolean) mutableState.getValue()).booleanValue() ? str2 : (String) this.L$2;
                    str = (String) ((StateFlowImpl) mutableStateFlow).getValue();
                    boolean zContains = arrayList.contains("Japanese");
                    byte b = 3;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (zContains) {
                        LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                        if (LyricsUtils.isJapanese(str3) && !LyricsUtils.isChinese(str3)) {
                            this.label = (byte) 1;
                            obj = AwaitKt.withContext(Dispatchers.Default, new LyricsUtils.AnonymousClass2(str2, continuation, b), this);
                            break;
                        } else {
                            byte b2 = 2;
                            if (arrayList.contains("Korean")) {
                                LyricsUtils lyricsUtils2 = LyricsUtils.INSTANCE;
                                if (LyricsUtils.isKorean(str3)) {
                                    this.label = (byte) 2;
                                    obj = lyricsUtils2.romanizeKorean(str2, this);
                                    break;
                                } else if (arrayList.contains("Chinese")) {
                                    LyricsUtils lyricsUtils3 = LyricsUtils.INSTANCE;
                                    if (LyricsUtils.isChinese(str3)) {
                                        this.label = (byte) 3;
                                        obj = AwaitKt.withContext(Dispatchers.Default, new LyricsUtils.AnonymousClass2(str2, continuation, b2), this);
                                        break;
                                    } else if (arrayList.contains("Hindi")) {
                                        LyricsUtils lyricsUtils4 = LyricsUtils.INSTANCE;
                                        if (LyricsUtils.isHindi(str3)) {
                                            this.label = (byte) 4;
                                            obj = lyricsUtils4.romanizeHindi(str2, this);
                                            break;
                                        } else if (arrayList.contains("Ukrainian")) {
                                            LyricsUtils lyricsUtils5 = LyricsUtils.INSTANCE;
                                            if (LyricsUtils.isUkrainian(str3)) {
                                                this.label = (byte) 5;
                                                obj = LyricsUtils.romanizeCyrillic(str2, "Ukrainian", this);
                                                break;
                                            } else if (arrayList.contains("Russian")) {
                                                LyricsUtils lyricsUtils6 = LyricsUtils.INSTANCE;
                                                if (LyricsUtils.isRussian(str3)) {
                                                    this.label = (byte) 6;
                                                    obj = LyricsUtils.romanizeCyrillic(str2, "Russian", this);
                                                    break;
                                                } else if (arrayList.contains("Serbian")) {
                                                    LyricsUtils lyricsUtils7 = LyricsUtils.INSTANCE;
                                                    if (LyricsUtils.isSerbian(str3)) {
                                                        this.label = (byte) 7;
                                                        obj = LyricsUtils.romanizeCyrillic(str2, "Serbian", this);
                                                        break;
                                                    } else if (arrayList.contains("Bulgarian")) {
                                                        LyricsUtils lyricsUtils8 = LyricsUtils.INSTANCE;
                                                        if (LyricsUtils.isBulgarian(str3)) {
                                                            this.label = (byte) 8;
                                                            obj = LyricsUtils.romanizeCyrillic(str2, "Bulgarian", this);
                                                            break;
                                                        } else if (arrayList.contains("Belarusian")) {
                                                            LyricsUtils lyricsUtils9 = LyricsUtils.INSTANCE;
                                                            if (LyricsUtils.isBelarusian(str3)) {
                                                                this.label = (byte) 9;
                                                                obj = LyricsUtils.romanizeCyrillic(str2, "Belarusian", this);
                                                                break;
                                                            } else if (arrayList.contains("Kyrgyz")) {
                                                                LyricsUtils lyricsUtils10 = LyricsUtils.INSTANCE;
                                                                if (!LyricsUtils.isKyrgyz(str3)) {
                                                                    if (arrayList.contains("Macedonian")) {
                                                                        LyricsUtils lyricsUtils11 = LyricsUtils.INSTANCE;
                                                                        if (LyricsUtils.isMacedonian(str3)) {
                                                                            this.label = (byte) 11;
                                                                            obj = LyricsUtils.romanizeCyrillic(str2, "Macedonian", this);
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    this.label = (byte) 10;
                                                                    obj = LyricsUtils.romanizeCyrillic(str2, "Kyrgyz", this);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 7:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 8:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 9:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 10:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                case 11:
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    ((StateFlowImpl) mutableStateFlow).setValue(str);
                    return Unit.INSTANCE;
                default:
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:63:0x0174, code lost:
        
            if (r0 == r12) goto L64;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: Exception -> 0x001c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x001c, blocks: (B:6:0x0017, B:65:0x0177, B:29:0x00a2, B:32:0x00aa, B:57:0x0149, B:59:0x014f, B:68:0x0193, B:56:0x013a, B:18:0x005d, B:19:0x006e, B:21:0x0074, B:23:0x0085, B:24:0x0089, B:26:0x008d, B:28:0x0092, B:13:0x0036, B:50:0x0109, B:52:0x010d, B:33:0x00b0, B:34:0x00b4, B:36:0x00ba, B:38:0x00cb, B:40:0x00d5, B:45:0x00e4, B:47:0x00e8), top: B:74:0x0011, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x010d A[Catch: Exception -> 0x013a, TRY_LEAVE, TryCatch #1 {Exception -> 0x013a, blocks: (B:13:0x0036, B:50:0x0109, B:52:0x010d, B:33:0x00b0, B:34:0x00b4, B:36:0x00ba, B:38:0x00cb, B:40:0x00d5, B:45:0x00e4, B:47:0x00e8), top: B:75:0x0036, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0149 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:6:0x0017, B:65:0x0177, B:29:0x00a2, B:32:0x00aa, B:57:0x0149, B:59:0x014f, B:68:0x0193, B:56:0x013a, B:18:0x005d, B:19:0x006e, B:21:0x0074, B:23:0x0085, B:24:0x0089, B:26:0x008d, B:28:0x0092, B:13:0x0036, B:50:0x0109, B:52:0x010d, B:33:0x00b0, B:34:0x00b4, B:36:0x00ba, B:38:0x00cb, B:40:0x00d5, B:45:0x00e4, B:47:0x00e8), top: B:74:0x0011, inners: #1 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0105 -> B:50:0x0109). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0138 -> B:54:0x0135). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$ui$screens$equalizer$wizard$WizardViewModel$completeWizard$1(Object obj) throws Throwable {
            Object value;
            Object value2;
            List list;
            Iterator it;
            List list2;
            boolean zHasNext;
            Object value3;
            Object next;
            Object objWithContext;
            Object value4;
            WizardViewModel wizardViewModel = (WizardViewModel) this.$onComplete;
            TextDelegate textDelegate = wizardViewModel.autoEqSearch;
            StateFlowImpl stateFlowImpl = wizardViewModel._state;
            byte b = this.label;
            Unit unit = Unit.INSTANCE;
            byte b2 = 1;
            try {
            } catch (Exception e) {
                do {
                    value = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value, WizardState.copy$default((WizardState) value, null, null, null, null, null, null, false, Fragment$5$$ExternalSyntheticOutline0.m("Failed to save profiles: ", e.getMessage()), 639)));
            }
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                do {
                    value2 = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value2, WizardState.copy$default((WizardState) value2, null, null, null, null, null, null, true, null, 639)));
                WizardState wizardState = (WizardState) stateFlowImpl.getValue();
                List list3 = wizardState.variants;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    if (wizardState.selectedVariantIds.contains(((EQProfileVariant) obj2).id)) {
                        arrayList.add(obj2);
                    }
                }
                DeviceModel deviceModel = wizardState.selectedModel;
                String str = deviceModel != null ? deviceModel.name : "Unknown";
                ArrayList arrayList2 = new ArrayList();
                ArrayList variantsForModel = textDelegate.getVariantsForModel(str);
                list = arrayList2;
                it = arrayList.iterator();
                list2 = variantsForModel;
                zHasNext = it.hasNext();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (!zHasNext) {
                }
                return coroutineSingletons;
            }
            if (b != 1) {
                if (b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                do {
                    value4 = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value4, WizardState.copy$default((WizardState) value4, null, null, null, null, null, null, false, null, 383)));
                return unit;
            }
            EQProfileVariant eQProfileVariant = (EQProfileVariant) this.$activity;
            it = (Iterator) this.L$0;
            list2 = (List) this.L$2;
            list = (List) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            } catch (Exception unused) {
                ConnectionPool connectionPool = Timber.Forest;
                Object[] objArr = {eQProfileVariant.id};
                connectionPool.getClass();
                ConnectionPool.w$1(objArr);
            }
            ParametricEQ parametricEQ = (ParametricEQ) objWithContext;
            if (parametricEQ != null) {
                String str2 = eQProfileVariant.id;
                String str3 = eQProfileVariant.name;
                list.add(new SavedEQProfile(str2, str3, str3, parametricEQ.bands, parametricEQ.preamp, eQProfileVariant.source, eQProfileVariant.rig, 512));
            }
            b2 = 1;
            zHasNext = it.hasNext();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (!zHasNext) {
                eQProfileVariant = (EQProfileVariant) it.next();
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    Entry entry = (Entry) next;
                    if (Intrinsics.areEqual(entry.label, eQProfileVariant.name) && Intrinsics.areEqual(entry.source, eQProfileVariant.source) && Intrinsics.areEqual(entry.rig, eQProfileVariant.rig)) {
                        break;
                    }
                }
                Entry entry2 = (Entry) next;
                if (entry2 != null) {
                    this.L$1 = list;
                    this.L$2 = list2;
                    this.L$0 = it;
                    this.$activity = eQProfileVariant;
                    this.label = b2;
                    textDelegate.getClass();
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new DownloadUtil.AnonymousClass2(textDelegate, entry2, null, (byte) 12), this);
                    if (objWithContext == coroutineSingletons2) {
                    }
                    ParametricEQ parametricEQ2 = (ParametricEQ) objWithContext;
                    if (parametricEQ2 != null) {
                    }
                    b2 = 1;
                    zHasNext = it.hasNext();
                    CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (!zHasNext) {
                        if (list.isEmpty()) {
                            do {
                                value3 = stateFlowImpl.getValue();
                            } while (!stateFlowImpl.compareAndSet(value3, WizardState.copy$default((WizardState) value3, null, null, null, null, null, null, false, "Failed to load any EQ profiles for the selected variants", 639)));
                            return unit;
                        }
                        EQProfileRepository eQProfileRepository = wizardViewModel.eqProfileRepository;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$0 = null;
                        this.$activity = null;
                        this.label = (byte) 2;
                        eQProfileRepository.getClass();
                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                        Object objWithContext2 = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new DownloadUtil.AnonymousClass2(eQProfileRepository, list, null, (byte) 11), this);
                        if (objWithContext2 != coroutineSingletons22) {
                            objWithContext2 = unit;
                        }
                    }
                } else {
                    zHasNext = it.hasNext();
                    CoroutineSingletons coroutineSingletons222 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (!zHasNext) {
                    }
                }
            }
            return coroutineSingletons222;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x009b A[Catch: Exception -> 0x0181, TryCatch #2 {Exception -> 0x0181, blocks: (B:62:0x0134, B:30:0x0095, B:32:0x009b, B:34:0x00b3, B:52:0x00ff, B:54:0x0103, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:60:0x012a, B:61:0x012e, B:37:0x00cc, B:40:0x00d7, B:42:0x00de, B:44:0x00e4, B:46:0x00ef, B:50:0x00f9, B:64:0x013a, B:71:0x0174, B:11:0x002d, B:17:0x0042, B:18:0x004d, B:20:0x0053, B:22:0x005e, B:23:0x0062, B:25:0x006e, B:27:0x007f, B:28:0x0087, B:29:0x008d, B:14:0x0034), top: B:81:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x013a A[Catch: Exception -> 0x0181, TRY_LEAVE, TryCatch #2 {Exception -> 0x0181, blocks: (B:62:0x0134, B:30:0x0095, B:32:0x009b, B:34:0x00b3, B:52:0x00ff, B:54:0x0103, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:60:0x012a, B:61:0x012e, B:37:0x00cc, B:40:0x00d7, B:42:0x00de, B:44:0x00e4, B:46:0x00ef, B:50:0x00f9, B:64:0x013a, B:71:0x0174, B:11:0x002d, B:17:0x0042, B:18:0x004d, B:20:0x0053, B:22:0x005e, B:23:0x0062, B:25:0x006e, B:27:0x007f, B:28:0x0087, B:29:0x008d, B:14:0x0034), top: B:81:0x000c }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x012e -> B:62:0x0134). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0170 -> B:69:0x0171). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Object invokeSuspend$com$metrolist$music$utils$SyncUtils$executeCleanupDuplicatePlaylists$2(Object obj) {
            Iterator it;
            Object next;
            SyncUtils syncUtils = (SyncUtils) this.$onComplete;
            byte b = this.label;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            try {
            } catch (Exception unused) {
                Timber.Forest.getClass();
                ConnectionPool.e$1(new Object[0]);
            }
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                MusicDatabase musicDatabase = syncUtils.database;
                this.label = (byte) 1;
                obj = musicDatabase.$$delegate_0.playlistEntitiesByNameAsc(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (b != 1) {
                    if (b != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    PlaylistEntity playlistEntity = (PlaylistEntity) this.$activity;
                    Iterator it2 = (Iterator) this.L$0;
                    SyncUtils syncUtils2 = (SyncUtils) this.L$2;
                    Iterator it3 = (Iterator) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Exception unused2) {
                        ConnectionPool connectionPool = Timber.Forest;
                        String str = playlistEntity.id;
                        connectionPool.getClass();
                        ConnectionPool.e$1(new Object[0]);
                    }
                    it = it3;
                    if (it2.hasNext()) {
                        PlaylistEntity playlistEntity2 = (PlaylistEntity) it2.next();
                        try {
                        } catch (Exception unused3) {
                            it3 = it;
                            ConnectionPool connectionPool2 = Timber.Forest;
                            String str2 = playlistEntity2.id;
                            connectionPool2.getClass();
                            ConnectionPool.e$1(new Object[0]);
                        }
                        ConnectionPool connectionPool3 = Timber.Forest;
                        String str3 = playlistEntity2.name;
                        connectionPool3.getClass();
                        ConnectionPool.d(new Object[0]);
                        syncUtils2.database.clearPlaylist(playlistEntity2.id);
                        MusicDatabase musicDatabase2 = syncUtils2.database;
                        musicDatabase2.getClass();
                        musicDatabase2.$$delegate_0.delete(playlistEntity2);
                        this.L$1 = it;
                        this.L$2 = syncUtils2;
                        this.L$0 = it2;
                        this.$activity = playlistEntity2;
                        this.label = (byte) 2;
                        if (AwaitKt.delay(50L, this) != coroutineSingletons) {
                            it3 = it;
                            it = it3;
                            if (it2.hasNext()) {
                            }
                        }
                        return coroutineSingletons;
                    }
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        List list = (List) entry.getValue();
                        if (list.size() > 1) {
                            ConnectionPool connectionPool4 = Timber.Forest;
                            list.size();
                            connectionPool4.getClass();
                            ConnectionPool.w(new Object[0]);
                            Iterator it4 = list.iterator();
                            if (it4.hasNext()) {
                                next = it4.next();
                                if (it4.hasNext()) {
                                    Integer num = ((PlaylistEntity) next).remoteSongCount;
                                    int iIntValue = num != null ? num.intValue() : 0;
                                    do {
                                        Object next2 = it4.next();
                                        Integer num2 = ((PlaylistEntity) next2).remoteSongCount;
                                        int iIntValue2 = num2 != null ? num2.intValue() : 0;
                                        if (iIntValue < iIntValue2) {
                                            next = next2;
                                            iIntValue = iIntValue2;
                                        }
                                    } while (it4.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            PlaylistEntity playlistEntity3 = (PlaylistEntity) next;
                            if (playlistEntity3 == null) {
                                playlistEntity3 = (PlaylistEntity) CollectionsKt.first(list);
                            }
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list) {
                                if (!Intrinsics.areEqual(((PlaylistEntity) obj2).id, playlistEntity3.id)) {
                                    arrayList.add(obj2);
                                }
                            }
                            syncUtils2 = syncUtils;
                            it2 = arrayList.iterator();
                            if (it2.hasNext()) {
                            }
                            while (it.hasNext()) {
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : (List) obj) {
                if (((PlaylistEntity) obj3).browseId != null) {
                    arrayList2.add(obj3);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList2.get(i);
                i++;
                String str4 = ((PlaylistEntity) obj4).browseId;
                Object arrayList3 = linkedHashMap.get(str4);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(str4, arrayList3);
                }
                ((List) arrayList3).add(obj4);
            }
            it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
            }
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:20:0x004c
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007a A[PHI: r2 r14
          0x007a: PHI (r2v10 java.lang.Object) = (r2v27 java.lang.Object), (r2v28 java.lang.Object) binds: [B:26:0x0077, B:23:0x0052] A[DONT_GENERATE, DONT_INLINE]
          0x007a: PHI (r14v7 java.lang.Object) = (r14v16 java.lang.Object), (r14v0 java.lang.Object) binds: [B:26:0x0077, B:23:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0119  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00db -> B:25:0x0067). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00ed -> B:57:0x00f3). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final java.lang.Object invokeSuspend$com$metrolist$music$utils$SyncUtils$startProcessingQueue$1(java.lang.Object r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.metrolist.music.discord.DiscordRpcManager.AnonymousClass4.invokeSuspend$com$metrolist$music$utils$SyncUtils$startProcessingQueue$1(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$onComplete;
            switch (b) {
                case 0:
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$activity, obj2, continuation, (byte) 0);
                    anonymousClass4.L$0 = obj;
                    return anonymousClass4;
                case 1:
                    return new AnonymousClass4((SeekableTransitionState) this.$activity, this.L$0, (Transition) obj2, continuation);
                case 2:
                    AnonymousClass4 anonymousClass42 = new AnonymousClass4((Function0) obj2, continuation, (byte) 2);
                    anonymousClass42.$activity = obj;
                    return anonymousClass42;
                case 3:
                    AnonymousClass4 anonymousClass43 = new AnonymousClass4(this.$activity, obj2, continuation, (byte) 3);
                    anonymousClass43.L$2 = obj;
                    return anonymousClass43;
                case 4:
                    AnonymousClass4 anonymousClass44 = new AnonymousClass4((InnerTubeExtractor) this.L$2, (List) this.$activity, (String) obj2, continuation);
                    anonymousClass44.L$0 = obj;
                    return anonymousClass44;
                case 5:
                    return new AnonymousClass4((LyricsEntry) this.L$1, (String) this.L$2, (ArrayList) this.L$0, (LyricsEntry) this.$activity, (MutableState) obj2, continuation, (byte) 5);
                case 6:
                    return new AnonymousClass4((String) this.L$1, (String) this.L$2, (LyricsEntry) this.L$0, (ArrayList) this.$activity, (MutableState) obj2, continuation, (byte) 6);
                case 7:
                    return new AnonymousClass4((CompletableDeferredImpl) this.L$0, (CompletableDeferredImpl) this.$activity, (CompletableDeferredImpl) obj2, continuation);
                case 8:
                    return new AnonymousClass4((BrowseEndpoint) this.L$1, (PlayerConnection) this.L$2, (String) this.L$0, (ArtistPage) this.$activity, (ArtistSection) obj2, continuation, (byte) 8);
                case 9:
                    return new AnonymousClass4((WizardViewModel) obj2, continuation, (byte) 9);
                case 10:
                    return new AnonymousClass4((SyncUtils) obj2, continuation, (byte) 10);
                case 11:
                    return new AnonymousClass4((SyncUtils) obj2, continuation, (byte) 11);
                default:
                    return new AnonymousClass4((ArtistItemsViewModel) obj2, continuation, (byte) 12);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 2:
                    ((AnonymousClass4) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
            }
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
            */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x03ce -> B:180:0x03b5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:188:0x03e1 -> B:180:0x03b5). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 2048
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.metrolist.music.discord.DiscordRpcManager.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(InnerTubeExtractor innerTubeExtractor, List list, String str, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 4;
            this.L$2 = innerTubeExtractor;
            this.$activity = list;
            this.$onComplete = str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(SeekableTransitionState seekableTransitionState, Object obj, Transition transition, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 1;
            this.$activity = seekableTransitionState;
            this.L$0 = obj;
            this.$onComplete = transition;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass4(Object obj, Object obj2, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$activity = obj;
            this.$onComplete = obj2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass4(Object obj, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$onComplete = obj;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(CompletableDeferredImpl completableDeferredImpl, CompletableDeferredImpl completableDeferredImpl2, CompletableDeferredImpl completableDeferredImpl3, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 7;
            this.L$0 = completableDeferredImpl;
            this.$activity = completableDeferredImpl2;
            this.$onComplete = completableDeferredImpl3;
        }
    }
}
