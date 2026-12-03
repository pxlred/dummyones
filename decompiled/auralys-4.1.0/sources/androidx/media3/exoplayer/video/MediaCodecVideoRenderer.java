package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda10;
import androidx.compose.ui.platform.WeakCache;
import androidx.core.provider.CallbackWrapper;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Timeline;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.EGLSurfaceTexture;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.container.ObuParser$NotYetImplementedException;
import androidx.media3.container.ObuParser$Obu;
import androidx.media3.container.ObuParser$SequenceHeader;
import androidx.media3.container.OpusUtil;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.CodecParameters;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.RendererConfiguration;
import androidx.media3.exoplayer.ScrubbingModeParameters;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.mediacodec.LoudnessCodecController;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper.InputVideoSink;
import androidx.media3.exoplayer.video.VideoFrameReleaseHelper;
import androidx.media3.exoplayer.video.VideoSink;
import androidx.media3.extractor.Ac4Util$SyncFrameInfo;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.navigation.internal.NavContext;
import androidx.room.TransactionExecutor$$ExternalSyntheticLambda0;
import coil3.util.LifecyclesKt;
import coil3.util.UtilsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.materialkolor.quantize.QuantizerWu;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.UCropActivity$$ExternalSyntheticLambda1;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.date.GMTDateParser;
import io.ktor.websocket.ControlFramesKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.internal.EocdRecord;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MediaCodecVideoRenderer extends MediaCodecRenderer {
    public static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean deviceNeedsSetOutputSurfaceWorkaround;
    public static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    public final CallbackWrapper av1SampleDependencyParser;
    public int buffersInCodecCount;
    public int changeFrameRateStrategy;
    public boolean codecHandlesHdr10PlusOutOfBandMetadata;
    public Ac4Util$SyncFrameInfo codecMaxValues;
    public boolean codecNeedsSetOutputSurfaceWorkaround;
    public int consecutiveDroppedFrameCount;
    public int consecutiveDroppedInputBufferCount;
    public final Context context;
    public VideoSize decodedVideoSize;
    public final boolean deviceNeedsNoPostProcessWorkaround;
    public Surface displaySurface;
    public final PriorityQueue droppedDecoderInputBufferTimestamps;
    public long droppedFrameAccumulationStartTimeMs;
    public int droppedFrames;
    public final AudioRendererEventListener$EventDispatcher eventDispatcher;
    public VideoFrameMetadataListener frameMetadataListener;
    public boolean hasSetVideoSink;
    public boolean haveReportedFirstFrameRenderedForCurrentSurface;
    public boolean isFlushRequired;
    public long lastFrameReleaseTimeNs;
    public long lastResetToKeyFramePositionUs;
    public final byte maxDroppedFramesToNotify;
    public final long minEarlyUsToDropDecoderInput;
    public int nextVideoSinkFirstFrameReleaseInstruction;
    public Size outputResolution;
    public final boolean ownsVideoSink;
    public boolean pendingVideoSinkInputStreamChange;
    public long periodDurationUs;
    public PlaceholderSurface placeholderSurface;
    public int rendererPriority;
    public VideoSize reportedVideoSize;
    public int scalingMode;
    public ScrubbingModeParameters scrubbingModeParameters;
    public long startPositionUs;
    public long totalVideoFrameProcessingOffsetUs;
    public boolean tunneling;
    public int tunnelingAudioSessionId;
    public OnFrameRenderedListener tunnelingOnFrameRenderedListener;
    public List videoEffects;
    public int videoFrameProcessingOffsetCount;
    public final VideoFrameReleaseControl videoFrameReleaseControl;
    public final VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster;
    public final EocdRecord videoFrameReleaseInfo;
    public VideoSink videoSink;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.media3.exoplayer.video.MediaCodecVideoRenderer$2, reason: invalid class name */
    public final class AnonymousClass2 {
        public final /* synthetic */ int val$bufferIndex;
        public final /* synthetic */ MediaCodecAdapter val$codec;

        public AnonymousClass2(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
            this.val$codec = mediaCodecAdapter;
            this.val$bufferIndex = i;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Builder {
        public short allowedJoiningTimeMs;
        public boolean buildCalled;
        public NavContext codecAdapterFactory;
        public final Context context;
        public Handler eventHandler;
        public ExoPlayerImpl.ComponentListener eventListener;
        public byte maxDroppedFramesToNotify;

        public Builder(Context context) {
            this.context = context;
            this.codecAdapterFactory = new NavContext(context, 0);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class OnFrameRenderedListener implements Handler.Callback {
        public final Handler handler;

        public OnFrameRenderedListener(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerCreateHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
            this.handler = handlerCreateHandlerForCurrentLooper;
            mediaCodecAdapter.setOnFrameRenderedListener(this, handlerCreateHandlerForCurrentLooper);
        }

        public final void handleFrameRendered(long j) {
            Surface surface;
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = mediaCodecVideoRenderer.eventDispatcher;
            if (this != mediaCodecVideoRenderer.tunnelingOnFrameRenderedListener || mediaCodecVideoRenderer.codec == null) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                mediaCodecVideoRenderer.pendingOutputEndOfStream = true;
                return;
            }
            try {
                mediaCodecVideoRenderer.updateOutputFormatForTime(j);
                VideoSize videoSize = mediaCodecVideoRenderer.decodedVideoSize;
                if (!videoSize.equals(VideoSize.UNKNOWN) && !videoSize.equals(mediaCodecVideoRenderer.reportedVideoSize)) {
                    mediaCodecVideoRenderer.reportedVideoSize = videoSize;
                    audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize);
                }
                mediaCodecVideoRenderer.decoderCounters.renderedOutputBufferCount++;
                VideoFrameReleaseControl videoFrameReleaseControl = mediaCodecVideoRenderer.videoFrameReleaseControl;
                boolean z = videoFrameReleaseControl.firstFrameState != 3;
                videoFrameReleaseControl.firstFrameState = 3;
                videoFrameReleaseControl.clock.getClass();
                videoFrameReleaseControl.lastReleaseRealtimeUs = Util.msToUs(SystemClock.elapsedRealtime());
                if (z && (surface = mediaCodecVideoRenderer.displaySurface) != null) {
                    Handler handler = audioRendererEventListener$EventDispatcher.handler;
                    if (handler != null) {
                        handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(audioRendererEventListener$EventDispatcher, surface, SystemClock.elapsedRealtime()));
                    }
                    mediaCodecVideoRenderer.haveReportedFirstFrameRenderedForCurrentSurface = true;
                }
                mediaCodecVideoRenderer.onProcessedOutputBuffer$1(j);
            } catch (ExoPlaybackException e) {
                mediaCodecVideoRenderer.pendingPlaybackException = e;
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            int i = message.arg1;
            int i2 = message.arg2;
            String str = Util.DEVICE_DEBUG_INFO;
            handleFrameRendered(((i & 4294967295L) << 32) | (4294967295L & i2));
            return true;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaCodecVideoRenderer(Builder builder) {
        Context context = builder.context;
        super(context.getApplicationContext(), 2, builder.codecAdapterFactory, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        this.maxDroppedFramesToNotify = builder.maxDroppedFramesToNotify;
        this.videoSink = null;
        this.eventDispatcher = new AudioRendererEventListener$EventDispatcher(builder.eventHandler, builder.eventListener, (byte) 1);
        this.ownsVideoSink = this.videoSink == null;
        this.videoFrameReleaseControl = new VideoFrameReleaseControl(applicationContext, this, builder.allowedJoiningTimeMs);
        this.videoFrameReleaseInfo = new EocdRecord();
        this.deviceNeedsNoPostProcessWorkaround = "NVIDIA".equals(Build.MANUFACTURER);
        this.outputResolution = Size.UNKNOWN;
        this.scalingMode = 1;
        this.changeFrameRateStrategy = 0;
        this.decodedVideoSize = VideoSize.UNKNOWN;
        this.tunnelingAudioSessionId = 0;
        this.reportedVideoSize = null;
        this.rendererPriority = -1000;
        this.startPositionUs = -9223372036854775807L;
        this.periodDurationUs = -9223372036854775807L;
        this.av1SampleDependencyParser = new CallbackWrapper((byte) 22);
        this.droppedDecoderInputBufferTimestamps = new PriorityQueue();
        this.minEarlyUsToDropDecoderInput = -15000L;
        this.videoFrameReleaseEarlyTimeForecaster = new VideoFrameReleaseEarlyTimeForecaster();
        this.scrubbingModeParameters = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean codecNeedsSetOutputSurfaceWorkaround(String str) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                    int i = Build.VERSION.SDK_INT;
                    char c = 28;
                    if (i <= 28) {
                        String str2 = Build.DEVICE;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -1339091551:
                                if (!str2.equals("dangal")) {
                                    z2 = -1;
                                    break;
                                } else {
                                    z2 = false;
                                    break;
                                }
                            case -1220081023:
                                if (str2.equals("dangalFHD")) {
                                    z2 = true;
                                    break;
                                }
                                break;
                            case -1220066608:
                                if (str2.equals("dangalUHD")) {
                                    z2 = 2;
                                    break;
                                }
                                break;
                            case -1012436106:
                                if (str2.equals("oneday")) {
                                    z2 = 3;
                                    break;
                                }
                                break;
                            case -760312546:
                                if (str2.equals("aquaman")) {
                                    z2 = 4;
                                    break;
                                }
                                break;
                            case -64886864:
                                if (str2.equals("magnolia")) {
                                    z2 = 5;
                                    break;
                                }
                                break;
                            case 3415681:
                                if (str2.equals("once")) {
                                    z2 = 6;
                                    break;
                                }
                                break;
                            case 825323514:
                                if (str2.equals("machuca")) {
                                    z2 = 7;
                                    break;
                                }
                                break;
                        }
                        switch (z2) {
                            default:
                                if (i > 27 || !"HWEML".equals(Build.DEVICE)) {
                                    String str3 = Build.MODEL;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case -349662828:
                                            if (!str3.equals("AFTJMST12")) {
                                                z = -1;
                                                break;
                                            } else {
                                                z = false;
                                                break;
                                            }
                                        case -321033677:
                                            if (str3.equals("AFTKMST12")) {
                                                z = true;
                                                break;
                                            }
                                            break;
                                        case 2006354:
                                            if (str3.equals("AFTA")) {
                                                z = 2;
                                                break;
                                            }
                                            break;
                                        case 2006367:
                                            if (str3.equals("AFTN")) {
                                                z = 3;
                                                break;
                                            }
                                            break;
                                        case 2006371:
                                            if (str3.equals("AFTR")) {
                                                z = 4;
                                                break;
                                            }
                                            break;
                                        case 1785421873:
                                            if (str3.equals("AFTEU011")) {
                                                z = 5;
                                                break;
                                            }
                                            break;
                                        case 1785421876:
                                            if (str3.equals("AFTEU014")) {
                                                z = 6;
                                                break;
                                            }
                                            break;
                                        case 1798172390:
                                            if (str3.equals("AFTSO001")) {
                                                z = 7;
                                                break;
                                            }
                                            break;
                                        case 2119412532:
                                            if (str3.equals("AFTEUFF014")) {
                                                z = 8;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (z) {
                                        default:
                                            if (i <= 26) {
                                                String str4 = Build.DEVICE;
                                                str4.getClass();
                                                switch (str4.hashCode()) {
                                                    case -2144781245:
                                                        if (!str4.equals("GIONEE_SWW1609")) {
                                                            c = 65535;
                                                            break;
                                                        } else {
                                                            c = 0;
                                                            break;
                                                        }
                                                    case -2144781185:
                                                        if (str4.equals("GIONEE_SWW1627")) {
                                                            c = 1;
                                                            break;
                                                        }
                                                        break;
                                                    case -2144781160:
                                                        if (str4.equals("GIONEE_SWW1631")) {
                                                            c = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case -2097309513:
                                                        if (str4.equals("K50a40")) {
                                                            c = 3;
                                                            break;
                                                        }
                                                        break;
                                                    case -2022874474:
                                                        if (str4.equals("CP8676_I02")) {
                                                            c = 4;
                                                            break;
                                                        }
                                                        break;
                                                    case -1978993182:
                                                        if (str4.equals("NX541J")) {
                                                            c = 5;
                                                            break;
                                                        }
                                                        break;
                                                    case -1978990237:
                                                        if (str4.equals("NX573J")) {
                                                            c = 6;
                                                            break;
                                                        }
                                                        break;
                                                    case -1936688988:
                                                        if (str4.equals("PGN528")) {
                                                            c = 7;
                                                            break;
                                                        }
                                                        break;
                                                    case -1936688066:
                                                        if (str4.equals("PGN610")) {
                                                            c = '\b';
                                                            break;
                                                        }
                                                        break;
                                                    case -1936688065:
                                                        if (str4.equals("PGN611")) {
                                                            c = '\t';
                                                            break;
                                                        }
                                                        break;
                                                    case -1931988508:
                                                        if (str4.equals("AquaPowerM")) {
                                                            c = '\n';
                                                            break;
                                                        }
                                                        break;
                                                    case -1885099851:
                                                        if (str4.equals("RAIJIN")) {
                                                            c = 11;
                                                            break;
                                                        }
                                                        break;
                                                    case -1696512866:
                                                        if (str4.equals("XT1663")) {
                                                            c = '\f';
                                                            break;
                                                        }
                                                        break;
                                                    case -1680025915:
                                                        if (str4.equals("ComioS1")) {
                                                            c = '\r';
                                                            break;
                                                        }
                                                        break;
                                                    case -1615810839:
                                                        if (str4.equals("Phantom6")) {
                                                            c = 14;
                                                            break;
                                                        }
                                                        break;
                                                    case -1600724499:
                                                        if (str4.equals("pacificrim")) {
                                                            c = 15;
                                                            break;
                                                        }
                                                        break;
                                                    case -1554255044:
                                                        if (str4.equals("vernee_M5")) {
                                                            c = 16;
                                                            break;
                                                        }
                                                        break;
                                                    case -1481772737:
                                                        if (str4.equals("panell_dl")) {
                                                            c = 17;
                                                            break;
                                                        }
                                                        break;
                                                    case -1481772730:
                                                        if (str4.equals("panell_ds")) {
                                                            c = 18;
                                                            break;
                                                        }
                                                        break;
                                                    case -1481772729:
                                                        if (str4.equals("panell_dt")) {
                                                            c = 19;
                                                            break;
                                                        }
                                                        break;
                                                    case -1320080169:
                                                        if (str4.equals("GiONEE_GBL7319")) {
                                                            c = 20;
                                                            break;
                                                        }
                                                        break;
                                                    case -1217592143:
                                                        if (str4.equals("BRAVIA_ATV2")) {
                                                            c = 21;
                                                            break;
                                                        }
                                                        break;
                                                    case -1180384755:
                                                        if (str4.equals("iris60")) {
                                                            c = 22;
                                                            break;
                                                        }
                                                        break;
                                                    case -1139198265:
                                                        if (str4.equals("Slate_Pro")) {
                                                            c = 23;
                                                            break;
                                                        }
                                                        break;
                                                    case -1052835013:
                                                        if (str4.equals("namath")) {
                                                            c = 24;
                                                            break;
                                                        }
                                                        break;
                                                    case -993250464:
                                                        if (str4.equals("A10-70F")) {
                                                            c = 25;
                                                            break;
                                                        }
                                                        break;
                                                    case -993250458:
                                                        if (str4.equals("A10-70L")) {
                                                            c = 26;
                                                            break;
                                                        }
                                                        break;
                                                    case -965403638:
                                                        if (str4.equals("s905x018")) {
                                                            c = 27;
                                                            break;
                                                        }
                                                        break;
                                                    case -958336948:
                                                        if (!str4.equals("ELUGA_Ray_X")) {
                                                        }
                                                        break;
                                                    case -879245230:
                                                        if (str4.equals("tcl_eu")) {
                                                            c = 29;
                                                            break;
                                                        }
                                                        break;
                                                    case -842500323:
                                                        if (str4.equals("nicklaus_f")) {
                                                            c = 30;
                                                            break;
                                                        }
                                                        break;
                                                    case -821392978:
                                                        if (str4.equals("A7000-a")) {
                                                            c = 31;
                                                            break;
                                                        }
                                                        break;
                                                    case -797483286:
                                                        if (str4.equals("SVP-DTV15")) {
                                                            c = ' ';
                                                            break;
                                                        }
                                                        break;
                                                    case -794946968:
                                                        if (str4.equals("watson")) {
                                                            c = '!';
                                                            break;
                                                        }
                                                        break;
                                                    case -788334647:
                                                        if (str4.equals("whyred")) {
                                                            c = '\"';
                                                            break;
                                                        }
                                                        break;
                                                    case -782144577:
                                                        if (str4.equals("OnePlus5T")) {
                                                            c = '#';
                                                            break;
                                                        }
                                                        break;
                                                    case -575125681:
                                                        if (str4.equals("GiONEE_CBL7513")) {
                                                            c = '$';
                                                            break;
                                                        }
                                                        break;
                                                    case -521118391:
                                                        if (str4.equals("GIONEE_GBL7360")) {
                                                            c = '%';
                                                            break;
                                                        }
                                                        break;
                                                    case -430914369:
                                                        if (str4.equals("Pixi4-7_3G")) {
                                                            c = '&';
                                                            break;
                                                        }
                                                        break;
                                                    case -290434366:
                                                        if (str4.equals("taido_row")) {
                                                            c = '\'';
                                                            break;
                                                        }
                                                        break;
                                                    case -282781963:
                                                        if (str4.equals("BLACK-1X")) {
                                                            c = '(';
                                                            break;
                                                        }
                                                        break;
                                                    case -277133239:
                                                        if (str4.equals("Z12_PRO")) {
                                                            c = ')';
                                                            break;
                                                        }
                                                        break;
                                                    case -173639913:
                                                        if (str4.equals("ELUGA_A3_Pro")) {
                                                            c = GMTDateParser.ANY;
                                                            break;
                                                        }
                                                        break;
                                                    case -56598463:
                                                        if (str4.equals("woods_fn")) {
                                                            c = '+';
                                                            break;
                                                        }
                                                        break;
                                                    case 2126:
                                                        if (str4.equals("C1")) {
                                                            c = ',';
                                                            break;
                                                        }
                                                        break;
                                                    case 2564:
                                                        if (str4.equals("Q5")) {
                                                            c = '-';
                                                            break;
                                                        }
                                                        break;
                                                    case 2715:
                                                        if (str4.equals("V1")) {
                                                            c = '.';
                                                            break;
                                                        }
                                                        break;
                                                    case 2719:
                                                        if (str4.equals("V5")) {
                                                            c = '/';
                                                            break;
                                                        }
                                                        break;
                                                    case 3091:
                                                        if (str4.equals("b5")) {
                                                            c = '0';
                                                            break;
                                                        }
                                                        break;
                                                    case 3483:
                                                        if (str4.equals("mh")) {
                                                            c = '1';
                                                            break;
                                                        }
                                                        break;
                                                    case 73405:
                                                        if (str4.equals("JGZ")) {
                                                            c = '2';
                                                            break;
                                                        }
                                                        break;
                                                    case 75537:
                                                        if (str4.equals("M04")) {
                                                            c = '3';
                                                            break;
                                                        }
                                                        break;
                                                    case 75739:
                                                        if (str4.equals("M5c")) {
                                                            c = '4';
                                                            break;
                                                        }
                                                        break;
                                                    case 76779:
                                                        if (str4.equals("MX6")) {
                                                            c = '5';
                                                            break;
                                                        }
                                                        break;
                                                    case 78669:
                                                        if (str4.equals("P85")) {
                                                            c = '6';
                                                            break;
                                                        }
                                                        break;
                                                    case 79305:
                                                        if (str4.equals("PLE")) {
                                                            c = '7';
                                                            break;
                                                        }
                                                        break;
                                                    case 80618:
                                                        if (str4.equals("QX1")) {
                                                            c = '8';
                                                            break;
                                                        }
                                                        break;
                                                    case 88274:
                                                        if (str4.equals("Z80")) {
                                                            c = '9';
                                                            break;
                                                        }
                                                        break;
                                                    case 98846:
                                                        if (str4.equals("cv1")) {
                                                            c = ':';
                                                            break;
                                                        }
                                                        break;
                                                    case 98848:
                                                        if (str4.equals("cv3")) {
                                                            c = ';';
                                                            break;
                                                        }
                                                        break;
                                                    case 99329:
                                                        if (str4.equals("deb")) {
                                                            c = '<';
                                                            break;
                                                        }
                                                        break;
                                                    case 101481:
                                                        if (str4.equals("flo")) {
                                                            c = '=';
                                                            break;
                                                        }
                                                        break;
                                                    case 1513190:
                                                        if (str4.equals("1601")) {
                                                            c = '>';
                                                            break;
                                                        }
                                                        break;
                                                    case 1514184:
                                                        if (str4.equals("1713")) {
                                                            c = '?';
                                                            break;
                                                        }
                                                        break;
                                                    case 1514185:
                                                        if (str4.equals("1714")) {
                                                            c = '@';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133089:
                                                        if (str4.equals("F01H")) {
                                                            c = 'A';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133091:
                                                        if (str4.equals("F01J")) {
                                                            c = 'B';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133120:
                                                        if (str4.equals("F02H")) {
                                                            c = 'C';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133151:
                                                        if (str4.equals("F03H")) {
                                                            c = 'D';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133182:
                                                        if (str4.equals("F04H")) {
                                                            c = 'E';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133184:
                                                        if (str4.equals("F04J")) {
                                                            c = 'F';
                                                            break;
                                                        }
                                                        break;
                                                    case 2436959:
                                                        if (str4.equals("P681")) {
                                                            c = 'G';
                                                            break;
                                                        }
                                                        break;
                                                    case 2463773:
                                                        if (str4.equals("Q350")) {
                                                            c = 'H';
                                                            break;
                                                        }
                                                        break;
                                                    case 2464648:
                                                        if (str4.equals("Q427")) {
                                                            c = 'I';
                                                            break;
                                                        }
                                                        break;
                                                    case 2689555:
                                                        if (str4.equals("XE2X")) {
                                                            c = 'J';
                                                            break;
                                                        }
                                                        break;
                                                    case 3154429:
                                                        if (str4.equals("fugu")) {
                                                            c = 'K';
                                                            break;
                                                        }
                                                        break;
                                                    case 3284551:
                                                        if (str4.equals("kate")) {
                                                            c = 'L';
                                                            break;
                                                        }
                                                        break;
                                                    case 3351335:
                                                        if (str4.equals("mido")) {
                                                            c = GMTDateParser.MONTH;
                                                            break;
                                                        }
                                                        break;
                                                    case 3386211:
                                                        if (str4.equals("p212")) {
                                                            c = 'N';
                                                            break;
                                                        }
                                                        break;
                                                    case 41325051:
                                                        if (str4.equals("MEIZU_M5")) {
                                                            c = 'O';
                                                            break;
                                                        }
                                                        break;
                                                    case 51349633:
                                                        if (str4.equals("601LV")) {
                                                            c = 'P';
                                                            break;
                                                        }
                                                        break;
                                                    case 51350594:
                                                        if (str4.equals("602LV")) {
                                                            c = 'Q';
                                                            break;
                                                        }
                                                        break;
                                                    case 55178625:
                                                        if (str4.equals("Aura_Note_2")) {
                                                            c = 'R';
                                                            break;
                                                        }
                                                        break;
                                                    case 61542055:
                                                        if (str4.equals("A1601")) {
                                                            c = 'S';
                                                            break;
                                                        }
                                                        break;
                                                    case 65355429:
                                                        if (str4.equals("E5643")) {
                                                            c = 'T';
                                                            break;
                                                        }
                                                        break;
                                                    case 66214468:
                                                        if (str4.equals("F3111")) {
                                                            c = 'U';
                                                            break;
                                                        }
                                                        break;
                                                    case 66214470:
                                                        if (str4.equals("F3113")) {
                                                            c = 'V';
                                                            break;
                                                        }
                                                        break;
                                                    case 66214473:
                                                        if (str4.equals("F3116")) {
                                                            c = 'W';
                                                            break;
                                                        }
                                                        break;
                                                    case 66215429:
                                                        if (str4.equals("F3211")) {
                                                            c = 'X';
                                                            break;
                                                        }
                                                        break;
                                                    case 66215431:
                                                        if (str4.equals("F3213")) {
                                                            c = GMTDateParser.YEAR;
                                                            break;
                                                        }
                                                        break;
                                                    case 66215433:
                                                        if (str4.equals("F3215")) {
                                                            c = 'Z';
                                                            break;
                                                        }
                                                        break;
                                                    case 66216390:
                                                        if (str4.equals("F3311")) {
                                                            c = '[';
                                                            break;
                                                        }
                                                        break;
                                                    case 76402249:
                                                        if (str4.equals("PRO7S")) {
                                                            c = '\\';
                                                            break;
                                                        }
                                                        break;
                                                    case 76404105:
                                                        if (str4.equals("Q4260")) {
                                                            c = ']';
                                                            break;
                                                        }
                                                        break;
                                                    case 76404911:
                                                        if (str4.equals("Q4310")) {
                                                            c = '^';
                                                            break;
                                                        }
                                                        break;
                                                    case 80963634:
                                                        if (str4.equals("V23GB")) {
                                                            c = '_';
                                                            break;
                                                        }
                                                        break;
                                                    case 82882791:
                                                        if (str4.equals("X3_HK")) {
                                                            c = '`';
                                                            break;
                                                        }
                                                        break;
                                                    case 98715550:
                                                        if (str4.equals("i9031")) {
                                                            c = 'a';
                                                            break;
                                                        }
                                                        break;
                                                    case 101370885:
                                                        if (str4.equals("l5460")) {
                                                            c = 'b';
                                                            break;
                                                        }
                                                        break;
                                                    case 102844228:
                                                        if (str4.equals("le_x6")) {
                                                            c = 'c';
                                                            break;
                                                        }
                                                        break;
                                                    case 165221241:
                                                        if (str4.equals("A2016a40")) {
                                                            c = GMTDateParser.DAY_OF_MONTH;
                                                            break;
                                                        }
                                                        break;
                                                    case 182191441:
                                                        if (str4.equals("CPY83_I00")) {
                                                            c = 'e';
                                                            break;
                                                        }
                                                        break;
                                                    case 245388979:
                                                        if (str4.equals("marino_f")) {
                                                            c = 'f';
                                                            break;
                                                        }
                                                        break;
                                                    case 287431619:
                                                        if (str4.equals("griffin")) {
                                                            c = 'g';
                                                            break;
                                                        }
                                                        break;
                                                    case 307593612:
                                                        if (str4.equals("A7010a48")) {
                                                            c = GMTDateParser.HOURS;
                                                            break;
                                                        }
                                                        break;
                                                    case 308517133:
                                                        if (str4.equals("A7020a48")) {
                                                            c = 'i';
                                                            break;
                                                        }
                                                        break;
                                                    case 316215098:
                                                        if (str4.equals("TB3-730F")) {
                                                            c = 'j';
                                                            break;
                                                        }
                                                        break;
                                                    case 316215116:
                                                        if (str4.equals("TB3-730X")) {
                                                            c = 'k';
                                                            break;
                                                        }
                                                        break;
                                                    case 316246811:
                                                        if (str4.equals("TB3-850F")) {
                                                            c = 'l';
                                                            break;
                                                        }
                                                        break;
                                                    case 316246818:
                                                        if (str4.equals("TB3-850M")) {
                                                            c = GMTDateParser.MINUTES;
                                                            break;
                                                        }
                                                        break;
                                                    case 407160593:
                                                        if (str4.equals("Pixi5-10_4G")) {
                                                            c = 'n';
                                                            break;
                                                        }
                                                        break;
                                                    case 507412548:
                                                        if (str4.equals("QM16XE_U")) {
                                                            c = 'o';
                                                            break;
                                                        }
                                                        break;
                                                    case 793982701:
                                                        if (str4.equals("GIONEE_WBL5708")) {
                                                            c = 'p';
                                                            break;
                                                        }
                                                        break;
                                                    case 794038622:
                                                        if (str4.equals("GIONEE_WBL7365")) {
                                                            c = 'q';
                                                            break;
                                                        }
                                                        break;
                                                    case 794040393:
                                                        if (str4.equals("GIONEE_WBL7519")) {
                                                            c = 'r';
                                                            break;
                                                        }
                                                        break;
                                                    case 835649806:
                                                        if (str4.equals("manning")) {
                                                            c = GMTDateParser.SECONDS;
                                                            break;
                                                        }
                                                        break;
                                                    case 917340916:
                                                        if (str4.equals("A7000plus")) {
                                                            c = 't';
                                                            break;
                                                        }
                                                        break;
                                                    case 958008161:
                                                        if (str4.equals("j2xlteins")) {
                                                            c = 'u';
                                                            break;
                                                        }
                                                        break;
                                                    case 1060579533:
                                                        if (str4.equals("panell_d")) {
                                                            c = 'v';
                                                            break;
                                                        }
                                                        break;
                                                    case 1150207623:
                                                        if (str4.equals("LS-5017")) {
                                                            c = 'w';
                                                            break;
                                                        }
                                                        break;
                                                    case 1176899427:
                                                        if (str4.equals("itel_S41")) {
                                                            c = 'x';
                                                            break;
                                                        }
                                                        break;
                                                    case 1280332038:
                                                        if (str4.equals("hwALE-H")) {
                                                            c = 'y';
                                                            break;
                                                        }
                                                        break;
                                                    case 1306947716:
                                                        if (str4.equals("EverStar_S")) {
                                                            c = GMTDateParser.ZONE;
                                                            break;
                                                        }
                                                        break;
                                                    case 1349174697:
                                                        if (str4.equals("htc_e56ml_dtul")) {
                                                            c = '{';
                                                            break;
                                                        }
                                                        break;
                                                    case 1522194893:
                                                        if (str4.equals("woods_f")) {
                                                            c = '|';
                                                            break;
                                                        }
                                                        break;
                                                    case 1691543273:
                                                        if (str4.equals("CPH1609")) {
                                                            c = '}';
                                                            break;
                                                        }
                                                        break;
                                                    case 1691544261:
                                                        if (str4.equals("CPH1715")) {
                                                            c = '~';
                                                            break;
                                                        }
                                                        break;
                                                    case 1709443163:
                                                        if (str4.equals("iball8735_9806")) {
                                                            c = 127;
                                                            break;
                                                        }
                                                        break;
                                                    case 1865889110:
                                                        if (str4.equals("santoni")) {
                                                            c = 128;
                                                            break;
                                                        }
                                                        break;
                                                    case 1906253259:
                                                        if (str4.equals("PB2-670M")) {
                                                            c = 129;
                                                            break;
                                                        }
                                                        break;
                                                    case 1977196784:
                                                        if (str4.equals("Infinix-X572")) {
                                                            c = 130;
                                                            break;
                                                        }
                                                        break;
                                                    case 2006372676:
                                                        if (str4.equals("BRAVIA_ATV3_4K")) {
                                                            c = 131;
                                                            break;
                                                        }
                                                        break;
                                                    case 2019281702:
                                                        if (str4.equals("DM-01K")) {
                                                            c = 132;
                                                            break;
                                                        }
                                                        break;
                                                    case 2029784656:
                                                        if (str4.equals("HWBLN-H")) {
                                                            c = 133;
                                                            break;
                                                        }
                                                        break;
                                                    case 2030379515:
                                                        if (str4.equals("HWCAM-H")) {
                                                            c = 134;
                                                            break;
                                                        }
                                                        break;
                                                    case 2033393791:
                                                        if (str4.equals("ASUS_X00AD_2")) {
                                                            c = 135;
                                                            break;
                                                        }
                                                        break;
                                                    case 2047190025:
                                                        if (str4.equals("ELUGA_Note")) {
                                                            c = 136;
                                                            break;
                                                        }
                                                        break;
                                                    case 2047252157:
                                                        if (str4.equals("ELUGA_Prim")) {
                                                            c = 137;
                                                            break;
                                                        }
                                                        break;
                                                    case 2048319463:
                                                        if (str4.equals("HWVNS-H")) {
                                                            c = 138;
                                                            break;
                                                        }
                                                        break;
                                                    case 2048855701:
                                                        if (str4.equals("HWWAS-H")) {
                                                            c = 139;
                                                            break;
                                                        }
                                                        break;
                                                }
                                                switch (c) {
                                                    default:
                                                        if (str3.equals("JSN-L21")) {
                                                        }
                                                        break;
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 7:
                                                    case '\b':
                                                    case '\t':
                                                    case '\n':
                                                    case 11:
                                                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                                                    case '\r':
                                                    case 14:
                                                    case 15:
                                                    case 16:
                                                    case 17:
                                                    case 18:
                                                    case 19:
                                                    case 20:
                                                    case 21:
                                                    case 22:
                                                    case 23:
                                                    case 24:
                                                    case 25:
                                                    case 26:
                                                    case 27:
                                                    case 28:
                                                    case 29:
                                                    case 30:
                                                    case 31:
                                                    case ' ':
                                                    case '!':
                                                    case '\"':
                                                    case '#':
                                                    case '$':
                                                    case '%':
                                                    case '&':
                                                    case '\'':
                                                    case '(':
                                                    case ')':
                                                    case '*':
                                                    case '+':
                                                    case ',':
                                                    case '-':
                                                    case '.':
                                                    case '/':
                                                    case '0':
                                                    case '1':
                                                    case '2':
                                                    case '3':
                                                    case '4':
                                                    case '5':
                                                    case '6':
                                                    case '7':
                                                    case '8':
                                                    case '9':
                                                    case ':':
                                                    case ';':
                                                    case '<':
                                                    case '=':
                                                    case '>':
                                                    case '?':
                                                    case '@':
                                                    case 'A':
                                                    case 'B':
                                                    case 'C':
                                                    case 'D':
                                                    case UCrop.REQUEST_CROP /* 69 */:
                                                    case 'F':
                                                    case 'G':
                                                    case 'H':
                                                    case 'I':
                                                    case 'J':
                                                    case 'K':
                                                    case 'L':
                                                    case 'M':
                                                    case 'N':
                                                    case 'O':
                                                    case 'P':
                                                    case 'Q':
                                                    case 'R':
                                                    case 'S':
                                                    case 'T':
                                                    case 'U':
                                                    case 'V':
                                                    case 'W':
                                                    case 'X':
                                                    case 'Y':
                                                    case 'Z':
                                                    case '[':
                                                    case '\\':
                                                    case ']':
                                                    case '^':
                                                    case '_':
                                                    case UCrop.RESULT_ERROR /* 96 */:
                                                    case 'a':
                                                    case 'b':
                                                    case 'c':
                                                    case 'd':
                                                    case 'e':
                                                    case 'f':
                                                    case 'g':
                                                    case 'h':
                                                    case 'i':
                                                    case 'j':
                                                    case 'k':
                                                    case 'l':
                                                    case 'm':
                                                    case 'n':
                                                    case 'o':
                                                    case 'p':
                                                    case 'q':
                                                    case 'r':
                                                    case 's':
                                                    case 't':
                                                    case 'u':
                                                    case 'v':
                                                    case 'w':
                                                    case 'x':
                                                    case 'y':
                                                    case 'z':
                                                    case ControlFramesKt.MAX_CLOSE_REASON_MESSAGE_SIZE /* 123 */:
                                                    case '|':
                                                    case ControlFramesKt.MAX_CONTROL_FRAME_PAYLOAD_SIZE /* 125 */:
                                                    case '~':
                                                    case 127:
                                                    case 128:
                                                    case 129:
                                                    case 130:
                                                    case 131:
                                                    case 132:
                                                    case 133:
                                                    case 134:
                                                    case 135:
                                                    case 136:
                                                    case 137:
                                                    case 138:
                                                    case 139:
                                                        z3 = true;
                                                        break;
                                                }
                                            }
                                            break;
                                        case false:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                            break;
                                    }
                                }
                                break;
                            case false:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                                break;
                        }
                        deviceNeedsSetOutputSurfaceWorkaround = z3;
                        evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return deviceNeedsSetOutputSurfaceWorkaround;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getCodecMaxInputSize$1(MediaCodecInfo mediaCodecInfo, Format format) {
        int i = format.width;
        int i2 = format.height;
        if (i != -1 && i2 != -1) {
            String str = format.sampleMimeType;
            str.getClass();
            char c = 1;
            if ("video/dolby-vision".equals(str)) {
                Pair codecProfileAndLevel = CodecSpecificDataUtil.getCodecProfileAndLevel(format);
                if (codecProfileAndLevel == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    }
                }
            }
            switch (str.hashCode()) {
                case -1664118616:
                    if (!str.equals("video/3gpp")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case -1662735862:
                    if (!str.equals("video/av01")) {
                    }
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1187890754:
                    if (str.equals("video/mp4v-es")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 3:
                case 5:
                    return ((i * i2) * 3) / 4;
                case 2:
                    return Math.max(2097152, ((i * i2) * 3) / 4);
                case 4:
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !mediaCodecInfo.secure)))) {
                        return ((Util.ceilDivide(i2, 16) * Util.ceilDivide(i, 16)) * 768) / 4;
                    }
                    break;
                case 6:
                    return ((i * i2) * 3) / 8;
            }
        }
        return -1;
    }

    public static List getDecoderInfos(Context context, Format format, boolean z, boolean z2) {
        List decoderInfos;
        String str = format.sampleMimeType;
        if (str == null) {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            return RegularImmutableList.EMPTY;
        }
        if ("video/dolby-vision".equals(str) && !LifecyclesKt.doesDisplaySupportDolbyVision(context)) {
            String alternativeCodecMimeType = MediaCodecUtil.getAlternativeCodecMimeType(format);
            if (alternativeCodecMimeType == null) {
                ImmutableList.Itr itr2 = ImmutableList.EMPTY_ITR;
                decoderInfos = RegularImmutableList.EMPTY;
            } else {
                decoderInfos = MediaCodecUtil.getDecoderInfos(alternativeCodecMimeType, z, z2);
            }
            if (!decoderInfos.isEmpty()) {
                return decoderInfos;
            }
        }
        return MediaCodecUtil.getDecoderInfosSoftMatch(format, z, z2);
    }

    public static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        int i = format.maxInputSize;
        List list = format.initializationData;
        if (i == -1) {
            return getCodecMaxInputSize$1(mediaCodecInfo, format);
        }
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return format.maxInputSize + length;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation canReuseCodec(MediaCodecInfo mediaCodecInfo, Format format, Format format2, boolean z) {
        int i;
        DecoderReuseEvaluation decoderReuseEvaluationCanReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        float f = format.frameRate;
        float f2 = format2.frameRate;
        int i2 = decoderReuseEvaluationCanReuseCodec.discardReasons;
        Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo = this.codecMaxValues;
        ac4Util$SyncFrameInfo.getClass();
        if (format2.width > ac4Util$SyncFrameInfo.sampleRate || format2.height > ac4Util$SyncFrameInfo.frameSize) {
            i2 |= 256;
        }
        if (getMaxInputSize(mediaCodecInfo, format2) > ac4Util$SyncFrameInfo.sampleCount) {
            i2 |= 64;
        }
        if (this.changeFrameRateStrategy != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!mediaCodecInfo.secure || !z))) {
            if (Math.abs((Math.max(f2, f) / Math.min(f2, f)) - Math.round(r10)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        return new DecoderReuseEvaluation(mediaCodecInfo.name, format, format2, i3 != 0 ? 0 : decoderReuseEvaluationCanReuseCodec.result, i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final MediaCodecDecoderException createDecoderException(IllegalStateException illegalStateException, MediaCodecInfo mediaCodecInfo) {
        Surface surface = this.displaySurface;
        MediaCodecVideoDecoderException mediaCodecVideoDecoderException = new MediaCodecVideoDecoderException(illegalStateException, mediaCodecInfo);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mediaCodecVideoDecoderException;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void enableMayRenderStartOfStream() {
        VideoSink videoSink = this.videoSink;
        if (videoSink == null) {
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            if (videoFrameReleaseControl.firstFrameState == 0) {
                videoFrameReleaseControl.firstFrameState = 1;
                return;
            }
            return;
        }
        int i = this.nextVideoSinkFirstFrameReleaseInstruction;
        if (i == 0 || i == 1) {
            this.nextVideoSinkFirstFrameReleaseInstruction = 0;
        } else {
            videoSink.allowReleaseFirstFrameBeforeStarted();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final int getCodecBufferFlags(DecoderInputBuffer decoderInputBuffer) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.scrubbingModeParameters == null && !this.tunneling) || decoderInputBuffer.timeUs >= this.lastResetPositionUs || isBufferProbablyLastSample(decoderInputBuffer)) ? 0 : 32;
        }
        return 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final float getCodecOperatingRateV23(float f, Format format, Format[] formatArr) {
        MediaCodecInfo mediaCodecInfo;
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f2 = format2.frameRate;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        float f3 = fMax == -1.0f ? -1.0f : fMax * f;
        if (this.scrubbingModeParameters == null || (mediaCodecInfo = this.codecInfo) == null) {
            return f3;
        }
        int i = format.width;
        int i2 = format.height;
        float f4 = -3.4028235E38f;
        if (mediaCodecInfo.isVideo) {
            float f5 = mediaCodecInfo.maxFrameRate;
            if (f5 != -3.4028235E38f && mediaCodecInfo.maxFrameRateWidth == i && mediaCodecInfo.maxFrameRateHeight == i2) {
                f4 = f5;
            } else {
                f4 = 1024.0f;
                if (!mediaCodecInfo.isVideoSizeAndRateSupportedV21(1024.0d, i, i2)) {
                    float f6 = CropImageView.DEFAULT_ASPECT_RATIO;
                    while (true) {
                        float f7 = f4 - f6;
                        if (Math.abs(f7) <= 5.0f) {
                            break;
                        }
                        float f8 = (f7 / 2.0f) + f6;
                        if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(f8, i, i2)) {
                            f6 = f8;
                        } else {
                            f4 = f8;
                        }
                    }
                    f4 = f6;
                }
                mediaCodecInfo.maxFrameRate = f4;
                mediaCodecInfo.maxFrameRateWidth = i;
                mediaCodecInfo.maxFrameRateHeight = i2;
            }
        }
        return f3 != -1.0f ? Math.max(f3, f4) : f4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0132, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0135, code lost:
    
        r15 = r9;
     */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final QuantizerWu getMediaCodecConfiguration(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f) {
        ColorInfo colorInfo;
        int i;
        Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo;
        Point point;
        int i2;
        int i3;
        char c;
        boolean z;
        Pair codecProfileAndLevel;
        int codecMaxInputSize$1;
        String str = mediaCodecInfo.codecMimeType;
        Format[] formatArr = this.streamFormats;
        formatArr.getClass();
        int i4 = format.width;
        float f2 = format.frameRate;
        ColorInfo colorInfo2 = format.colorInfo;
        int i5 = format.height;
        int maxInputSize = getMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (maxInputSize != -1 && (codecMaxInputSize$1 = getCodecMaxInputSize$1(mediaCodecInfo, format)) != -1) {
                maxInputSize = Math.min((int) (maxInputSize * 1.5f), codecMaxInputSize$1);
            }
            ac4Util$SyncFrameInfo = new Ac4Util$SyncFrameInfo(i4, i5, maxInputSize);
            colorInfo = colorInfo2;
            i = i5;
        } else {
            int length = formatArr.length;
            int iMax = i4;
            int iMax2 = i5;
            int i6 = 0;
            boolean z2 = false;
            while (i6 < length) {
                Format format2 = formatArr[i6];
                Format[] formatArr2 = formatArr;
                if (colorInfo2 != null && format2.colorInfo == null) {
                    Format.Builder builderBuildUpon = format2.buildUpon();
                    builderBuildUpon.colorInfo = colorInfo2;
                    format2 = new Format(builderBuildUpon);
                }
                DecoderReuseEvaluation decoderReuseEvaluationCanReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
                int i7 = length;
                int i8 = format2.height;
                if (decoderReuseEvaluationCanReuseCodec.result != 0) {
                    int i9 = format2.width;
                    i3 = i6;
                    c = 65535;
                    z2 |= i9 == -1 || i8 == -1;
                    iMax = Math.max(iMax, i9);
                    iMax2 = Math.max(iMax2, i8);
                    maxInputSize = Math.max(maxInputSize, getMaxInputSize(mediaCodecInfo, format2));
                } else {
                    i3 = i6;
                    c = 65535;
                }
                length = i7;
                i6 = i3 + 1;
                formatArr = formatArr2;
            }
            if (z2) {
                Log.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z3 = i5 > i4;
                int i10 = z3 ? i5 : i4;
                boolean z4 = z3;
                int i11 = z3 ? i4 : i5;
                float f3 = i11 / i10;
                int i12 = 0;
                while (true) {
                    colorInfo = colorInfo2;
                    if (i12 >= 9) {
                        break;
                    }
                    int i13 = STANDARD_LONG_EDGE_VIDEO_PX[i12];
                    int i14 = i12;
                    int i15 = (int) (i13 * f3);
                    if (i13 <= i10 || i15 <= i11) {
                        break;
                    }
                    if (!z4) {
                        i15 = i13;
                    }
                    if (!z4) {
                        i13 = i15;
                    }
                    int i16 = i11;
                    MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.capabilities.getVideoCapabilities();
                    if (videoCapabilities == null) {
                        i2 = i10;
                        point = null;
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        i2 = i10;
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(Util.ceilDivide(i15, widthAlignment) * widthAlignment, Util.ceilDivide(i13, heightAlignment) * heightAlignment);
                    }
                    if (point != null) {
                        i = i5;
                        if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(f2, point.x, point.y)) {
                            break;
                        }
                    } else {
                        i = i5;
                    }
                    i12 = i14 + 1;
                    i5 = i;
                    colorInfo2 = colorInfo;
                    i11 = i16;
                    i10 = i2;
                }
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    Format.Builder builderBuildUpon2 = format.buildUpon();
                    builderBuildUpon2.width = iMax;
                    builderBuildUpon2.height = iMax2;
                    maxInputSize = Math.max(maxInputSize, getCodecMaxInputSize$1(mediaCodecInfo, new Format(builderBuildUpon2)));
                    Log.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            } else {
                colorInfo = colorInfo2;
                i = i5;
            }
            ac4Util$SyncFrameInfo = new Ac4Util$SyncFrameInfo(iMax, iMax2, maxInputSize);
        }
        this.codecMaxValues = ac4Util$SyncFrameInfo;
        int i17 = this.tunneling ? this.tunnelingAudioSessionId : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i4);
        mediaFormat.setInteger("height", i);
        Log.setCsdBuffers(mediaFormat, format.initializationData);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        Log.maybeSetInteger(mediaFormat, "rotation-degrees", format.rotationDegrees);
        if (colorInfo != null) {
            ColorInfo colorInfo3 = colorInfo;
            Log.maybeSetInteger(mediaFormat, "color-transfer", colorInfo3.colorTransfer);
            Log.maybeSetInteger(mediaFormat, "color-standard", colorInfo3.colorSpace);
            Log.maybeSetInteger(mediaFormat, "color-range", colorInfo3.colorRange);
            byte[] bArr = colorInfo3.hdrStaticInfo;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(format.sampleMimeType) && (codecProfileAndLevel = CodecSpecificDataUtil.getCodecProfileAndLevel(format)) != null) {
            Log.maybeSetInteger(mediaFormat, "profile", ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", ac4Util$SyncFrameInfo.sampleRate);
        mediaFormat.setInteger("max-height", ac4Util$SyncFrameInfo.frameSize);
        Log.maybeSetInteger(mediaFormat, "max-input-size", ac4Util$SyncFrameInfo.sampleCount);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.deviceNeedsNoPostProcessWorkaround) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i17 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i17);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.rendererPriority));
        }
        applyCodecParametersToMediaFormat(mediaFormat);
        Surface surfaceForCodec = getSurfaceForCodec(mediaCodecInfo);
        if (this.videoSink != null && !Util.isFrameDropAllowedOnSurfaceInput(this.context)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new QuantizerWu(mediaCodecInfo, mediaFormat, format, surfaceForCodec, mediaCrypto, (LoudnessCodecController) null);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface getSurfaceForCodec(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        boolean z;
        PlaceholderSurface.PlaceholderSurfaceThread placeholderSurfaceThread;
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            return videoSink.getInputSurface();
        }
        Surface surface = this.displaySurface;
        if (surface != null) {
            return surface;
        }
        PlaceholderSurface placeholderSurface = null;
        if (Build.VERSION.SDK_INT >= 35 && mediaCodecInfo.detachedSurfaceSupported) {
            return null;
        }
        UtilsKt.checkState(shouldUsePlaceholderSurface(mediaCodecInfo));
        PlaceholderSurface placeholderSurface2 = this.placeholderSurface;
        if (placeholderSurface2 != null && placeholderSurface2.secure != mediaCodecInfo.secure) {
            if (placeholderSurface2 != null) {
                placeholderSurface2.release();
                this.placeholderSurface = null;
            } else {
                placeholderSurface = placeholderSurface2;
            }
            placeholderSurface2 = placeholderSurface;
        }
        if (placeholderSurface2 != null) {
            return placeholderSurface2;
        }
        boolean z2 = mediaCodecInfo.secure;
        boolean z3 = false;
        if (z2) {
            if (!PlaceholderSurface.isSecureSupported()) {
                z = false;
            }
            UtilsKt.checkState(z);
            placeholderSurfaceThread = new PlaceholderSurface.PlaceholderSurfaceThread("ExoPlayer:PlaceholderSurface");
            int i = !z2 ? PlaceholderSurface.secureMode : 0;
            placeholderSurfaceThread.start();
            Handler handler = new Handler(placeholderSurfaceThread.getLooper(), placeholderSurfaceThread);
            placeholderSurfaceThread.handler = handler;
            placeholderSurfaceThread.eglSurfaceTexture = new EGLSurfaceTexture(handler);
            synchronized (placeholderSurfaceThread) {
                placeholderSurfaceThread.handler.obtainMessage(1, i, 0).sendToTarget();
                while (placeholderSurfaceThread.surface == null && placeholderSurfaceThread.initException == null && placeholderSurfaceThread.initError == null) {
                    try {
                        placeholderSurfaceThread.wait();
                    } catch (InterruptedException unused) {
                        z3 = true;
                    }
                }
            }
            if (z3) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = placeholderSurfaceThread.initException;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = placeholderSurfaceThread.initError;
            if (error != null) {
                throw error;
            }
            PlaceholderSurface placeholderSurface3 = placeholderSurfaceThread.surface;
            placeholderSurface3.getClass();
            this.placeholderSurface = placeholderSurface3;
            return placeholderSurface3;
        }
        int i2 = PlaceholderSurface.secureMode;
        z = true;
        UtilsKt.checkState(z);
        placeholderSurfaceThread = new PlaceholderSurface.PlaceholderSurfaceThread("ExoPlayer:PlaceholderSurface");
        if (!z2) {
        }
        placeholderSurfaceThread.start();
        Handler handler2 = new Handler(placeholderSurfaceThread.getLooper(), placeholderSurfaceThread);
        placeholderSurfaceThread.handler = handler2;
        placeholderSurfaceThread.eglSurfaceTexture = new EGLSurfaceTexture(handler2);
        synchronized (placeholderSurfaceThread) {
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void handleInputBufferSupplementalData(DecoderInputBuffer decoderInputBuffer) {
        if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
            ByteBuffer byteBuffer = decoderInputBuffer.supplementalData;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        MediaCodecAdapter mediaCodecAdapter = this.codec;
                        mediaCodecAdapter.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        mediaCodecAdapter.setParameters(bundle);
                    }
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void handleMessage(int i, Object obj) {
        if (i == 1) {
            setOutput(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            VideoFrameMetadataListener videoFrameMetadataListener = (VideoFrameMetadataListener) obj;
            this.frameMetadataListener = videoFrameMetadataListener;
            VideoSink videoSink = this.videoSink;
            if (videoSink != null) {
                videoSink.setVideoFrameMetadataListener(videoFrameMetadataListener);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.tunnelingAudioSessionId != iIntValue) {
                this.tunnelingAudioSessionId = iIntValue;
                if (this.tunneling) {
                    releaseCodec();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.scalingMode = iIntValue2;
            MediaCodecAdapter mediaCodecAdapter = this.codec;
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.setVideoScalingMode(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.changeFrameRateStrategy = iIntValue3;
            VideoSink videoSink2 = this.videoSink;
            if (videoSink2 != null) {
                videoSink2.setChangeFrameRateStrategy(iIntValue3);
                return;
            }
            VideoFrameReleaseHelper videoFrameReleaseHelper = this.videoFrameReleaseControl.frameReleaseHelper;
            if (videoFrameReleaseHelper.changeFrameRateStrategy == iIntValue3) {
                return;
            }
            videoFrameReleaseHelper.changeFrameRateStrategy = iIntValue3;
            videoFrameReleaseHelper.updateSurfacePlaybackFrameRate(true);
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(VideoFrameProcessor.REDRAW)) {
                VideoSink videoSink3 = this.videoSink;
                if (videoSink3 == null || !videoSink3.isInitialized()) {
                    return;
                }
                this.videoSink.redraw();
                return;
            }
            this.videoEffects = list;
            VideoSink videoSink4 = this.videoSink;
            if (videoSink4 != null) {
                videoSink4.setVideoEffects(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            Size size = (Size) obj;
            if (size.width == 0 || size.height == 0) {
                return;
            }
            this.outputResolution = size;
            VideoSink videoSink5 = this.videoSink;
            if (videoSink5 != null) {
                Surface surface = this.displaySurface;
                surface.getClass();
                videoSink5.setOutputSurfaceInfo(surface, size);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.rendererPriority = ((Integer) obj).intValue();
                MediaCodecAdapter mediaCodecAdapter2 = this.codec;
                if (mediaCodecAdapter2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.rendererPriority));
                    mediaCodecAdapter2.setParameters(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.displaySurface;
                setOutput(null);
                obj.getClass();
                ((MediaCodecVideoRenderer) obj).handleMessage(1, surface2);
                break;
            case 18:
                boolean z = this.scrubbingModeParameters != null;
                ScrubbingModeParameters scrubbingModeParameters = (ScrubbingModeParameters) obj;
                this.scrubbingModeParameters = scrubbingModeParameters;
                if (z != (scrubbingModeParameters != null)) {
                    updateCodecOperatingRate(this.codecInputFormat);
                    break;
                }
                break;
            default:
                super.handleMessage(i, obj);
                break;
        }
    }

    public final boolean hasSurfaceForCodec(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        if (this.videoSink != null) {
            return true;
        }
        Surface surface = this.displaySurface;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && mediaCodecInfo.detachedSurfaceSupported) || shouldUsePlaceholderSurface(mediaCodecInfo);
        }
        return true;
    }

    public final boolean isBufferProbablyLastSample(DecoderInputBuffer decoderInputBuffer) {
        if (hasReadStreamToEnd() || decoderInputBuffer.getFlag(536870912)) {
            return true;
        }
        long j = this.periodDurationUs;
        return j == -9223372036854775807L || j - (decoderInputBuffer.timeUs - this.outputStreamInfo.streamOffsetUs) <= 100000;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isEnded() {
        if (!this.outputStreamEnded) {
            return false;
        }
        VideoSink videoSink = this.videoSink;
        return videoSink == null || videoSink.isEnded();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isReady() {
        boolean z;
        boolean zIsReady;
        if (this.inputFormat == null) {
            z = false;
        } else {
            if (hasReadStreamToEnd()) {
                zIsReady = this.streamIsFinal;
            } else {
                SampleStream sampleStream = this.stream;
                sampleStream.getClass();
                zIsReady = sampleStream.isReady();
            }
            if (!zIsReady && this.outputIndex < 0) {
                if (this.codecHotswapDeadlineMs != -9223372036854775807L) {
                    this.clock.getClass();
                    if (SystemClock.elapsedRealtime() < this.codecHotswapDeadlineMs) {
                    }
                }
                z = false;
            }
            z = true;
        }
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            return videoSink.isReady(z);
        }
        if (z && (this.codec == null || this.tunneling)) {
            return true;
        }
        return this.videoFrameReleaseControl.isReady(z);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean maybeInitializeProcessingPipeline(Format format) throws ExoPlaybackException {
        VideoSink videoSink = this.videoSink;
        if (videoSink == null || videoSink.isInitialized()) {
            return true;
        }
        try {
            return this.videoSink.initialize(format);
        } catch (VideoSink.VideoSinkException e) {
            throw this.createRendererException(e, format, false, 7000);
        }
    }

    public final void maybeNotifyDroppedFrames() {
        if (this.droppedFrames > 0) {
            this.clock.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final long j = jElapsedRealtime - this.droppedFrameAccumulationStartTimeMs;
            final int i = this.droppedFrames;
            final AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ExoPlayerImpl.ComponentListener componentListener = audioRendererEventListener$EventDispatcher.listener;
                        String str = Util.DEVICE_DEBUG_INFO;
                        DefaultAnalyticsCollector defaultAnalyticsCollector = ExoPlayerImpl.this.analyticsCollector;
                        AnalyticsListener.EventTime eventTimeGenerateEventTime = defaultAnalyticsCollector.generateEventTime((MediaSource$MediaPeriodId) defaultAnalyticsCollector.mediaPeriodQueueTracker.moments);
                        defaultAnalyticsCollector.sendEvent(eventTimeGenerateEventTime, 1018, new UCropActivity$$ExternalSyntheticLambda1(eventTimeGenerateEventTime, i, j));
                    }
                });
            }
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = jElapsedRealtime;
        }
    }

    public final void maybeSetupTunnelingForFirstFrame() {
        MediaCodecAdapter mediaCodecAdapter;
        if (this.tunneling && (mediaCodecAdapter = this.codec) != null) {
            this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListener(mediaCodecAdapter);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                mediaCodecAdapter.setParameters(bundle);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecError(Exception exc) {
        Log.e("MediaCodecVideoRenderer", "Video codec error", exc);
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, (Object) exc, (byte) 1));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecInitialized(long j, long j2, String str) {
        String str2;
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            str2 = str;
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, str2, j, j2));
        } else {
            str2 = str;
        }
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str2);
        androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = this.codecInfo;
        mediaCodecInfo.getClass();
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(mediaCodecInfo.mimeType)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = mediaCodecInfo.capabilities.profileLevels;
            if (codecProfileLevelArr == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (codecProfileLevelArr[i].profile == 16384) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.codecHandlesHdr10PlusOutOfBandMetadata = z;
        maybeSetupTunnelingForFirstFrame();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecParametersChanged(CodecParameters codecParameters) {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new TransactionExecutor$$ExternalSyntheticLambda0((Object) audioRendererEventListener$EventDispatcher, (Object) codecParameters, (byte) 1));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onCodecReleased(String str) {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, (Object) str, (byte) 2));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void onDisabled() {
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        this.reportedVideoSize = null;
        this.periodDurationUs = -9223372036854775807L;
        maybeSetupTunnelingForFirstFrame();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        this.tunnelingOnFrameRenderedListener = null;
        this.isFlushRequired = true;
        byte b = 3;
        try {
            super.onDisabled();
            DecoderCounters decoderCounters = this.decoderCounters;
            audioRendererEventListener$EventDispatcher.getClass();
            synchronized (decoderCounters) {
            }
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new TransactionExecutor$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, decoderCounters, b));
            }
            audioRendererEventListener$EventDispatcher.videoSizeChanged(VideoSize.UNKNOWN);
        } catch (Throwable th) {
            DecoderCounters decoderCounters2 = this.decoderCounters;
            audioRendererEventListener$EventDispatcher.getClass();
            synchronized (decoderCounters2) {
                Handler handler2 = audioRendererEventListener$EventDispatcher.handler;
                if (handler2 != null) {
                    handler2.post(new TransactionExecutor$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, decoderCounters2, b));
                }
                audioRendererEventListener$EventDispatcher.videoSizeChanged(VideoSize.UNKNOWN);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.media3.exoplayer.video.MediaCodecVideoRenderer$1] */
    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onEnabled(boolean z, boolean z2) {
        VideoSink videoSink;
        this.decoderCounters = new DecoderCounters();
        RendererConfiguration rendererConfiguration = this.configuration;
        rendererConfiguration.getClass();
        boolean z3 = rendererConfiguration.tunneling;
        UtilsKt.checkState((z3 && this.tunnelingAudioSessionId == 0) ? false : true);
        if (this.tunneling != z3) {
            this.tunneling = z3;
            releaseCodec();
        }
        DecoderCounters decoderCounters = this.decoderCounters;
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, (Object) decoderCounters, (byte) 4));
        }
        boolean z4 = this.hasSetVideoSink;
        VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
        if (!z4) {
            if (this.videoEffects != null && this.videoSink == null) {
                PlaybackVideoGraphWrapper.Builder builder = new PlaybackVideoGraphWrapper.Builder(this.context, videoFrameReleaseControl);
                builder.enablePlaylistMode = true;
                long j = this.minEarlyUsToDropDecoderInput;
                builder.lateThresholdToDropInputUs = j != -9223372036854775807L ? -j : -9223372036854775807L;
                androidx.media3.common.util.SystemClock systemClock = this.clock;
                systemClock.getClass();
                builder.clock = systemClock;
                UtilsKt.checkState(!builder.built);
                if (builder.videoGraphFactory == null) {
                    builder.videoGraphFactory = new PlaybackVideoGraphWrapper.ReflectiveSingleInputVideoGraphFactory();
                }
                PlaybackVideoGraphWrapper playbackVideoGraphWrapper = new PlaybackVideoGraphWrapper(builder);
                builder.built = true;
                if (1 >= playbackVideoGraphWrapper.totalVideoInputCount) {
                    playbackVideoGraphWrapper.totalVideoInputCount = 1;
                }
                SparseArray sparseArray = playbackVideoGraphWrapper.inputVideoSinks;
                if (sparseArray.indexOfKey(0) >= 0) {
                    videoSink = (VideoSink) sparseArray.get(0);
                } else {
                    PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink = playbackVideoGraphWrapper.new InputVideoSink(playbackVideoGraphWrapper.context);
                    playbackVideoGraphWrapper.listeners.add(inputVideoSink);
                    sparseArray.put(0, inputVideoSink);
                    videoSink = inputVideoSink;
                }
                this.videoSink = videoSink;
            }
            this.hasSetVideoSink = true;
        }
        VideoSink videoSink2 = this.videoSink;
        if (videoSink2 == 0) {
            androidx.media3.common.util.SystemClock systemClock2 = this.clock;
            systemClock2.getClass();
            videoFrameReleaseControl.clock = systemClock2;
            videoFrameReleaseControl.onStreamChanged(!z2 ? 1 : 0);
            return;
        }
        videoSink2.setListener(new VideoSink.Listener() { // from class: androidx.media3.exoplayer.video.MediaCodecVideoRenderer.1
            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            public final void onFirstFrameRendered() {
                MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
                Surface surface = mediaCodecVideoRenderer.displaySurface;
                if (surface != null) {
                    AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher2 = mediaCodecVideoRenderer.eventDispatcher;
                    Handler handler2 = audioRendererEventListener$EventDispatcher2.handler;
                    if (handler2 != null) {
                        handler2.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(audioRendererEventListener$EventDispatcher2, surface, SystemClock.elapsedRealtime()));
                    }
                    mediaCodecVideoRenderer.haveReportedFirstFrameRenderedForCurrentSurface = true;
                }
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            public final void onFrameAvailableForRendering() {
                ExoPlayerImplInternal.AnonymousClass1 anonymousClass1 = MediaCodecVideoRenderer.this.wakeupListener;
                if (anonymousClass1 != null) {
                    anonymousClass1.onWakeup();
                }
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            public final void onFrameDropped() {
                MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
                if (mediaCodecVideoRenderer.displaySurface != null) {
                    mediaCodecVideoRenderer.updateDroppedBufferCounters(0, 1);
                }
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            public final void onVideoSizeChanged(VideoSize videoSize) {
            }
        });
        VideoFrameMetadataListener videoFrameMetadataListener = this.frameMetadataListener;
        if (videoFrameMetadataListener != null) {
            this.videoSink.setVideoFrameMetadataListener(videoFrameMetadataListener);
        }
        if (this.displaySurface != null && !this.outputResolution.equals(Size.UNKNOWN)) {
            this.videoSink.setOutputSurfaceInfo(this.displaySurface, this.outputResolution);
        }
        this.videoSink.setChangeFrameRateStrategy(this.changeFrameRateStrategy);
        this.videoSink.setPlaybackSpeed(this.currentPlaybackSpeed);
        List list = this.videoEffects;
        if (list != null) {
            this.videoSink.setVideoEffects(list);
        }
        this.nextVideoSinkFirstFrameReleaseInstruction = !z2 ? 1 : 0;
        this.experimentalEnableProcessedStreamChangedAtStart = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation onInputFormatChanged(WeakCache weakCache) {
        DecoderReuseEvaluation decoderReuseEvaluationOnInputFormatChanged = super.onInputFormatChanged(weakCache);
        Format format = (Format) weakCache.referenceQueue;
        format.getClass();
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        Handler handler = audioRendererEventListener$EventDispatcher.handler;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher, format, decoderReuseEvaluationOnInputFormatChanged));
        }
        VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster = this.videoFrameReleaseEarlyTimeForecaster;
        if (videoFrameReleaseEarlyTimeForecaster != null) {
            videoFrameReleaseEarlyTimeForecaster.reset();
        }
        return decoderReuseEvaluationOnInputFormatChanged;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onOutputFormatChanged(Format format, MediaFormat mediaFormat) {
        int integer;
        int i;
        MediaCodecAdapter mediaCodecAdapter = this.codec;
        if (mediaCodecAdapter != null) {
            mediaCodecAdapter.setVideoScalingMode(this.scalingMode);
        }
        if (this.tunneling) {
            i = format.width;
            integer = format.height;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i = integer2;
        }
        float f = format.pixelWidthHeightRatio;
        int i2 = format.rotationDegrees;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.decodedVideoSize = new VideoSize(f, i, integer);
        VideoSink videoSink = this.videoSink;
        if (videoSink == null || !this.pendingVideoSinkInputStreamChange) {
            this.videoFrameReleaseControl.setFrameRate(format.frameRate);
        } else {
            Format.Builder builderBuildUpon = format.buildUpon();
            builderBuildUpon.width = i;
            builderBuildUpon.height = integer;
            builderBuildUpon.pixelWidthHeightRatio = f;
            Format format2 = new Format(builderBuildUpon);
            int i4 = this.nextVideoSinkFirstFrameReleaseInstruction;
            List list = this.videoEffects;
            if (list == null) {
                ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                list = RegularImmutableList.EMPTY;
            }
            videoSink.onInputStreamChanged(format2, this.outputStreamInfo.startPositionUs, i4, list);
            this.nextVideoSinkFirstFrameReleaseInstruction = 2;
        }
        this.pendingVideoSinkInputStreamChange = false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void onPositionReset(long j, boolean z, boolean z2) {
        VideoSink videoSink = this.videoSink;
        if (videoSink != null && !z) {
            videoSink.flush(true);
        }
        if (z2) {
            this.lastResetToKeyFramePositionUs = j;
        }
        super.onPositionReset(j, z, z2);
        VideoSink videoSink2 = this.videoSink;
        VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
        if (videoSink2 == null) {
            videoFrameReleaseControl.frameReleaseHelper.resetAdjustment();
            videoFrameReleaseControl.lastPresentationTimeUs = -9223372036854775807L;
            videoFrameReleaseControl.initialPositionUs = -9223372036854775807L;
            videoFrameReleaseControl.firstFrameState = Math.min(videoFrameReleaseControl.firstFrameState, 1);
            videoFrameReleaseControl.joiningDeadlineMs = -9223372036854775807L;
            videoFrameReleaseControl.frameReadyWithoutSurface = false;
        }
        VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster = this.videoFrameReleaseEarlyTimeForecaster;
        if (videoFrameReleaseEarlyTimeForecaster != null) {
            videoFrameReleaseEarlyTimeForecaster.reset();
        }
        if (z) {
            VideoSink videoSink3 = this.videoSink;
            if (videoSink3 != null) {
                videoSink3.join(false);
            } else {
                videoFrameReleaseControl.join(false);
            }
        }
        maybeSetupTunnelingForFirstFrame();
        this.consecutiveDroppedFrameCount = 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onProcessedOutputBuffer$1(long j) {
        super.onProcessedOutputBuffer$1(j);
        if (this.tunneling) {
            return;
        }
        this.buffersInCodecCount--;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onProcessedStreamChange() {
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            videoSink.signalEndOfCurrentInputStream();
            long j = this.startPositionUs;
            if (j == -9223372036854775807L) {
                j = this.outputStreamInfo.startPositionUs;
                this.startPositionUs = j;
            }
            this.videoSink.setBufferTimestampAdjustmentUs(-j);
        } else {
            this.videoFrameReleaseControl.onStreamChanged(2);
        }
        this.pendingVideoSinkInputStreamChange = true;
        maybeSetupTunnelingForFirstFrame();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        CallbackWrapper callbackWrapper = this.av1SampleDependencyParser;
        if (callbackWrapper != null) {
            androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = this.codecInfo;
            mediaCodecInfo.getClass();
            if (mediaCodecInfo.mimeType.equals("video/av01") && decoderInputBuffer.getFlag(1) && (byteBuffer = decoderInputBuffer.data) != null) {
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, iPosition + CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION));
                ByteBuffer byteBuffer2 = (ByteBuffer) callbackWrapper.mCallback;
                byteBuffer2.clear();
                byteBuffer2.put(byteBuffer);
                byteBuffer2.flip();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }
        this.consecutiveDroppedInputBufferCount = 0;
        int codecBufferFlags = getCodecBufferFlags(decoderInputBuffer);
        if ((Build.VERSION.SDK_INT < 34 || (codecBufferFlags & 32) == 0) && !this.tunneling) {
            this.buffersInCodecCount++;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onRelease() {
        VideoSink videoSink = this.videoSink;
        if (videoSink == null || !this.ownsVideoSink) {
            return;
        }
        videoSink.release();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onReset() {
        try {
            try {
                this.bypassEnabled = false;
                resetBypassState();
                releaseCodec();
                DrmSession drmSession = this.sourceDrmSession;
                if (drmSession != null) {
                    drmSession.release(null);
                }
                this.sourceDrmSession = null;
            } catch (Throwable th) {
                DrmSession drmSession2 = this.sourceDrmSession;
                if (drmSession2 != null) {
                    drmSession2.release(null);
                }
                this.sourceDrmSession = null;
                throw th;
            }
        } finally {
            this.hasSetVideoSink = false;
            this.startPositionUs = -9223372036854775807L;
            PlaceholderSurface placeholderSurface = this.placeholderSurface;
            if (placeholderSurface != null) {
                placeholderSurface.release();
                this.placeholderSurface = null;
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onStarted() {
        this.droppedFrames = 0;
        this.clock.getClass();
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.totalVideoFrameProcessingOffsetUs = 0L;
        this.videoFrameProcessingOffsetCount = 0;
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            videoSink.startRendering();
        } else {
            this.videoFrameReleaseControl.onStarted();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onStopped() {
        maybeNotifyDroppedFrames();
        int i = this.videoFrameProcessingOffsetCount;
        if (i != 0) {
            long j = this.totalVideoFrameProcessingOffsetUs;
            AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(i, j, audioRendererEventListener$EventDispatcher));
            }
            this.totalVideoFrameProcessingOffsetUs = 0L;
            this.videoFrameProcessingOffsetCount = 0;
        }
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            videoSink.stopRendering();
        } else {
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            videoFrameReleaseControl.started = false;
            videoFrameReleaseControl.joiningDeadlineMs = -9223372036854775807L;
            VideoFrameReleaseHelper videoFrameReleaseHelper = videoFrameReleaseControl.frameReleaseHelper;
            videoFrameReleaseHelper.started = false;
            VideoFrameReleaseHelper.VSyncSampler vSyncSampler = videoFrameReleaseHelper.vsyncSampler;
            if (vSyncSampler != null) {
                vSyncSampler.unregister();
            }
            videoFrameReleaseHelper.clearSurfaceFrameRate();
        }
        VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster = this.videoFrameReleaseEarlyTimeForecaster;
        if (videoFrameReleaseEarlyTimeForecaster != null) {
            videoFrameReleaseEarlyTimeForecaster.reset();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void onStreamChanged(Format[] formatArr, long j, long j2, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        super.onStreamChanged(formatArr, j, j2, mediaSource$MediaPeriodId);
        updatePeriodDurationUs(mediaSource$MediaPeriodId);
        VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster = this.videoFrameReleaseEarlyTimeForecaster;
        if (videoFrameReleaseEarlyTimeForecaster != null) {
            videoFrameReleaseEarlyTimeForecaster.reset();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onTimelineChanged() {
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = this.mediaPeriodId;
        if (mediaSource$MediaPeriodId != null) {
            updatePeriodDurationUs(mediaSource$MediaPeriodId);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean processOutputBuffer(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) {
        int i4;
        mediaCodecAdapter.getClass();
        long j4 = j3 - this.outputStreamInfo.streamOffsetUs;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.droppedDecoderInputBufferTimestamps;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j3) {
                break;
            }
            i5++;
            priorityQueue.poll();
        }
        updateDroppedBufferCounters(i5, 0);
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            if (!z || z2) {
                return videoSink.handleInputFrame(j3, new AnonymousClass2(mediaCodecAdapter, i, j4));
            }
            skipOutputBuffer(mediaCodecAdapter, i);
            return true;
        }
        int frameReleaseAction = this.videoFrameReleaseControl.getFrameReleaseAction(j3, j, j2, this.outputStreamInfo.startPositionUs, z, z2, this.videoFrameReleaseInfo);
        EocdRecord eocdRecord = this.videoFrameReleaseInfo;
        VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster = this.videoFrameReleaseEarlyTimeForecaster;
        if (videoFrameReleaseEarlyTimeForecaster != null && frameReleaseAction != 5 && frameReleaseAction != 4) {
            videoFrameReleaseEarlyTimeForecaster.onVideoFrameProcessed(j3, eocdRecord.entryCount);
        }
        if (frameReleaseAction == 0) {
            this.clock.getClass();
            long jNanoTime = System.nanoTime();
            VideoFrameMetadataListener videoFrameMetadataListener = this.frameMetadataListener;
            if (videoFrameMetadataListener != null) {
                videoFrameMetadataListener.onVideoFrameAboutToBeRendered(j4, jNanoTime, format, this.codecOutputMediaFormat);
            }
            renderOutputBufferV21(mediaCodecAdapter, i, jNanoTime);
            updateVideoFrameProcessingOffsetCounters(eocdRecord.entryCount);
            return true;
        }
        if (frameReleaseAction == 1) {
            long j5 = eocdRecord.centralDirectoryOffset;
            long j6 = eocdRecord.entryCount;
            if (j5 == this.lastFrameReleaseTimeNs) {
                skipOutputBuffer(mediaCodecAdapter, i);
            } else {
                VideoFrameMetadataListener videoFrameMetadataListener2 = this.frameMetadataListener;
                if (videoFrameMetadataListener2 != null) {
                    i4 = i;
                    videoFrameMetadataListener2.onVideoFrameAboutToBeRendered(j4, j5, format, this.codecOutputMediaFormat);
                } else {
                    i4 = i;
                }
                renderOutputBufferV21(mediaCodecAdapter, i4, j5);
            }
            updateVideoFrameProcessingOffsetCounters(j6);
            this.lastFrameReleaseTimeNs = j5;
            return true;
        }
        if (frameReleaseAction == 2) {
            Trace.beginSection("dropVideoBuffer");
            mediaCodecAdapter.releaseOutputBuffer(i);
            Trace.endSection();
            updateDroppedBufferCounters(0, 1);
            updateVideoFrameProcessingOffsetCounters(eocdRecord.entryCount);
            return true;
        }
        if (frameReleaseAction == 3) {
            skipOutputBuffer(mediaCodecAdapter, i);
            updateVideoFrameProcessingOffsetCounters(eocdRecord.entryCount);
            return true;
        }
        if (frameReleaseAction != 4 && frameReleaseAction != 5) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2(String.valueOf(frameReleaseAction));
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void render(long j, long j2) throws ExoPlaybackException {
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            try {
                videoSink.render(j, j2);
            } catch (VideoSink.VideoSinkException e) {
                throw createRendererException(e, e.format, false, 7001);
            }
        }
        super.render(j, j2);
    }

    public final void renderOutputBufferV21(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, j);
        Trace.endSection();
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        if (this.videoSink == null) {
            VideoSize videoSize = this.decodedVideoSize;
            boolean zEquals = videoSize.equals(VideoSize.UNKNOWN);
            AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
            if (!zEquals && !videoSize.equals(this.reportedVideoSize)) {
                this.reportedVideoSize = videoSize;
                audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize);
            }
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            boolean z = videoFrameReleaseControl.firstFrameState != 3;
            videoFrameReleaseControl.firstFrameState = 3;
            videoFrameReleaseControl.clock.getClass();
            videoFrameReleaseControl.lastReleaseRealtimeUs = Util.msToUs(SystemClock.elapsedRealtime());
            if (!z || (surface = this.displaySurface) == null) {
                return;
            }
            Handler handler = audioRendererEventListener$EventDispatcher.handler;
            if (handler != null) {
                handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(audioRendererEventListener$EventDispatcher, surface, SystemClock.elapsedRealtime()));
            }
            this.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void renderToEndOfStream() {
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            videoSink.signalEndOfCurrentInputStream();
        } else {
            long j = this.outputStreamInfo.lastBufferTimeUs;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void resetCodecStateForFlush() {
        super.resetCodecStateForFlush();
        this.droppedDecoderInputBufferTimestamps.clear();
        this.buffersInCodecCount = 0;
        this.consecutiveDroppedInputBufferCount = 0;
        this.isFlushRequired = false;
        CallbackWrapper callbackWrapper = this.av1SampleDependencyParser;
        if (callbackWrapper != null) {
            callbackWrapper.mExecutor = null;
            ByteBuffer byteBuffer = (ByteBuffer) callbackWrapper.mCallback;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    public final void setOutput(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.displaySurface;
        AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = this.eventDispatcher;
        if (surface2 == surface) {
            if (surface != null) {
                VideoSize videoSize = this.reportedVideoSize;
                if (videoSize != null) {
                    audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize);
                }
                Surface surface3 = this.displaySurface;
                if (surface3 == null || !this.haveReportedFirstFrameRenderedForCurrentSurface || (handler = audioRendererEventListener$EventDispatcher.handler) == null) {
                    return;
                }
                handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(audioRendererEventListener$EventDispatcher, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        this.displaySurface = surface;
        VideoSink videoSink = this.videoSink;
        VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
        if (videoSink == null) {
            videoFrameReleaseControl.setOutputSurface(surface);
        }
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        byte b = this.state;
        MediaCodecAdapter mediaCodecAdapter = this.codec;
        if (mediaCodecAdapter != null && this.videoSink == null) {
            androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = this.codecInfo;
            mediaCodecInfo.getClass();
            if (!hasSurfaceForCodec(mediaCodecInfo) || this.codecNeedsSetOutputSurfaceWorkaround) {
                releaseCodec();
                maybeInitCodecOrBypass();
            } else {
                Surface surfaceForCodec = getSurfaceForCodec(mediaCodecInfo);
                if (surfaceForCodec != null) {
                    mediaCodecAdapter.setOutputSurface(surfaceForCodec);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m();
                        return;
                    }
                    mediaCodecAdapter.detachOutputSurface();
                }
            }
        }
        if (surface != null) {
            VideoSize videoSize2 = this.reportedVideoSize;
            if (videoSize2 != null) {
                audioRendererEventListener$EventDispatcher.videoSizeChanged(videoSize2);
            }
        } else {
            this.reportedVideoSize = null;
            VideoSink videoSink2 = this.videoSink;
            if (videoSink2 != null) {
                videoSink2.clearOutputSurfaceInfo();
            }
        }
        if (b == 2) {
            VideoSink videoSink3 = this.videoSink;
            if (videoSink3 != null) {
                videoSink3.join(true);
            } else {
                videoFrameReleaseControl.join(true);
            }
        }
        maybeSetupTunnelingForFirstFrame();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void setPlaybackSpeed(float f, float f2) {
        super.setPlaybackSpeed(f, f2);
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            videoSink.setPlaybackSpeed(f);
        } else {
            this.videoFrameReleaseControl.setPlaybackSpeed(f);
        }
        VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster = this.videoFrameReleaseEarlyTimeForecaster;
        if (videoFrameReleaseEarlyTimeForecaster != null) {
            videoFrameReleaseEarlyTimeForecaster.setPlaybackSpeed(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013f  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean shouldDiscardDecoderInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        ObuParser$SequenceHeader obuParser$SequenceHeader;
        VorbisUtil$Mode vorbisUtil$Mode;
        boolean z = false;
        if (!isBufferProbablyLastSample(decoderInputBuffer)) {
            boolean z2 = decoderInputBuffer.timeUs < this.lastResetPositionUs;
            VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster = this.videoFrameReleaseEarlyTimeForecaster;
            if (videoFrameReleaseEarlyTimeForecaster != null) {
                long j = videoFrameReleaseEarlyTimeForecaster.lastFramePresentationTimeUs == -9223372036854775807L ? -9223372036854775807L : (long) (((r2 - r6) * videoFrameReleaseEarlyTimeForecaster.derivativeOfEarlyTime) + videoFrameReleaseEarlyTimeForecaster.lastFrameEarlyUs);
                boolean z3 = j != -9223372036854775807L && j < this.minEarlyUsToDropDecoderInput;
                if ((z2 || z3) && !decoderInputBuffer.getFlag(WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE)) {
                    if (!decoderInputBuffer.getFlag(67108864)) {
                        CallbackWrapper callbackWrapper = this.av1SampleDependencyParser;
                        if (callbackWrapper != null) {
                            ByteBuffer byteBuffer2 = (ByteBuffer) callbackWrapper.mCallback;
                            androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = this.codecInfo;
                            mediaCodecInfo.getClass();
                            if (mediaCodecInfo.mimeType.equals("video/av01") && (byteBuffer = decoderInputBuffer.data) != null) {
                                boolean z4 = z2 || this.consecutiveDroppedInputBufferCount <= 0;
                                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                                byteBufferAsReadOnlyBuffer.flip();
                                if (byteBuffer2.hasRemaining()) {
                                    callbackWrapper.updateSequenceHeaders(OpusUtil.split(byteBuffer2));
                                    byteBuffer2.position(byteBuffer2.limit());
                                }
                                ArrayList arrayListSplit = OpusUtil.split(byteBufferAsReadOnlyBuffer);
                                callbackWrapper.updateSequenceHeaders(arrayListSplit);
                                int size = arrayListSplit.size() - 1;
                                int i = 0;
                                while (size >= 0) {
                                    ObuParser$Obu obuParser$Obu = (ObuParser$Obu) arrayListSplit.get(size);
                                    int i2 = obuParser$Obu.type;
                                    if (i2 != 2 && i2 != 15) {
                                        if ((i2 == 3 && !z4) || ((i2 != 6 && i2 != 3) || (obuParser$SequenceHeader = (ObuParser$SequenceHeader) callbackWrapper.mExecutor) == null)) {
                                            break;
                                        }
                                        try {
                                            vorbisUtil$Mode = new VorbisUtil$Mode(obuParser$SequenceHeader, obuParser$Obu);
                                        } catch (ObuParser$NotYetImplementedException unused) {
                                            vorbisUtil$Mode = null;
                                        }
                                        if (vorbisUtil$Mode == null || vorbisUtil$Mode.blockFlag) {
                                            break;
                                        }
                                    }
                                    if (((ObuParser$Obu) arrayListSplit.get(size)).type == 6 || ((ObuParser$Obu) arrayListSplit.get(size)).type == 3) {
                                        i++;
                                    }
                                    size--;
                                }
                                int iLimit = (i > 1 || size + 1 >= 8) ? byteBufferAsReadOnlyBuffer.limit() : size >= 0 ? ((ObuParser$Obu) arrayListSplit.get(size)).payload.limit() : byteBufferAsReadOnlyBuffer.position();
                                if (iLimit == 0) {
                                    decoderInputBuffer.clear();
                                } else if (iLimit != byteBufferAsReadOnlyBuffer.limit()) {
                                    Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo = this.codecMaxValues;
                                    ac4Util$SyncFrameInfo.getClass();
                                    if (ac4Util$SyncFrameInfo.sampleCount + iLimit < byteBufferAsReadOnlyBuffer.capacity() && !decoderInputBuffer.getFlag(1073741824)) {
                                        ByteBuffer byteBuffer3 = decoderInputBuffer.data;
                                        byteBuffer3.getClass();
                                        byteBuffer3.position(iLimit);
                                    }
                                }
                            }
                        }
                        if (z) {
                            if (z2) {
                                this.decoderCounters.skippedInputBufferCount++;
                            } else {
                                this.droppedDecoderInputBufferTimestamps.add(Long.valueOf(decoderInputBuffer.timeUs));
                                this.consecutiveDroppedInputBufferCount++;
                            }
                        }
                        return z;
                    }
                    decoderInputBuffer.clear();
                    z = true;
                    if (z) {
                    }
                    return z;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean shouldFlushCodec() {
        boolean z;
        Format format = this.codecInputFormat;
        long j = this.periodDurationUs;
        if (j != -9223372036854775807L) {
            z = this.skippedFlushOffsetUs + (1 + j) > Long.MAX_VALUE - (this.outputStreamInfo.streamOffsetUs + j);
        }
        return this.scrubbingModeParameters == null || this.isFlushRequired || this.tunneling || (format != null && format.maxNumReorderSamples > 0) || z || this.outputStreamInfo.lastBufferTimeUs != -9223372036854775807L;
    }

    public final boolean shouldIgnoreFrame(long j, long j2, boolean z, boolean z2) {
        if (this.videoSink != null && this.ownsVideoSink) {
            j2 -= -this.startPositionUs;
        }
        if (j < -500000 && !z) {
            SampleStream sampleStream = this.stream;
            sampleStream.getClass();
            int iSkipData = sampleStream.skipData(j2 - this.streamOffsetUs);
            if (iSkipData != 0) {
                this.lastResetToKeyFramePositionUs = j2;
                DecoderCounters decoderCounters = this.decoderCounters;
                PriorityQueue priorityQueue = this.droppedDecoderInputBufferTimestamps;
                if (z2) {
                    int i = decoderCounters.skippedInputBufferCount + iSkipData;
                    decoderCounters.skippedInputBufferCount = i;
                    decoderCounters.skippedOutputBufferCount += this.buffersInCodecCount;
                    decoderCounters.skippedInputBufferCount = priorityQueue.size() + i;
                } else {
                    decoderCounters.droppedToKeyframeCount++;
                    updateDroppedBufferCounters(priorityQueue.size() + iSkipData, this.buffersInCodecCount);
                }
                if (this.codec != null) {
                    if (shouldReleaseCodecInsteadOfFlushing()) {
                        releaseCodec();
                        maybeInitCodecOrBypass();
                    } else if (shouldFlushCodec()) {
                        flushCodec();
                    } else {
                        this.hasSkippedFlushAndWaitingForQueueInputBuffer = true;
                    }
                }
                VideoSink videoSink = this.videoSink;
                if (videoSink != null) {
                    videoSink.flush(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean shouldInitCodec(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        return hasSurfaceForCodec(mediaCodecInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean shouldReleaseCodecInsteadOfFlushing() {
        androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = this.codecInfo;
        if (this.videoSink != null && mediaCodecInfo != null) {
            String str = mediaCodecInfo.name;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.shouldReleaseCodecInsteadOfFlushing();
    }

    public final boolean shouldUsePlaceholderSurface(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        if (this.tunneling || codecNeedsSetOutputSurfaceWorkaround(mediaCodecInfo.name)) {
            return false;
        }
        return !mediaCodecInfo.secure || PlaceholderSurface.isSecureSupported();
    }

    public final void skipOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i) {
        Trace.beginSection("skipVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i);
        Trace.endSection();
        this.decoderCounters.skippedOutputBufferCount++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final int supportsFormat$1(Format format) {
        boolean z;
        int i = 0;
        if (!MimeTypes.isVideo(format.sampleMimeType)) {
            return BaseRenderer.create(0, 0, 0, 0);
        }
        byte b = 1;
        boolean z2 = format.drmInitData != null;
        Context context = this.context;
        List decoderInfos = getDecoderInfos(context, format, z2, false);
        if (z2 && decoderInfos.isEmpty()) {
            decoderInfos = getDecoderInfos(context, format, false, false);
        }
        if (decoderInfos.isEmpty()) {
            return BaseRenderer.create(1, 0, 0, 0);
        }
        int i2 = format.cryptoType;
        if (i2 != 0 && i2 != 2) {
            return BaseRenderer.create(2, 0, 0, 0);
        }
        androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo = (androidx.media3.exoplayer.mediacodec.MediaCodecInfo) decoderInfos.get(0);
        boolean zIsFormatSupported = mediaCodecInfo.isFormatSupported(context, format);
        if (zIsFormatSupported) {
            z = true;
        } else {
            for (int i3 = 1; i3 < decoderInfos.size(); i3++) {
                androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo2 = (androidx.media3.exoplayer.mediacodec.MediaCodecInfo) decoderInfos.get(i3);
                if (mediaCodecInfo2.isFormatSupported(context, format)) {
                    z = false;
                    zIsFormatSupported = true;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
            z = true;
        }
        int i4 = zIsFormatSupported ? 4 : 3;
        int i5 = mediaCodecInfo.isSeamlessAdaptationSupported(format) ? 16 : 8;
        int i6 = mediaCodecInfo.hardwareAccelerated ? 64 : 0;
        int i7 = z ? 128 : 0;
        if ("video/dolby-vision".equals(format.sampleMimeType) && !LifecyclesKt.doesDisplaySupportDolbyVision(context)) {
            i7 = 256;
        }
        if (zIsFormatSupported) {
            List decoderInfos2 = getDecoderInfos(context, format, z2, true);
            if (!decoderInfos2.isEmpty()) {
                HashMap map = MediaCodecUtil.decoderInfosCache;
                ArrayList arrayList = new ArrayList(decoderInfos2);
                Collections.sort(arrayList, new ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0(b, new TextLinkScope$$ExternalSyntheticLambda10((Object) context, (Object) format, (byte) 5)));
                androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo3 = (androidx.media3.exoplayer.mediacodec.MediaCodecInfo) arrayList.get(0);
                if (mediaCodecInfo3.isFormatSupported(context, format) && mediaCodecInfo3.isSeamlessAdaptationSupported(format)) {
                    i = 32;
                }
            }
        }
        return i4 | i5 | i | i6 | i7;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean supportsResetPositionWithoutKeyFrameReset(long j) {
        if (this.largestQueuedPresentationTimeUs == -9223372036854775807L || j < this.lastResetToKeyFramePositionUs) {
            return false;
        }
        long j2 = this.lastProcessedOutputBufferTimeUs;
        return j2 == -9223372036854775807L || j > j2;
    }

    public final void updateDroppedBufferCounters(int i, int i2) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.droppedInputBufferCount += i;
        int i3 = i + i2;
        decoderCounters.droppedBufferCount += i3;
        this.droppedFrames += i3;
        int i4 = this.consecutiveDroppedFrameCount + i3;
        this.consecutiveDroppedFrameCount = i4;
        decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(i4, decoderCounters.maxConsecutiveDroppedBufferCount);
        byte b = this.maxDroppedFramesToNotify;
        if (b <= 0 || this.droppedFrames < b) {
            return;
        }
        maybeNotifyDroppedFrames();
    }

    public final void updatePeriodDurationUs(MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        Timeline timeline = this.timeline;
        if (timeline.isEmpty()) {
            this.periodDurationUs = -9223372036854775807L;
            return;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid);
        if (indexOfPeriod == -1) {
            this.periodDurationUs = -9223372036854775807L;
        } else {
            this.periodDurationUs = timeline.getPeriod(indexOfPeriod, new Timeline.Period(), false).durationUs;
        }
    }

    public final void updateVideoFrameProcessingOffsetCounters(long j) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.totalVideoFrameProcessingOffsetUs += j;
        decoderCounters.videoFrameProcessingOffsetCount++;
        this.totalVideoFrameProcessingOffsetUs += j;
        this.videoFrameProcessingOffsetCount++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final ArrayList getDecoderInfos(Format format, boolean z) {
        boolean z2 = this.tunneling;
        Context context = this.context;
        List decoderInfos = getDecoderInfos(context, format, z, z2);
        HashMap map = MediaCodecUtil.decoderInfosCache;
        ArrayList arrayList = new ArrayList(decoderInfos);
        Collections.sort(arrayList, new ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0((byte) 1, new TextLinkScope$$ExternalSyntheticLambda10((Object) context, (Object) format, (byte) 5)));
        return arrayList;
    }
}
