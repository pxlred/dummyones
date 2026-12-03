package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.compose.ui.platform.WeakCache;
import androidx.media3.common.Format;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.ExoPlayerImplInternal$$ExternalSyntheticLambda4;
import androidx.media3.exoplayer.image.BitmapFactoryImageDecoder;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.navigation.internal.NavContext;
import coil3.util.UtilsKt;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ImageRenderer extends BaseRenderer {
    public boolean codecNeedsInitialization;
    public int currentTileIndex;
    public BitmapFactoryImageDecoder decoder;
    public final NavContext decoderFactory;
    public byte decoderReinitializationState;
    public int firstFrameState;
    public final DecoderInputBuffer flagsOnlyBuffer;
    public ExoPlayerImplInternal$$ExternalSyntheticLambda4 imageMetadataListener;
    public DecoderInputBuffer inputBuffer;
    public Format inputFormat;
    public boolean inputStreamEnded;
    public long largestQueuedPresentationTimeUs;
    public long lastProcessedOutputBufferTimeUs;
    public TileInfo nextTileInfo;
    public Bitmap outputBitmap;
    public boolean outputStreamEnded;
    public OutputStreamInfo outputStreamInfo;
    public final ArrayDeque pendingOutputStreamChanges;
    public boolean readyToOutputTiles;
    public TileInfo tileInfo;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class OutputStreamInfo {
        public static final OutputStreamInfo UNSET = new OutputStreamInfo(-9223372036854775807L, -9223372036854775807L);
        public final long previousStreamLastBufferTimeUs;
        public final long streamOffsetUs;

        public OutputStreamInfo(long j, long j2) {
            this.previousStreamLastBufferTimeUs = j;
            this.streamOffsetUs = j2;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class TileInfo {
        public long presentationTimeUs;
        public Object tileBitmap;
        public int tileIndex;
    }

    public ImageRenderer(NavContext navContext) {
        super(4);
        this.decoderFactory = navContext;
        this.flagsOnlyBuffer = new DecoderInputBuffer(0);
        this.outputStreamInfo = OutputStreamInfo.UNSET;
        this.pendingOutputStreamChanges = new ArrayDeque();
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        this.lastProcessedOutputBufferTimeUs = -9223372036854775807L;
        this.decoderReinitializationState = (byte) 0;
        this.firstFrameState = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drainOutput(long j) throws ExoPlaybackException, InterruptedException {
        boolean z;
        TileInfo tileInfo;
        boolean z2;
        int i;
        ExoPlayerImplInternal$$ExternalSyntheticLambda4 exoPlayerImplInternal$$ExternalSyntheticLambda4;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.outputBitmap;
        if ((bitmap == null || this.tileInfo != null) && (this.firstFrameState != 0 || this.state == 2)) {
            ArrayDeque arrayDeque = this.pendingOutputStreamChanges;
            if (bitmap == null) {
                this.decoder.getClass();
                BitmapFactoryImageDecoder.AnonymousClass1 anonymousClass1 = (BitmapFactoryImageDecoder.AnonymousClass1) this.decoder.dequeueOutputBuffer();
                if (anonymousClass1 != null) {
                    if (!anonymousClass1.getFlag(4)) {
                        UtilsKt.checkNotNull(anonymousClass1.bitmap, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.outputBitmap = anonymousClass1.bitmap;
                        anonymousClass1.release();
                        if (this.readyToOutputTiles && this.outputBitmap != null && this.tileInfo != null) {
                            this.inputFormat.getClass();
                            Format format = this.inputFormat;
                            int i2 = format.tileCountHorizontal;
                            int i3 = format.tileCountVertical;
                            z = ((i2 == 1 && i3 == 1) || i2 == -1 || i3 == -1) ? false : true;
                            tileInfo = this.tileInfo;
                            if (((Bitmap) tileInfo.tileBitmap) == null) {
                                if (z) {
                                    int i4 = tileInfo.tileIndex;
                                    this.outputBitmap.getClass();
                                    int width = this.outputBitmap.getWidth();
                                    Format format2 = this.inputFormat;
                                    format2.getClass();
                                    int i5 = width / format2.tileCountHorizontal;
                                    int height = this.outputBitmap.getHeight();
                                    Format format3 = this.inputFormat;
                                    format3.getClass();
                                    int i6 = height / format3.tileCountVertical;
                                    int i7 = this.inputFormat.tileCountHorizontal;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.outputBitmap, (i4 % i7) * i5, (i4 / i7) * i6, i5, i6);
                                } else {
                                    bitmapCreateBitmap = this.outputBitmap;
                                    bitmapCreateBitmap.getClass();
                                }
                                tileInfo.tileBitmap = bitmapCreateBitmap;
                            }
                            ((Bitmap) this.tileInfo.tileBitmap).getClass();
                            long j2 = this.tileInfo.presentationTimeUs - j;
                            z2 = this.state == 2;
                            i = this.firstFrameState;
                            if (i != 0) {
                                if (i == 1) {
                                    z2 = true;
                                } else {
                                    if (i != 3) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m();
                                        return false;
                                    }
                                    z2 = false;
                                }
                            }
                            if (!z2 || j2 < 30000) {
                                exoPlayerImplInternal$$ExternalSyntheticLambda4 = this.imageMetadataListener;
                                if (exoPlayerImplInternal$$ExternalSyntheticLambda4 != null) {
                                    long j3 = this.outputStreamInfo.streamOffsetUs;
                                    this.inputFormat.getClass();
                                    ExoPlayerImplInternal exoPlayerImplInternal = exoPlayerImplInternal$$ExternalSyntheticLambda4.f$0;
                                    if (exoPlayerImplInternal.seekIsPendingWhileScrubbing) {
                                        exoPlayerImplInternal.handler.obtainMessage(37).sendToTarget();
                                    }
                                }
                                long j4 = this.outputStreamInfo.streamOffsetUs;
                                TileInfo tileInfo2 = this.tileInfo;
                                tileInfo2.getClass();
                                long j5 = tileInfo2.presentationTimeUs;
                                this.lastProcessedOutputBufferTimeUs = j5;
                                while (!arrayDeque.isEmpty() && j5 >= ((OutputStreamInfo) arrayDeque.peek()).previousStreamLastBufferTimeUs) {
                                    this.outputStreamInfo = (OutputStreamInfo) arrayDeque.removeFirst();
                                }
                                this.firstFrameState = 3;
                                if (z) {
                                    TileInfo tileInfo3 = this.tileInfo;
                                    tileInfo3.getClass();
                                    int i8 = tileInfo3.tileIndex;
                                    Format format4 = this.inputFormat;
                                    format4.getClass();
                                    int i9 = format4.tileCountVertical;
                                    Format format5 = this.inputFormat;
                                    format5.getClass();
                                    if (i8 == (i9 * format5.tileCountHorizontal) - 1) {
                                        this.outputBitmap = null;
                                    }
                                }
                                this.tileInfo = this.nextTileInfo;
                                this.nextTileInfo = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.decoderReinitializationState == 3) {
                            releaseDecoderResources();
                            this.inputFormat.getClass();
                            maybeInitCodec();
                            return false;
                        }
                        anonymousClass1.release();
                        if (arrayDeque.isEmpty()) {
                            this.outputStreamEnded = true;
                            return false;
                        }
                    }
                }
            } else if (this.readyToOutputTiles) {
                this.inputFormat.getClass();
                Format format6 = this.inputFormat;
                int i22 = format6.tileCountHorizontal;
                int i32 = format6.tileCountVertical;
                if (i22 == 1) {
                    tileInfo = this.tileInfo;
                    if (((Bitmap) tileInfo.tileBitmap) == null) {
                    }
                    ((Bitmap) this.tileInfo.tileBitmap).getClass();
                    long j22 = this.tileInfo.presentationTimeUs - j;
                    if (this.state == 2) {
                    }
                    i = this.firstFrameState;
                    if (i != 0) {
                    }
                    if (!z2) {
                    }
                    exoPlayerImplInternal$$ExternalSyntheticLambda4 = this.imageMetadataListener;
                    if (exoPlayerImplInternal$$ExternalSyntheticLambda4 != null) {
                    }
                    long j42 = this.outputStreamInfo.streamOffsetUs;
                    TileInfo tileInfo22 = this.tileInfo;
                    tileInfo22.getClass();
                    long j52 = tileInfo22.presentationTimeUs;
                    this.lastProcessedOutputBufferTimeUs = j52;
                    while (!arrayDeque.isEmpty()) {
                    }
                    this.firstFrameState = 3;
                    if (z) {
                    }
                    this.tileInfo = this.nextTileInfo;
                    this.nextTileInfo = null;
                    return true;
                }
                tileInfo = this.tileInfo;
                if (((Bitmap) tileInfo.tileBitmap) == null) {
                }
                ((Bitmap) this.tileInfo.tileBitmap).getClass();
                long j222 = this.tileInfo.presentationTimeUs - j;
                if (this.state == 2) {
                }
                i = this.firstFrameState;
                if (i != 0) {
                }
                if (!z2) {
                }
                exoPlayerImplInternal$$ExternalSyntheticLambda4 = this.imageMetadataListener;
                if (exoPlayerImplInternal$$ExternalSyntheticLambda4 != null) {
                }
                long j422 = this.outputStreamInfo.streamOffsetUs;
                TileInfo tileInfo222 = this.tileInfo;
                tileInfo222.getClass();
                long j522 = tileInfo222.presentationTimeUs;
                this.lastProcessedOutputBufferTimeUs = j522;
                while (!arrayDeque.isEmpty()) {
                    this.outputStreamInfo = (OutputStreamInfo) arrayDeque.removeFirst();
                }
                this.firstFrameState = 3;
                if (z) {
                }
                this.tileInfo = this.nextTileInfo;
                this.nextTileInfo = null;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030 A[PHI: r3
      0x0030: PHI (r3v3 androidx.media3.decoder.DecoderInputBuffer) = (r3v2 androidx.media3.decoder.DecoderInputBuffer), (r3v13 androidx.media3.decoder.DecoderInputBuffer) binds: [B:15:0x0021, B:17:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean feedInputBuffer(long j) {
        boolean z;
        Format format;
        int i;
        if (!this.readyToOutputTiles || this.tileInfo == null) {
            WeakCache weakCache = this.formatHolder;
            weakCache.clear();
            BitmapFactoryImageDecoder bitmapFactoryImageDecoder = this.decoder;
            if (bitmapFactoryImageDecoder != null && this.decoderReinitializationState != 3 && !this.inputStreamEnded) {
                DecoderInputBuffer decoderInputBuffer = this.inputBuffer;
                if (decoderInputBuffer == null) {
                    decoderInputBuffer = (DecoderInputBuffer) bitmapFactoryImageDecoder.dequeueInputBuffer();
                    this.inputBuffer = decoderInputBuffer;
                    if (decoderInputBuffer != null) {
                        DecoderInputBuffer decoderInputBuffer2 = decoderInputBuffer;
                        if (this.decoderReinitializationState == 2) {
                            decoderInputBuffer2.flags = 4;
                            BitmapFactoryImageDecoder bitmapFactoryImageDecoder2 = this.decoder;
                            bitmapFactoryImageDecoder2.getClass();
                            bitmapFactoryImageDecoder2.queueInputBuffer(this.inputBuffer);
                            this.inputBuffer = null;
                            this.decoderReinitializationState = (byte) 3;
                            return false;
                        }
                        int source = readSource(weakCache, decoderInputBuffer, 0);
                        if (source == -5) {
                            Format format2 = (Format) weakCache.referenceQueue;
                            format2.getClass();
                            this.inputFormat = format2;
                            this.codecNeedsInitialization = true;
                            this.decoderReinitializationState = (byte) 2;
                            return true;
                        }
                        if (source == -4) {
                            this.inputBuffer.flip();
                            ByteBuffer byteBuffer = this.inputBuffer.data;
                            if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                                DecoderInputBuffer decoderInputBuffer3 = this.inputBuffer;
                                decoderInputBuffer3.getClass();
                                z = decoderInputBuffer3.getFlag(4);
                            }
                            if (z) {
                                DecoderInputBuffer decoderInputBuffer4 = this.inputBuffer;
                                decoderInputBuffer4.getClass();
                                decoderInputBuffer4.format = this.inputFormat;
                                BitmapFactoryImageDecoder bitmapFactoryImageDecoder3 = this.decoder;
                                bitmapFactoryImageDecoder3.getClass();
                                DecoderInputBuffer decoderInputBuffer5 = this.inputBuffer;
                                decoderInputBuffer5.getClass();
                                bitmapFactoryImageDecoder3.queueInputBuffer(decoderInputBuffer5);
                                this.currentTileIndex = 0;
                            }
                            DecoderInputBuffer decoderInputBuffer6 = this.inputBuffer;
                            decoderInputBuffer6.getClass();
                            if (decoderInputBuffer6.getFlag(4)) {
                                this.readyToOutputTiles = true;
                            } else {
                                int i2 = this.currentTileIndex;
                                long j2 = decoderInputBuffer6.timeUs;
                                TileInfo tileInfo = new TileInfo();
                                tileInfo.tileIndex = i2;
                                tileInfo.presentationTimeUs = j2;
                                this.nextTileInfo = tileInfo;
                                this.currentTileIndex = i2 + 1;
                                if (this.readyToOutputTiles) {
                                    this.tileInfo = this.nextTileInfo;
                                    this.nextTileInfo = null;
                                } else {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    TileInfo tileInfo2 = this.tileInfo;
                                    boolean z3 = tileInfo2 != null && tileInfo2.presentationTimeUs <= j && j < j2;
                                    Format format3 = this.inputFormat;
                                    format3.getClass();
                                    this.readyToOutputTiles = z2 || z3 || (format3.tileCountHorizontal == -1 || (i = (format = this.inputFormat).tileCountVertical) == -1 || i2 == (i * format.tileCountHorizontal) - 1);
                                    if (!z3 || z2) {
                                    }
                                }
                            }
                            DecoderInputBuffer decoderInputBuffer7 = this.inputBuffer;
                            decoderInputBuffer7.getClass();
                            if (decoderInputBuffer7.getFlag(4)) {
                                this.inputStreamEnded = true;
                                this.inputBuffer = null;
                                return false;
                            }
                            long j3 = this.largestQueuedPresentationTimeUs;
                            DecoderInputBuffer decoderInputBuffer8 = this.inputBuffer;
                            decoderInputBuffer8.getClass();
                            this.largestQueuedPresentationTimeUs = Math.max(j3, decoderInputBuffer8.timeUs);
                            if (z) {
                                this.inputBuffer = null;
                            } else {
                                DecoderInputBuffer decoderInputBuffer9 = this.inputBuffer;
                                decoderInputBuffer9.getClass();
                                decoderInputBuffer9.clear();
                            }
                            return !this.readyToOutputTiles;
                        }
                        if (source != -3) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m();
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void handleMessage(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.imageMetadataListener = (ExoPlayerImplInternal$$ExternalSyntheticLambda4) obj;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isEnded() {
        return this.outputStreamEnded;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isReady() {
        int i = this.firstFrameState;
        if (i != 3) {
            return i == 0 && this.readyToOutputTiles;
        }
        return true;
    }

    public final void maybeInitCodec() throws ExoPlaybackException, InterruptedException {
        if (this.codecNeedsInitialization) {
            Format format = this.inputFormat;
            format.getClass();
            int iSupportsFormat = NavContext.supportsFormat(format);
            if (iSupportsFormat != BaseRenderer.create(4, 0, 0, 0) && iSupportsFormat != BaseRenderer.create(3, 0, 0, 0)) {
                throw createRendererException(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.inputFormat, false, 4005);
            }
            BitmapFactoryImageDecoder bitmapFactoryImageDecoder = this.decoder;
            if (bitmapFactoryImageDecoder != null) {
                bitmapFactoryImageDecoder.release();
            }
            this.decoder = new BitmapFactoryImageDecoder(this.decoderFactory.context);
            this.codecNeedsInitialization = false;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onDisabled() throws InterruptedException {
        this.inputFormat = null;
        this.outputStreamInfo = OutputStreamInfo.UNSET;
        this.pendingOutputStreamChanges.clear();
        releaseDecoderResources();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onEnabled(boolean z, boolean z2) {
        this.firstFrameState = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onPositionReset(long j, boolean z, boolean z2) {
        this.firstFrameState = Math.min(this.firstFrameState, 1);
        this.outputStreamEnded = false;
        this.inputStreamEnded = false;
        this.outputBitmap = null;
        this.tileInfo = null;
        this.nextTileInfo = null;
        this.readyToOutputTiles = false;
        this.inputBuffer = null;
        BitmapFactoryImageDecoder bitmapFactoryImageDecoder = this.decoder;
        if (bitmapFactoryImageDecoder != null) {
            bitmapFactoryImageDecoder.flush();
        }
        this.pendingOutputStreamChanges.clear();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onRelease() throws InterruptedException {
        releaseDecoderResources();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onReset() throws InterruptedException {
        releaseDecoderResources();
        this.firstFrameState = Math.min(this.firstFrameState, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStreamChanged(Format[] formatArr, long j, long j2, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        if (this.outputStreamInfo.streamOffsetUs != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.pendingOutputStreamChanges;
            if (arrayDeque.isEmpty()) {
                long j3 = this.largestQueuedPresentationTimeUs;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.lastProcessedOutputBufferTimeUs;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new OutputStreamInfo(this.largestQueuedPresentationTimeUs, j2));
            return;
        }
        this.outputStreamInfo = new OutputStreamInfo(-9223372036854775807L, j2);
    }

    public final void releaseDecoderResources() throws InterruptedException {
        this.inputBuffer = null;
        this.decoderReinitializationState = (byte) 0;
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        BitmapFactoryImageDecoder bitmapFactoryImageDecoder = this.decoder;
        if (bitmapFactoryImageDecoder != null) {
            bitmapFactoryImageDecoder.release();
            this.decoder = null;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void render(long j, long j2) throws ExoPlaybackException, InterruptedException {
        if (this.outputStreamEnded) {
            return;
        }
        if (this.inputFormat == null) {
            WeakCache weakCache = this.formatHolder;
            weakCache.clear();
            DecoderInputBuffer decoderInputBuffer = this.flagsOnlyBuffer;
            decoderInputBuffer.clear();
            int source = readSource(weakCache, decoderInputBuffer, 2);
            if (source != -5) {
                if (source == -4) {
                    UtilsKt.checkState(decoderInputBuffer.getFlag(4));
                    this.inputStreamEnded = true;
                    this.outputStreamEnded = true;
                    return;
                }
                return;
            }
            Format format = (Format) weakCache.referenceQueue;
            format.getClass();
            this.inputFormat = format;
            this.codecNeedsInitialization = true;
        }
        if (this.decoder == null) {
            maybeInitCodec();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (drainOutput(j)) {
            }
            while (feedInputBuffer(j)) {
            }
            Trace.endSection();
        } catch (ImageDecoderException e) {
            throw createRendererException(e, null, false, 4003);
        }
    }
}
