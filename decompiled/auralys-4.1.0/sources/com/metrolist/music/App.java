package com.metrolist.music;

import android.app.ActivityManager;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import androidx.activity.BackEventCompat;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.Recomposer$join$2;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.platform.AndroidFontResourceLoader;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda6;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.PopupLayout;
import androidx.datastore.core.Data;
import androidx.datastore.core.DataStoreImpl;
import androidx.datastore.core.Message$Update;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.media3.common.MediaItem;
import androidx.media3.session.LibraryResult;
import androidx.room.RoomDatabase;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.room.coroutines.PassthroughConnection;
import androidx.room.coroutines.PooledConnectionImpl;
import androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1;
import coil3.Extras;
import coil3.ImageLoader$Builder;
import coil3.RealImageLoader;
import coil3.SingletonImageLoader;
import coil3.decode.DataSource;
import coil3.decode.ImageSource;
import coil3.disk.RealDiskCache;
import coil3.fetch.SourceFetchResult;
import coil3.network.NetworkFetcher;
import coil3.network.NetworkResponse;
import coil3.network.SourceResponseBody;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import coil3.transition.Transition;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.dokar.quickjs.QuickJs;
import com.dokar.quickjs.QuickJs$$ExternalSyntheticLambda1;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.ArtistConjunctions;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.cipher.QuickJsEngine;
import com.metrolist.innertubex.extraction.PlayerClientDirector;
import com.metrolist.innertubex.models.YouTubeLocale;
import com.metrolist.kugou.KuGou;
import com.metrolist.lastfm.LastFM;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.DatabaseDao$songs$$inlined$map$1;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.discord.DiscordGateway;
import com.metrolist.music.extensions.CoroutineExtKt;
import com.metrolist.music.extensions.StringExtKt;
import com.metrolist.music.listentogether.ListenTogetherClient;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.models.PersistPlayerState;
import com.metrolist.music.playback.MediaLibrarySessionCallback;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.playback.MusicService$handleAlarmTrigger$2;
import com.metrolist.music.playback.alarm.MusicAlarmStore;
import com.metrolist.music.recognition.RecognitionForegroundService;
import com.metrolist.music.recognition.RecognitionForegroundService$loadBitmap$2;
import com.metrolist.music.ui.component.BottomSheetMenuKt;
import com.metrolist.music.ui.component.BottomSheetState;
import com.metrolist.music.utils.ArtistNameAliases;
import com.metrolist.music.utils.CrashHandler;
import com.metrolist.music.utils.InnerTubeXPlayer;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$special$$inlined$map$1;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.HomeViewModel$2$1;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.NonceKt$$ExternalSyntheticLambda0;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.File;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.InitializedLazyImpl;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.HexFormatKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcherImpl;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.ByteString;
import okio.FileSystem;
import okio.JvmSystemFileSystem;
import okio.Path;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class App extends Hilt_App implements SingletonImageLoader.Factory {
    public static final Companion Companion = new Companion();
    public CoroutineScope applicationScope;
    public volatile Integer cachedCoilCacheSize;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Companion {
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
        
            if (kotlinx.coroutines.AwaitKt.withContext(r6, r7, r0) == r5) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object forgetAccount(Context context, Continuation continuation) throws IOException {
            App$Companion$forgetAccount$1 app$Companion$forgetAccount$1;
            if (continuation instanceof App$Companion$forgetAccount$1) {
                app$Companion$forgetAccount$1 = (App$Companion$forgetAccount$1) continuation;
                int i = app$Companion$forgetAccount$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    app$Companion$forgetAccount$1.label = i - Integer.MIN_VALUE;
                } else {
                    app$Companion$forgetAccount$1 = new App$Companion$forgetAccount$1(this, continuation);
                }
            }
            Object objSafeDataStoreEdit = app$Companion$forgetAccount$1.result;
            int i2 = app$Companion$forgetAccount$1.label;
            byte b = 2;
            Continuation continuation2 = null;
            byte b2 = 0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objSafeDataStoreEdit);
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
                ConnectionPool.d(new Object[0]);
                Recomposer$join$2 recomposer$join$2 = new Recomposer$join$2(b, continuation2, b);
                app$Companion$forgetAccount$1.label = 1;
                objSafeDataStoreEdit = UtilsKt.safeDataStoreEdit(context, recomposer$join$2, app$Companion$forgetAccount$1);
                if (objSafeDataStoreEdit != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(objSafeDataStoreEdit);
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objSafeDataStoreEdit);
            if (((Boolean) objSafeDataStoreEdit).booleanValue()) {
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
            } else {
                Timber.Forest.getClass();
                ConnectionPool.e(new Object[0]);
            }
            ConnectionPool.d(new Object[0]);
            YouTube youTube = YouTube.INSTANCE;
            YouTube.setCookie(null);
            YouTube.setVisitorData(null);
            YouTube.setDataSyncId(null);
            YouTube.setAuthUser("0");
            ConnectionPool.d(new Object[0]);
            ConnectionPool.d(new Object[0]);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
            App$Companion$forgetAccount$2 app$Companion$forgetAccount$2 = new App$Companion$forgetAccount$2(b, continuation2, b2);
            app$Companion$forgetAccount$1.label = 2;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.App$initializeSettings$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public MutablePreferences L$0;
        public Exception L$6;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Companion companion = App.Companion;
            return App.this.initializeSettings(this);
        }
    }

    public final CoroutineScope getApplicationScope() {
        CoroutineScope coroutineScope = this.applicationScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationScope");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x024e A[EDGE_INSN: B:124:0x024e->B:115:0x024e BREAK  A[LOOP:0: B:111:0x022a->B:126:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object initializeSettings(ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        MutablePreferences mutablePreferences;
        String str;
        MutablePreferences mutablePreferences2;
        Exception exc;
        Object failure;
        boolean zBooleanValue;
        InnerTube innerTube;
        InnerTube.SessionSnapshot sessionSnapshot;
        InnerTube.SessionSnapshot sessionSnapshotCopy$default;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object objFirst = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            Flow data = UtilsKt.getDataStore(this).getData();
            anonymousClass1.label = 1;
            objFirst = StateFlowKt.first(data, anonymousClass1);
            if (objFirst != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            exc = anonymousClass1.L$6;
            mutablePreferences2 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(objFirst);
            UtilsKt.reportException(exc);
            mutablePreferences = mutablePreferences2;
            YouTube youTube = YouTube.INSTANCE;
            Boolean bool = (Boolean) mutablePreferences.get(PreferenceKeysKt.UseLoginForBrowse);
            zBooleanValue = bool != null ? bool.booleanValue() : true;
            innerTube = YouTube.innerTube.innerTubeX;
            do {
                sessionSnapshot = (InnerTube.SessionSnapshot) innerTube.session.get();
                sessionSnapshotCopy$default = InnerTube.SessionSnapshot.copy$default(sessionSnapshot, null, null, null, null, null, null, zBooleanValue, false, 0L, 447);
                if (!sessionSnapshotCopy$default.equals(sessionSnapshot)) {
                    break;
                }
            } while (!innerTube.publishSession(sessionSnapshot, sessionSnapshotCopy$default));
            NotificationChannel notificationChannel = new NotificationChannel("updates", getString(R.string.update_channel_name), 3);
            notificationChannel.setDescription(getString(R.string.update_channel_desc));
            ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objFirst);
        mutablePreferences = (MutablePreferences) objFirst;
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        int i3 = ArtistConjunctions.$r8$clinit;
        List listListOf = CollectionsKt__IterablesKt.listOf(new Integer(R.string.and));
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            try {
                failure = getString(((Number) it.next()).intValue());
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            String str2 = (String) failure;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        YouTube youTube2 = YouTube.INSTANCE;
        String country = (String) mutablePreferences.get(PreferenceKeysKt.ContentCountryKey);
        if (country == null) {
            country = locale.getCountry();
            if (!PreferenceKeysKt.CountryCodeToName.containsKey(country)) {
                country = null;
            }
            if (country == null) {
                country = "US";
            }
            str = (String) mutablePreferences.get(PreferenceKeysKt.ContentLanguageKey);
            if (str == null) {
                String language2 = locale.getLanguage();
                Map map = PreferenceKeysKt.LanguageCodeToName;
                str = map.containsKey(language2) ? language2 : null;
                if (str == null) {
                    str = map.containsKey(language) ? language : null;
                    if (str == null) {
                        str = "en";
                    }
                }
                YouTubeLocale youTubeLocale = new YouTubeLocale(country, str);
                com.metrolist.innertube.InnerTube innerTube2 = YouTube.innerTube;
                innerTube2.getClass();
                innerTube2.innerTubeX.setLocale(youTubeLocale);
                if (Intrinsics.areEqual(language, "zh-TW")) {
                    KuGou kuGou = KuGou.INSTANCE;
                }
                LastFM lastFM = LastFM.INSTANCE;
                LastFM.API_KEY = "";
                LastFM.SECRET = "";
                if (Intrinsics.areEqual(mutablePreferences.get(PreferenceKeysKt.ProxyEnabledKey), Boolean.TRUE)) {
                    final String str3 = (String) mutablePreferences.get(PreferenceKeysKt.ProxyUsernameKey);
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = (String) mutablePreferences.get(PreferenceKeysKt.ProxyPasswordKey);
                    final String str5 = str4 != null ? str4 : "";
                    String str6 = (String) mutablePreferences.get(PreferenceKeysKt.ProxyTypeKey);
                    Proxy.Type typeValueOf = Proxy.Type.HTTP;
                    if (str6 != null) {
                        try {
                            typeValueOf = Proxy.Type.valueOf(str6);
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    if (str3.length() > 0 || str5.length() > 0) {
                        if (typeValueOf == Proxy.Type.HTTP) {
                            YouTube youTube3 = YouTube.INSTANCE;
                            Charset charset = Charsets.ISO_8859_1;
                            charset.getClass();
                            byte[] bytes = (str3 + ':' + str5).getBytes(charset);
                            bytes.getClass();
                            String strConcat = "Basic ".concat(new ByteString(bytes).base64());
                            com.metrolist.innertube.InnerTube innerTube3 = YouTube.innerTube;
                            if (!Intrinsics.areEqual(innerTube3.configuredProxyAuth, strConcat)) {
                                innerTube3.configuredProxyAuth = strConcat;
                                if (innerTube3.configuredProxy != null) {
                                    innerTube3.recreateTransport();
                                }
                            }
                        } else {
                            Authenticator.setDefault(new Authenticator() { // from class: com.metrolist.music.App.initializeSettings.10
                                @Override // java.net.Authenticator
                                public final PasswordAuthentication getPasswordAuthentication() {
                                    char[] charArray = str5.toCharArray();
                                    charArray.getClass();
                                    return new PasswordAuthentication(str3, charArray);
                                }
                            });
                        }
                    }
                    try {
                        String str7 = (String) mutablePreferences.get(PreferenceKeysKt.ProxyUrlKey);
                        if (str7 != null) {
                            YouTube youTube4 = YouTube.INSTANCE;
                            Regex regex = StringExtKt.combiningDiacriticalMarksRegex;
                            List listSplit$default = StringsKt.split$default(str7, new String[]{ServerSentEventKt.COLON}, 0, 6);
                            InetSocketAddress inetSocketAddressCreateUnresolved = InetSocketAddress.createUnresolved((String) listSplit$default.get(0), Integer.parseInt((String) listSplit$default.get(1)));
                            inetSocketAddressCreateUnresolved.getClass();
                            Proxy proxy = new Proxy(typeValueOf, inetSocketAddressCreateUnresolved);
                            com.metrolist.innertube.InnerTube innerTube4 = YouTube.innerTube;
                            if (!Intrinsics.areEqual(innerTube4.configuredProxy, proxy)) {
                                innerTube4.configuredProxy = proxy;
                                innerTube4.recreateTransport();
                            }
                        }
                    } catch (Exception e) {
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                        SyncUtils.AnonymousClass3 anonymousClass3 = new SyncUtils.AnonymousClass3(this, continuation, (byte) 9);
                        anonymousClass1.L$0 = mutablePreferences;
                        anonymousClass1.L$6 = e;
                        anonymousClass1.label = 2;
                        if (AwaitKt.withContext(handlerContext, anonymousClass3, anonymousClass1) != coroutineSingletons) {
                            mutablePreferences2 = mutablePreferences;
                            exc = e;
                        }
                    }
                }
            } else {
                if (str.equals("SYSTEM_DEFAULT")) {
                    str = null;
                }
                if (str == null) {
                }
                YouTubeLocale youTubeLocale2 = new YouTubeLocale(country, str);
                com.metrolist.innertube.InnerTube innerTube22 = YouTube.innerTube;
                innerTube22.getClass();
                innerTube22.innerTubeX.setLocale(youTubeLocale2);
                if (Intrinsics.areEqual(language, "zh-TW")) {
                }
                LastFM lastFM2 = LastFM.INSTANCE;
                LastFM.API_KEY = "";
                LastFM.SECRET = "";
                if (Intrinsics.areEqual(mutablePreferences.get(PreferenceKeysKt.ProxyEnabledKey), Boolean.TRUE)) {
                }
            }
        } else {
            if (country.equals("SYSTEM_DEFAULT")) {
                country = null;
            }
            if (country == null) {
            }
            str = (String) mutablePreferences.get(PreferenceKeysKt.ContentLanguageKey);
            if (str == null) {
            }
        }
        YouTube youTube5 = YouTube.INSTANCE;
        Boolean bool2 = (Boolean) mutablePreferences.get(PreferenceKeysKt.UseLoginForBrowse);
        zBooleanValue = bool2 != null ? bool2.booleanValue() : true;
        innerTube = YouTube.innerTube.innerTubeX;
        do {
            sessionSnapshot = (InnerTube.SessionSnapshot) innerTube.session.get();
            sessionSnapshotCopy$default = InnerTube.SessionSnapshot.copy$default(sessionSnapshot, null, null, null, null, null, null, zBooleanValue, false, 0L, 447);
            if (!sessionSnapshotCopy$default.equals(sessionSnapshot)) {
            }
        } while (!innerTube.publishSession(sessionSnapshot, sessionSnapshotCopy$default));
        NotificationChannel notificationChannel2 = new NotificationChannel("updates", getString(R.string.update_channel_name), 3);
        notificationChannel2.setDescription(getString(R.string.update_channel_desc));
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel2);
        return Unit.INSTANCE;
    }

    @Override // coil3.SingletonImageLoader.Factory
    public final RealImageLoader newImageLoader(Context context) {
        context.getClass();
        Integer num = this.cachedCoilCacheSize;
        int iIntValue = num != null ? num.intValue() : ((Number) AwaitKt.runBlockingK(EmptyCoroutineContext.INSTANCE, new App$observeSettingsChanges$1(this, null, 1 == true ? 1 : 0))).intValue();
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder(this);
        Extras.Key key = ImageRequestsKt.transformationsKey;
        Extras.Key key2 = ImageRequests_androidKt.transitionFactoryKey;
        ((Extras.Builder) imageLoader$Builder.extras).set(ImageRequests_androidKt.transitionFactoryKey, Transition.Factory.NONE);
        byte b = 0;
        ((Extras.Builder) imageLoader$Builder.extras).set(ImageRequests_androidKt.allowHardwareKey, Boolean.valueOf(Build.VERSION.SDK_INT >= 28));
        imageLoader$Builder.memoryCacheLazy = new SynchronizedLazyImpl(new App$$ExternalSyntheticLambda0(context, b));
        if (iIntValue == 0) {
            imageLoader$Builder.defaults = ImageRequest.Defaults.copy$default((ImageRequest.Defaults) imageLoader$Builder.defaults, null, 16351);
        } else {
            JvmSystemFileSystem jvmSystemFileSystem = FileSystem.SYSTEM;
            File cacheDir = getCacheDir();
            cacheDir.getClass();
            File fileResolve = FilesKt.resolve(cacheDir, "coil");
            String str = Path.DIRECTORY_SEPARATOR;
            Path path = Path.Companion.get$default(fileResolve);
            long j = iIntValue * 1024 * 1024;
            if (j <= 0) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("size must be > 0.");
                return null;
            }
            imageLoader$Builder.diskCacheLazy = new InitializedLazyImpl(new RealDiskCache(j, jvmSystemFileSystem, path));
            imageLoader$Builder.defaults = ImageRequest.Defaults.copy$default((ImageRequest.Defaults) imageLoader$Builder.defaults, null, 16319);
        }
        return imageLoader$Builder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    @Override // com.metrolist.music.Hilt_App, android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate() {
        Object failure;
        String processName;
        Object next;
        super.onCreate();
        byte b = 0;
        Continuation continuation = null;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            try {
                failure = StringsKt.substringBefore$default(FilesKt.readText$default(new File("/proc/self/cmdline")), (char) 0);
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            processName = (String) failure;
            if (processName == null) {
                Object systemService = getSystemService("activity");
                systemService.getClass();
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    Iterator<T> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (((ActivityManager.RunningAppProcessInfo) next).pid == Process.myPid()) {
                                break;
                            }
                        }
                    }
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                    processName = runningAppProcessInfo != null ? runningAppProcessInfo.processName : null;
                }
            } else {
                if (StringsKt.isBlank(processName)) {
                    processName = null;
                }
                if (processName == null) {
                }
            }
        }
        if (Intrinsics.areEqual(processName, getPackageName())) {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            Thread.setDefaultUncaughtExceptionHandler(new CrashHandler(applicationContext));
            Timber.Forest.getClass();
            ConnectionPool.d(new Object[0]);
            ArtistNameAliases.INSTANCE.initialize(this);
            try {
                File file = new File(getFilesDir(), "datastore");
                if (!file.isDirectory() && !file.mkdirs()) {
                    file.getPath();
                    ConnectionPool.w(new Object[0]);
                }
            } catch (Exception unused) {
                Timber.Forest.getClass();
                ConnectionPool.e$1(new Object[0]);
            }
            synchronized (InnerTubeXPlayer.INSTANCE) {
                if (InnerTubeXPlayer.applicationContext == null) {
                    InnerTubeXPlayer.applicationContext = getApplicationContext();
                }
            }
            CoroutineScope applicationScope = getApplicationScope();
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            AwaitKt.launch$default(applicationScope, DefaultIoScheduler.INSTANCE, null, new C01391(this, continuation, b), 2);
            AwaitKt.launch$default(getApplicationScope(), null, null, new C01391(this, null), 3);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.App$onCreate$1, reason: invalid class name and case insensitive filesystem */
    public final class C01391 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public Object L$0;
        public boolean label;
        public /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C01391(byte b, Object obj, Object obj2, Continuation continuation, boolean z) {
            super(2, continuation);
            this.$r8$classId = b;
            this.label = z;
            this.L$0 = obj;
            this.this$0 = obj2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new C01391(this.this$0, continuation, (byte) 0);
                case 1:
                    C01391 c01391 = new C01391(this.this$0, continuation, (byte) 1);
                    c01391.L$0 = obj;
                    return c01391;
                case 2:
                    return new C01391((Function2) this.L$0, (Data) this.this$0, continuation, (byte) 2);
                case 3:
                    C01391 c013912 = new C01391(this.this$0, continuation, (byte) 3);
                    c013912.L$0 = obj;
                    return c013912;
                case 4:
                    C01391 c013913 = new C01391(this.this$0, continuation, (byte) 4);
                    c013913.L$0 = obj;
                    return c013913;
                case 5:
                    return new C01391((TriggerBasedInvalidationTracker) this.L$0, (Function0) this.this$0, continuation, (byte) 5);
                case 6:
                    return new C01391((Function2) this.L$0, (PooledConnectionImpl) this.this$0, continuation, (byte) 6);
                case 7:
                    return new C01391((Function2) this.L$0, (Ref$ObjectRef) this.this$0, continuation, (byte) 7);
                case 8:
                    return new C01391((Function2) this.L$0, (PassthroughConnection) this.this$0, continuation, (byte) 8);
                case 9:
                    return new C01391((RoomDatabase) this.L$0, continuation, (Function1) this.this$0);
                case 10:
                    C01391 c013914 = new C01391(this.this$0, continuation, (byte) 10);
                    c013914.L$0 = obj;
                    return c013914;
                case 11:
                    C01391 c013915 = new C01391(this.this$0, continuation, (byte) 11);
                    c013915.L$0 = obj;
                    return c013915;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    return new C01391(this.this$0, continuation, (byte) 12);
                case 13:
                    return new C01391((Function2) this.L$0, (QuickJsEngine.Runtime) this.this$0, continuation, (byte) 13);
                case 14:
                    return new C01391((PlayerClientDirector) this.L$0, (InnerTube.SessionSnapshot) this.this$0, continuation, (byte) 14);
                case 15:
                    C01391 c013916 = new C01391((App) this.L$0, continuation);
                    c013916.this$0 = obj;
                    return c013916;
                case 16:
                    return new C01391((DiscordGateway) this.L$0, (String) this.this$0, continuation, (byte) 16);
                case 17:
                    return new C01391((ListenTogetherClient) this.L$0, (String) this.this$0, continuation, (byte) 17);
                case 18:
                    return new C01391((MediaLibrarySessionCallback) this.L$0, (String) this.this$0, continuation, (byte) 18);
                case 19:
                    return new C01391((MusicService) this.L$0, (Ref$BooleanRef) this.this$0, continuation, (byte) 19);
                case 20:
                    return new C01391((MusicService) this.L$0, (PersistPlayerState) this.this$0, continuation, (byte) 20);
                case 21:
                    return new C01391((MusicService) this.L$0, (MediaMetadata) this.this$0, continuation, (byte) 21);
                case 22:
                    return new C01391((MusicService) this.L$0, (MediaItem) this.this$0, continuation, (byte) 22);
                case 23:
                    return new C01391((Context) this.L$0, (ArrayList) this.this$0, continuation, (byte) 23);
                case 24:
                    return new C01391((RecognitionForegroundService) this.L$0, (String) this.this$0, continuation, (byte) 24);
                case 25:
                    C01391 c013917 = new C01391(this.this$0, continuation, (byte) 25);
                    c013917.L$0 = obj;
                    return c013917;
                case 26:
                    return new C01391((byte) 26, (ComposableLambdaImpl) this.L$0, (MutableState) this.this$0, continuation, this.label);
                case 27:
                    return new C01391((MutableState) this.L$0, (ParcelableSnapshotMutableFloatState) this.this$0, continuation, (byte) 27);
                case 28:
                    return new C01391((byte) 28, (FocusRequester) this.L$0, (SoftwareKeyboardController) this.this$0, continuation, this.label);
                default:
                    return new C01391((Playlist) this.L$0, (String) this.this$0, continuation, (byte) 29);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 1:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 2:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 3:
                    return ((C01391) create((Message$Update) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 4:
                    return ((C01391) create((PooledConnectionImpl.TransactionImpl) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 5:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 6:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 7:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 8:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 9:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 10:
                    return ((C01391) create((NetworkResponse) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 11:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 13:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 14:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 15:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 16:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 17:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 18:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 19:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 20:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 21:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 22:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 23:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 24:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 25:
                    return ((C01391) create((Flow) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 26:
                    ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    return unit;
                case 27:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 28:
                    ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    return unit;
                default:
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:341:0x06cb  */
        /* JADX WARN: Removed duplicated region for block: B:349:0x06ff  */
        /* JADX WARN: Removed duplicated region for block: B:355:0x0718  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:344:0x06ee -> B:346:0x06f2). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objFirst;
            App app;
            CoroutineScope coroutineScope;
            Object objNotifyInvalidation;
            Object imageSource;
            ExecutorCoroutineDispatcherImpl executorCoroutineDispatcherImpl;
            Object objWithContext;
            ExecutorCoroutineDispatcherImpl executorCoroutineDispatcherImpl2;
            Throwable th;
            Object objFirst2;
            Object obj2;
            byte b = 8;
            byte b2 = 3;
            byte b3 = 10;
            byte b4 = 2;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Continuation continuation = null;
            switch (this.$r8$classId) {
                case 0:
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        App app2 = (App) this.this$0;
                        DatabaseDao$songs$$inlined$map$1 databaseDao$songs$$inlined$map$1 = new DatabaseDao$songs$$inlined$map$1(UtilsKt.getDataStore(app2).getData(), b);
                        this.L$0 = app2;
                        this.label = true;
                        objFirst = StateFlowKt.first(databaseDao$songs$$inlined$map$1, this);
                        if (objFirst == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        app = app2;
                    } else {
                        if (!z) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        app = (App) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objFirst = obj;
                    }
                    app.cachedCoilCacheSize = (Integer) objFirst;
                    return Unit.INSTANCE;
                case 1:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        coroutineScope = (CoroutineScope) this.L$0;
                        if (AwaitKt.isActive(coroutineScope)) {
                        }
                    } else {
                        if (!z2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        coroutineScope = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        PopupLayout popupLayout = (PopupLayout) this.this$0;
                        int[] iArr = popupLayout.locationOnScreen;
                        if (popupLayout.isAttachedToWindow()) {
                            int i2 = iArr[0];
                            int i3 = iArr[1];
                            popupLayout.composeView.getLocationOnScreen(iArr);
                            if (i2 != iArr[0] || i3 != iArr[1]) {
                                popupLayout.updateParentBounds$ui();
                            }
                        }
                        if (AwaitKt.isActive(coroutineScope)) {
                            SaversKt$$ExternalSyntheticLambda6 saversKt$$ExternalSyntheticLambda6 = new SaversKt$$ExternalSyntheticLambda6((byte) 26);
                            this.L$0 = coroutineScope;
                            this.label = true;
                            if (getContext().get(AndroidFontResourceLoader.$$INSTANCE) != null) {
                                PathKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                            if (Stack.getMonotonicFrameClock(getContext()).withFrameNanos(saversKt$$ExternalSyntheticLambda6, this) == coroutineSingletons2) {
                                return coroutineSingletons2;
                            }
                            PopupLayout popupLayout2 = (PopupLayout) this.this$0;
                            int[] iArr2 = popupLayout2.locationOnScreen;
                            if (popupLayout2.isAttachedToWindow()) {
                            }
                            if (AwaitKt.isActive(coroutineScope)) {
                                return Unit.INSTANCE;
                            }
                        }
                    }
                    break;
                case 2:
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z3 = this.label;
                    if (z3) {
                        if (z3) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = (Function2) this.L$0;
                    Object obj3 = ((Data) this.this$0).value;
                    this.label = true;
                    Object objInvoke = function2.invoke(obj3, this);
                    return objInvoke == coroutineSingletons3 ? coroutineSingletons3 : objInvoke;
                case 3:
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z4 = this.label;
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        Message$Update message$Update = (Message$Update) this.L$0;
                        DataStoreImpl dataStoreImpl = (DataStoreImpl) this.this$0;
                        this.label = true;
                        if (dataStoreImpl.handleUpdate(message$Update, this) == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    } else {
                        if (!z4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 4:
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z5 = this.label;
                    if (z5) {
                        if (z5) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    PooledConnectionImpl.TransactionImpl transactionImpl = (PooledConnectionImpl.TransactionImpl) this.L$0;
                    TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) this.this$0;
                    this.label = true;
                    Object objCheckInvalidatedTables = triggerBasedInvalidationTracker.checkInvalidatedTables(transactionImpl, this);
                    return objCheckInvalidatedTables == coroutineSingletons5 ? coroutineSingletons5 : objCheckInvalidatedTables;
                case 5:
                    Function0 function0 = (Function0) this.this$0;
                    CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z6 = this.label;
                    try {
                        if (!z6) {
                            ResultKt.throwOnFailure(obj);
                            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker2 = (TriggerBasedInvalidationTracker) this.L$0;
                            this.label = true;
                            objNotifyInvalidation = triggerBasedInvalidationTracker2.notifyInvalidation(this);
                            if (objNotifyInvalidation == coroutineSingletons6) {
                                return coroutineSingletons6;
                            }
                        } else {
                            if (!z6) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            objNotifyInvalidation = obj;
                        }
                        function0.invoke();
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        function0.invoke();
                        throw th2;
                    }
                case 6:
                    CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z7 = this.label;
                    if (z7) {
                        if (z7) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function2 function22 = (Function2) this.L$0;
                    PooledConnectionImpl pooledConnectionImpl = (PooledConnectionImpl) this.this$0;
                    this.label = true;
                    Object objInvoke2 = function22.invoke(pooledConnectionImpl, this);
                    return objInvoke2 == coroutineSingletons7 ? coroutineSingletons7 : objInvoke2;
                case 7:
                    CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z8 = this.label;
                    if (z8) {
                        if (z8) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function2 function23 = (Function2) this.L$0;
                    Object obj4 = ((Ref$ObjectRef) this.this$0).element;
                    this.label = true;
                    Object objInvoke3 = function23.invoke(obj4, this);
                    return objInvoke3 == coroutineSingletons8 ? coroutineSingletons8 : objInvoke3;
                case 8:
                    CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z9 = this.label;
                    if (z9) {
                        if (z9) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function2 function24 = (Function2) this.L$0;
                    PassthroughConnection passthroughConnection = (PassthroughConnection) this.this$0;
                    this.label = true;
                    Object objInvoke4 = function24.invoke(passthroughConnection, this);
                    return objInvoke4 == coroutineSingletons9 ? coroutineSingletons9 : objInvoke4;
                case 9:
                    CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z10 = this.label;
                    if (z10) {
                        if (z10) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    RoomDatabase roomDatabase = (RoomDatabase) this.L$0;
                    DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1(roomDatabase, continuation, (Function1) this.this$0, objArr == true ? 1 : 0);
                    this.label = true;
                    Object objUseConnection = roomDatabase.useConnection(false, dBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1, this);
                    return objUseConnection == coroutineSingletons10 ? coroutineSingletons10 : objUseConnection;
                case 10:
                    NetworkFetcher networkFetcher = (NetworkFetcher) this.this$0;
                    NetworkResponse networkResponse = (NetworkResponse) this.L$0;
                    CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z11 = this.label;
                    if (!z11) {
                        ResultKt.throwOnFailure(obj);
                        SourceResponseBody sourceResponseBody = networkResponse.body;
                        if (sourceResponseBody == null) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("body == null");
                            return null;
                        }
                        this.L$0 = networkResponse;
                        this.label = true;
                        imageSource = networkFetcher.toImageSource(sourceResponseBody, this);
                        if (imageSource == coroutineSingletons11) {
                            return coroutineSingletons11;
                        }
                    } else {
                        if (!z11) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        imageSource = obj;
                    }
                    return new SourceFetchResult((ImageSource) imageSource, NetworkFetcher.getMimeType(networkFetcher.url, networkResponse.headers.get()), DataSource.NETWORK);
                case 11:
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z12 = this.label;
                    if (z12) {
                        if (z12) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList = (ArrayList) this.this$0;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        arrayList2.add(AwaitKt.async$default(coroutineScope2, null, new SyncUtils.AnonymousClass2((SongItem) obj5, continuation, (byte) 19), 3));
                    }
                    this.L$0 = null;
                    this.label = true;
                    Object objAwaitAll = AwaitKt.awaitAll(arrayList2, this);
                    return objAwaitAll == coroutineSingletons12 ? coroutineSingletons12 : objAwaitAll;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z13 = this.label;
                    if (!z13) {
                        ResultKt.throwOnFailure(obj);
                        executorCoroutineDispatcherImpl = new ExecutorCoroutineDispatcherImpl(Executors.unconfigurableExecutorService(Executors.newScheduledThreadPool(1, new NonceKt$$ExternalSyntheticLambda0(new AtomicInteger()))));
                        try {
                            SyncUtils.AnonymousClass3 anonymousClass3 = new SyncUtils.AnonymousClass3(executorCoroutineDispatcherImpl, continuation, b);
                            this.L$0 = executorCoroutineDispatcherImpl;
                            this.label = true;
                            objWithContext = AwaitKt.withContext(executorCoroutineDispatcherImpl, anonymousClass3, this);
                            if (objWithContext == coroutineSingletons13) {
                                return coroutineSingletons13;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            executorCoroutineDispatcherImpl2 = executorCoroutineDispatcherImpl;
                            executorCoroutineDispatcherImpl2.close();
                            throw th;
                        }
                    } else {
                        if (!z13) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        executorCoroutineDispatcherImpl2 = (ExecutorCoroutineDispatcherImpl) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            executorCoroutineDispatcherImpl = executorCoroutineDispatcherImpl2;
                            objWithContext = obj;
                        } catch (Throwable th4) {
                            th = th4;
                            executorCoroutineDispatcherImpl2.close();
                            throw th;
                        }
                    }
                    ((QuickJsEngine) this.this$0).runtime = new QuickJsEngine.Runtime((QuickJs) objWithContext, executorCoroutineDispatcherImpl);
                    return Unit.INSTANCE;
                case 13:
                    CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z14 = this.label;
                    if (z14) {
                        if (z14) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function2 function25 = (Function2) this.L$0;
                    QuickJs quickJs = ((QuickJsEngine.Runtime) this.this$0).js;
                    this.label = true;
                    Object objInvoke5 = function25.invoke(quickJs, this);
                    return objInvoke5 == coroutineSingletons14 ? coroutineSingletons14 : objInvoke5;
                case 14:
                    CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z15 = this.label;
                    if (z15) {
                        if (z15) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    InnerTube innerTube = ((PlayerClientDirector) this.L$0).innerTube;
                    InnerTube.SessionSnapshot sessionSnapshot = (InnerTube.SessionSnapshot) this.this$0;
                    this.label = true;
                    Set set = InnerTube.TRANSIENT_STATUS_CODES;
                    Object objFetchFreshVisitorData = innerTube.fetchFreshVisitorData(sessionSnapshot, false, this);
                    return objFetchFreshVisitorData == coroutineSingletons15 ? coroutineSingletons15 : objFetchFreshVisitorData;
                case 15:
                    App app3 = (App) this.L$0;
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.this$0;
                    CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z16 = this.label;
                    if (!z16) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0 = coroutineScope3;
                        this.label = true;
                        Companion companion = App.Companion;
                        if (app3.initializeSettings(this) == coroutineSingletons16) {
                            return coroutineSingletons16;
                        }
                    } else {
                        if (!z16) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    AwaitKt.launch$default(coroutineScope3, defaultIoScheduler, null, new App$onCreate$2$1(2, null), 2);
                    Companion companion2 = App.Companion;
                    AwaitKt.launch$default(app3.getApplicationScope(), defaultIoScheduler, null, new App$observeSettingsChanges$1(app3, continuation, objArr2 == true ? 1 : 0), 2);
                    AwaitKt.launch$default(app3.getApplicationScope(), defaultIoScheduler, null, new App$observeSettingsChanges$1(app3, continuation, b4), 2);
                    AwaitKt.launch$default(app3.getApplicationScope(), defaultIoScheduler, null, new App$observeSettingsChanges$1(app3, continuation, b2), 2);
                    AwaitKt.launch$default(app3.getApplicationScope(), defaultIoScheduler, null, new App$observeSettingsChanges$1(app3, continuation, (byte) 4), 2);
                    AwaitKt.launch$default(app3.getApplicationScope(), defaultIoScheduler, null, new App$observeSettingsChanges$1(app3, continuation, (byte) 5), 2);
                    AwaitKt.launch$default(app3.getApplicationScope(), defaultIoScheduler, null, new App$observeSettingsChanges$1(app3, continuation, (byte) 6), 2);
                    return Unit.INSTANCE;
                case 16:
                    CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z17 = this.label;
                    try {
                        if (!z17) {
                            ResultKt.throwOnFailure(obj);
                            DiscordGateway discordGateway = (DiscordGateway) this.L$0;
                            String str = (String) this.this$0;
                            this.label = true;
                            if (discordGateway.handleFrame(str, this) == coroutineSingletons17) {
                                return coroutineSingletons17;
                            }
                        } else {
                            if (!z17) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (Throwable unused) {
                        Timber.Forest.tag("DiscordSvc");
                        ConnectionPool.e$1(new Object[0]);
                    }
                    return Unit.INSTANCE;
                case 17:
                    CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z18 = this.label;
                    if (!z18) {
                        ResultKt.throwOnFailure(obj);
                        Context context = ((ListenTogetherClient) this.L$0).context;
                        App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$1 = new App$observeSettingsChanges$1$2$2$1((String) this.this$0, null, (byte) 1);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$1, this) == coroutineSingletons18) {
                            return coroutineSingletons18;
                        }
                    } else {
                        if (!z18) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 18:
                    CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z19 = this.label;
                    try {
                        if (!z19) {
                            ResultKt.throwOnFailure(obj);
                            Flow flowSong = ((MediaLibrarySessionCallback) this.L$0).database.$$delegate_0.song((String) this.this$0);
                            this.label = true;
                            objFirst2 = StateFlowKt.first(flowSong, this);
                            if (objFirst2 == coroutineSingletons19) {
                                return coroutineSingletons19;
                            }
                        } else {
                            if (!z19) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            objFirst2 = obj;
                        }
                        Song song = (Song) objFirst2;
                        if (song == null) {
                            return LibraryResult.ofError(-1);
                        }
                        MediaItem mediaItem = UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(song));
                        LibraryResult.verifyMediaItem(mediaItem);
                        return new LibraryResult(0, SystemClock.elapsedRealtime(), null, null, mediaItem, 2);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return LibraryResult.ofError(-1);
                    }
                case 19:
                    MusicService musicService = (MusicService) this.L$0;
                    CoroutineSingletons coroutineSingletons20 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z20 = this.label;
                    if (!z20) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged = StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(musicService).getData(), (byte) 14));
                        HomeViewModel$2$1 homeViewModel$2$1 = new HomeViewModel$2$1(musicService, (Ref$BooleanRef) this.this$0);
                        this.label = true;
                        if (flowDistinctUntilChanged.collect(homeViewModel$2$1, this) == coroutineSingletons20) {
                            return coroutineSingletons20;
                        }
                    } else {
                        if (!z20) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 20:
                    MusicService musicService2 = (MusicService) this.L$0;
                    PersistPlayerState persistPlayerState = (PersistPlayerState) this.this$0;
                    CoroutineSingletons coroutineSingletons21 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z21 = this.label;
                    if (!z21) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (AwaitKt.delay(1000L, this) == coroutineSingletons21) {
                            return coroutineSingletons21;
                        }
                    } else {
                        if (!z21) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    ((StateFlowImpl) musicService2.getPlayerVolume()).updateState(null, new Float(persistPlayerState.getVolume()));
                    if (persistPlayerState.getCurrentMediaItemIndex() < musicService2.player.getMediaItemCount()) {
                        musicService2.player.seekTo(persistPlayerState.getCurrentMediaItemIndex(), persistPlayerState.getCurrentPosition(), false);
                    }
                    return Unit.INSTANCE;
                case 21:
                    CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z22 = this.label;
                    if (!z22) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (AwaitKt.delay(100L, this) == coroutineSingletons22) {
                            return coroutineSingletons22;
                        }
                    } else {
                        if (!z22) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    MusicService musicService3 = (MusicService) this.L$0;
                    String str2 = ((MediaMetadata) this.this$0).id;
                    boolean z23 = MusicService.isRunning;
                    ContextScope contextScope = musicService3.scope;
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    AwaitKt.launch$default(contextScope, DefaultIoScheduler.INSTANCE.plus(CoroutineExtKt.SilentHandler), null, new MusicService$handleAlarmTrigger$2(musicService3, str2, continuation, b3), 2);
                    return Unit.INSTANCE;
                case 22:
                    Unit unit = Unit.INSTANCE;
                    CoroutineSingletons coroutineSingletons23 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z24 = this.label;
                    if (!z24) {
                        ResultKt.throwOnFailure(obj);
                        Map map = ((MusicService) this.L$0).playbackUrlCache;
                        String str3 = ((MediaItem) this.this$0).mediaId;
                        str3.getClass();
                        String str4 = (String) map.get(MusicService.cacheKey(str3));
                        if (str4 == null) {
                            Timber.Forest.tag("MusicService");
                            ConnectionPool.w(new Object[0]);
                            return unit;
                        }
                        YouTube youTube = YouTube.INSTANCE;
                        this.label = true;
                        Object objM1030registerPlayback0E7RQCE = youTube.m1030registerPlayback0E7RQCE(str4, this);
                        if (objM1030registerPlayback0E7RQCE == coroutineSingletons23) {
                            return coroutineSingletons23;
                        }
                        obj2 = objM1030registerPlayback0E7RQCE;
                    } else {
                        if (!z24) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        obj2 = ((Result) obj).value;
                    }
                    Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj2);
                    if (thM1866exceptionOrNullimpl != null) {
                        thM1866exceptionOrNullimpl.printStackTrace();
                    }
                    return unit;
                case 23:
                    CoroutineSingletons coroutineSingletons24 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z25 = this.label;
                    if (!z25) {
                        ResultKt.throwOnFailure(obj);
                        MusicAlarmStore musicAlarmStore = MusicAlarmStore.INSTANCE;
                        Context context2 = (Context) this.L$0;
                        ArrayList arrayList3 = (ArrayList) this.this$0;
                        this.label = true;
                        if (musicAlarmStore.save(context2, arrayList3, this) == coroutineSingletons24) {
                            return coroutineSingletons24;
                        }
                    } else {
                        if (!z25) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 24:
                    CoroutineSingletons coroutineSingletons25 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z26 = this.label;
                    if (z26) {
                        if (z26) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    RecognitionForegroundService recognitionForegroundService = (RecognitionForegroundService) this.L$0;
                    String str5 = (String) this.this$0;
                    this.label = true;
                    int i4 = RecognitionForegroundService.$r8$clinit;
                    recognitionForegroundService.getClass();
                    DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                    Object objWithContext2 = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new RecognitionForegroundService$loadBitmap$2(recognitionForegroundService, str5, continuation, objArr3 == true ? 1 : 0), this);
                    return objWithContext2 == coroutineSingletons25 ? coroutineSingletons25 : objWithContext2;
                case 25:
                    final BottomSheetState bottomSheetState = (BottomSheetState) this.this$0;
                    Flow flow = (Flow) this.L$0;
                    CoroutineSingletons coroutineSingletons26 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z27 = this.label;
                    try {
                        if (!z27) {
                            ResultKt.throwOnFailure(obj);
                            final float fM1456getValueD9Ej5fM = bottomSheetState.m1456getValueD9Ej5fM();
                            final float f = (fM1456getValueD9Ej5fM - bottomSheetState.collapsedBound) + CropImageView.DEFAULT_ASPECT_RATIO;
                            FlowCollector flowCollector = new FlowCollector() { // from class: com.metrolist.music.ui.component.BottomSheetKt$BottomSheet$5$1$1$1
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object obj6, Continuation continuation2) {
                                    Object objSnapTo = bottomSheetState.animatable.snapTo(new Dp((fM1456getValueD9Ej5fM - ((UuidKt.coerceIn(((BackEventCompat) obj6).progress, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f) * f) + CropImageView.DEFAULT_ASPECT_RATIO)) + CropImageView.DEFAULT_ASPECT_RATIO), continuation2);
                                    Unit unit2 = Unit.INSTANCE;
                                    CoroutineSingletons coroutineSingletons27 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    if (objSnapTo != coroutineSingletons27) {
                                        objSnapTo = unit2;
                                    }
                                    return objSnapTo == coroutineSingletons27 ? objSnapTo : unit2;
                                }
                            };
                            this.L$0 = null;
                            this.label = true;
                            if (flow.collect(flowCollector, this) == coroutineSingletons26) {
                                return coroutineSingletons26;
                            }
                        } else {
                            if (!z27) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        bottomSheetState.collapseSoft();
                    } catch (CancellationException unused2) {
                        bottomSheetState.expandSoft();
                    }
                    return Unit.INSTANCE;
                case 26:
                    ResultKt.throwOnFailure(obj);
                    if (this.label) {
                        MutableState mutableState = (MutableState) this.this$0;
                        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.L$0;
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = BottomSheetMenuKt.LocalMenuState;
                        mutableState.setValue(composableLambdaImpl);
                    }
                    return Unit.INSTANCE;
                case 27:
                    Unit unit2 = Unit.INSTANCE;
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) this.this$0;
                    CoroutineSingletons coroutineSingletons27 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z28 = this.label;
                    if (!z28) {
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) ((MutableState) this.L$0).getValue()).booleanValue()) {
                            float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
                            if (Math.abs(floatValue) < 1.0f) {
                                parcelableSnapshotMutableFloatState.setFloatValue(CropImageView.DEFAULT_ASPECT_RATIO);
                            } else {
                                Animatable animatableAnimatable$default = ArcSplineKt.Animatable$default(floatValue);
                                Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                                ref$FloatRef.element = floatValue;
                                Float f2 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                                TweenSpec tweenSpecTween$default = ArcSplineKt.tween$default(UuidKt.coerceIn((int) (Math.abs(floatValue) / 4.0f), 200, 600), 0, EasingKt.FastOutSlowInEasing, 2);
                                QuickJs$$ExternalSyntheticLambda1 quickJs$$ExternalSyntheticLambda1 = new QuickJs$$ExternalSyntheticLambda1(ref$FloatRef, parcelableSnapshotMutableFloatState, (byte) 27);
                                this.label = true;
                                if (Animatable.animateTo$default(animatableAnimatable$default, f2, tweenSpecTween$default, null, quickJs$$ExternalSyntheticLambda1, this, 4) == coroutineSingletons27) {
                                    return coroutineSingletons27;
                                }
                            }
                        }
                        return unit2;
                    }
                    if (!z28) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    parcelableSnapshotMutableFloatState.setFloatValue(CropImageView.DEFAULT_ASPECT_RATIO);
                    return unit2;
                case 28:
                    ResultKt.throwOnFailure(obj);
                    if (this.label) {
                        FocusRequester.m415requestFocus3ESFkO8$default((FocusRequester) this.L$0);
                        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.this$0;
                        if (softwareKeyboardController != null) {
                            ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    CoroutineSingletons coroutineSingletons28 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z29 = this.label;
                    if (!z29) {
                        ResultKt.throwOnFailure(obj);
                        String str6 = ((Playlist) this.L$0).playlist.browseId;
                        if (str6 != null) {
                            String str7 = (String) this.this$0;
                            YouTube youTube2 = YouTube.INSTANCE;
                            this.label = true;
                            if (youTube2.m1036renamePlaylist0E7RQCE(str6, str7, this) == coroutineSingletons28) {
                                return coroutineSingletons28;
                            }
                        }
                    } else {
                        if (!z29) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        Object obj6 = ((Result) obj).value;
                    }
                    return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01391(RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$r8$classId = (byte) 9;
            this.L$0 = roomDatabase;
            this.this$0 = function1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01391(App app, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 15;
            this.L$0 = app;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C01391(Object obj, Object obj2, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.L$0 = obj;
            this.this$0 = obj2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C01391(Object obj, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
        }
    }
}
