package androidx.media3.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import androidx.datastore.core.AtomicInt;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import androidx.media3.exoplayer.audio.AudioTimestampPoller;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.session.DefaultMediaNotificationProvider$$ExternalSyntheticLambda1;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;
import okhttp3.Dispatcher;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AudioTrackAudioOutput {
    public static int pendingReleaseCount;
    public static ScheduledExecutorService releaseExecutor;
    public static final Object releaseExecutorLock = new Object();
    public final AudioTrack audioTrack;
    public final AudioTrackPositionTracker audioTrackPositionTracker;
    public final AtomicInt capabilityChangeListener;
    public final AudioOutputProvider.OutputConfig config;
    public int framesPerEncodedSample;
    public boolean hasBeenStopped;
    public final boolean isOutputPcm;
    public long lastTunnelingAvSyncPresentationTimeUs;
    public int lastUnderrunCount;
    public final ListenerSet listeners = new ListenerSet(Thread.currentThread());
    public final StreamEventCallbackV29 offloadStreamEventCallbackV29;
    public Dispatcher onRoutingChangedListener;
    public final int pcmFrameSize;
    public long writtenEncodedFrames;
    public long writtenPcmBytes;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class StreamEventCallbackV29 {
        public final AnonymousClass1 callback;
        public final Handler handler;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [android.media.AudioTrack$StreamEventCallback, androidx.media3.exoplayer.audio.AudioTrackAudioOutput$StreamEventCallbackV29$1] */
        public StreamEventCallbackV29() {
            Handler handlerCreateHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(null);
            this.handler = handlerCreateHandlerForCurrentLooper;
            ?? r1 = new AudioTrack$StreamEventCallback() { // from class: androidx.media3.exoplayer.audio.AudioTrackAudioOutput.StreamEventCallbackV29.1
                public final void onDataRequest(AudioTrack audioTrack, int i) {
                    AudioTrackAudioOutput.this.listeners.sendEvent(-1, new FrameworkMediaDrm$$ExternalSyntheticLambda0((byte) 4));
                }

                public final void onPresentationEnded(AudioTrack audioTrack) {
                    AudioTrackAudioOutput.this.listeners.sendEvent(-1, new FrameworkMediaDrm$$ExternalSyntheticLambda0((byte) 5));
                }

                public final void onTearDown(AudioTrack audioTrack) {
                    AudioTrackAudioOutput.this.listeners.sendEvent(-1, new FrameworkMediaDrm$$ExternalSyntheticLambda0((byte) 4));
                }
            };
            this.callback = r1;
            AudioTrackAudioOutput.this.audioTrack.registerStreamEventCallback(new DefaultMediaNotificationProvider$$ExternalSyntheticLambda1(handlerCreateHandlerForCurrentLooper, (byte) 1), r1);
        }

        public final void unregister() {
            AudioTrackAudioOutput.this.audioTrack.unregisterStreamEventCallback(this.callback);
            this.handler.removeCallbacksAndMessages(null);
        }
    }

    public AudioTrackAudioOutput(AudioTrack audioTrack, AudioOutputProvider.OutputConfig outputConfig, AtomicInt atomicInt, SystemClock systemClock) {
        int byteDepth;
        this.audioTrack = audioTrack;
        this.config = outputConfig;
        this.capabilityChangeListener = atomicInt;
        int i = outputConfig.encoding;
        boolean zIsEncodingLinearPcm = Util.isEncodingLinearPcm(i);
        this.isOutputPcm = zIsEncodingLinearPcm;
        if (zIsEncodingLinearPcm) {
            byteDepth = Util.getByteDepth(i) * Integer.bitCount(outputConfig.channelMask);
            this.pcmFrameSize = byteDepth;
        } else {
            byteDepth = -1;
            this.pcmFrameSize = -1;
        }
        this.audioTrackPositionTracker = new AudioTrackPositionTracker(new AtomicInt(this), systemClock, audioTrack, outputConfig.encoding, byteDepth, outputConfig.bufferSize);
        if (atomicInt != null) {
            this.onRoutingChangedListener = new Dispatcher(audioTrack, atomicInt);
        }
        this.offloadStreamEventCallbackV29 = isOffloadedPlayback() ? new StreamEventCallbackV29() : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long getPositionUs() {
        AudioTrackPositionTracker audioTrackPositionTracker;
        SystemClock systemClock;
        AudioTrack audioTrack;
        long j;
        boolean z;
        boolean z2;
        AudioTrackPositionTracker audioTrackPositionTracker2;
        long playbackHeadPositionEstimateUs;
        int playState;
        byte b;
        long j2;
        boolean z3;
        AudioTimestampPoller.AudioTimestampWrapper audioTimestampWrapper;
        boolean timestamp;
        long j3;
        float f;
        boolean z4;
        AudioTimestamp audioTimestamp;
        AudioTimestampPoller.AudioTimestampWrapper audioTimestampWrapper2;
        byte b2;
        byte b3;
        Method method;
        Method method2;
        Integer num;
        AudioTrackPositionTracker audioTrackPositionTracker3 = this.audioTrackPositionTracker;
        SystemClock systemClock2 = audioTrackPositionTracker3.clock;
        AudioTimestampPoller audioTimestampPoller = audioTrackPositionTracker3.audioTimestampPoller;
        AudioTrack audioTrack2 = audioTrackPositionTracker3.audioTrack;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = audioTrackPositionTracker3.playheadOffsets;
            systemClock2.getClass();
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - audioTrackPositionTracker3.lastPlayheadSampleTimeUs >= 30000) {
                j = 1000;
                long jSampleCountToDurationUs = Util.sampleCountToDurationUs(audioTrackPositionTracker3.outputSampleRate, audioTrackPositionTracker3.getPlaybackHeadPosition());
                if (jSampleCountToDurationUs != 0) {
                    int i = audioTrackPositionTracker3.nextPlayheadOffsetIndex;
                    float f2 = audioTrackPositionTracker3.audioTrackPlaybackSpeed;
                    if (f2 != 1.0f) {
                        jSampleCountToDurationUs = Math.round(jSampleCountToDurationUs / f2);
                    }
                    jArr[i] = jSampleCountToDurationUs - jNanoTime;
                    audioTrackPositionTracker3.nextPlayheadOffsetIndex = (audioTrackPositionTracker3.nextPlayheadOffsetIndex + 1) % 10;
                    int i2 = audioTrackPositionTracker3.playheadOffsetCount;
                    if (i2 < 10) {
                        audioTrackPositionTracker3.playheadOffsetCount = i2 + 1;
                    }
                    audioTrackPositionTracker3.lastPlayheadSampleTimeUs = jNanoTime;
                    audioTrackPositionTracker3.smoothedPlayheadOffsetUs = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = audioTrackPositionTracker3.playheadOffsetCount;
                        if (i3 >= i4) {
                            break;
                        }
                        audioTrackPositionTracker3.smoothedPlayheadOffsetUs = (jArr[i3] / i4) + audioTrackPositionTracker3.smoothedPlayheadOffsetUs;
                        i3++;
                    }
                }
                audioTrackPositionTracker = audioTrackPositionTracker3;
                systemClock = systemClock2;
                audioTrack = audioTrack2;
            } else {
                j = 1000;
            }
            long j4 = audioTrackPositionTracker3.latencyUs;
            if (!audioTrackPositionTracker3.isOutputPcm || (method = audioTrackPositionTracker3.getLatencyMethod) == null) {
                j2 = 500000;
            } else {
                j2 = 500000;
                if (jNanoTime - audioTrackPositionTracker3.lastLatencySampleTimeUs >= 500000) {
                    try {
                        num = (Integer) method.invoke(audioTrack2, null);
                        String str = Util.DEVICE_DEBUG_INFO;
                    } catch (Exception unused) {
                        method2 = null;
                    }
                    try {
                        long jIntValue = (num.intValue() * j) - audioTrackPositionTracker3.bufferSizeUs;
                        audioTrackPositionTracker3.latencyUs = jIntValue;
                        long jMax = Math.max(jIntValue, 0L);
                        audioTrackPositionTracker3.latencyUs = jMax;
                        if (jMax > 10000000) {
                            Log.w("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + jMax);
                            audioTrackPositionTracker3.latencyUs = 0L;
                        }
                    } catch (Exception unused2) {
                        method2 = null;
                        audioTrackPositionTracker3.getLatencyMethod = method2;
                        audioTrackPositionTracker3.lastLatencySampleTimeUs = jNanoTime;
                        if (j4 == audioTrackPositionTracker3.latencyUs) {
                        }
                        float f3 = audioTrackPositionTracker3.audioTrackPlaybackSpeed;
                        long playbackHeadPositionEstimateUs2 = audioTrackPositionTracker3.getPlaybackHeadPositionEstimateUs(jNanoTime);
                        audioTimestampWrapper = audioTimestampPoller.audioTimestamp;
                        AudioTimestampPoller.AudioTimestampWrapper audioTimestampWrapper3 = audioTimestampPoller.audioTimestamp;
                        int i5 = audioTimestampPoller.sampleRate;
                        if (z3) {
                        }
                        audioTimestampPoller.lastTimestampSampleTimeUs = jNanoTime;
                        AudioTrack audioTrack3 = audioTimestampWrapper.audioTrack;
                        AudioTimestamp audioTimestamp2 = audioTimestampWrapper.audioTimestamp;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        if (timestamp) {
                        }
                        if (timestamp) {
                        }
                        b3 = audioTimestampPoller.state;
                        if (b3 != 0) {
                        }
                        systemClock.getClass();
                        long jNanoTime2 = System.nanoTime() / j;
                        if (audioTimestampPoller.state == 2) {
                        }
                        if (z2) {
                        }
                        long jConstrainValue = playbackHeadPositionEstimateUs;
                        playState = audioTrack.getPlayState();
                        if (playState == 3) {
                        }
                        return jConstrainValue;
                    }
                    audioTrackPositionTracker3.lastLatencySampleTimeUs = jNanoTime;
                }
            }
            z3 = j4 == audioTrackPositionTracker3.latencyUs;
            float f32 = audioTrackPositionTracker3.audioTrackPlaybackSpeed;
            long playbackHeadPositionEstimateUs22 = audioTrackPositionTracker3.getPlaybackHeadPositionEstimateUs(jNanoTime);
            audioTimestampWrapper = audioTimestampPoller.audioTimestamp;
            AudioTimestampPoller.AudioTimestampWrapper audioTimestampWrapper32 = audioTimestampPoller.audioTimestamp;
            int i52 = audioTimestampPoller.sampleRate;
            if (!z3 || jNanoTime - audioTimestampPoller.lastTimestampSampleTimeUs >= audioTimestampPoller.sampleIntervalUs) {
                audioTimestampPoller.lastTimestampSampleTimeUs = jNanoTime;
                AudioTrack audioTrack32 = audioTimestampWrapper.audioTrack;
                AudioTimestamp audioTimestamp22 = audioTimestampWrapper.audioTimestamp;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                if (timestamp) {
                    audioTrackPositionTracker = audioTrackPositionTracker3;
                    systemClock = systemClock2;
                    j3 = playbackHeadPositionEstimateUs22;
                } else {
                    audioTrackPositionTracker = audioTrackPositionTracker3;
                    systemClock = systemClock2;
                    long j5 = audioTimestamp22.framePosition;
                    j3 = playbackHeadPositionEstimateUs22;
                    long j6 = audioTimestampWrapper.lastTimestampRawPositionFrames;
                    if (j6 > j5) {
                        if (audioTimestampWrapper.expectTimestampFramePositionReset) {
                            audioTimestampWrapper.accumulatedRawTimestampFramePosition += j6;
                            audioTimestampWrapper.expectTimestampFramePositionReset = false;
                        } else {
                            audioTimestampWrapper.rawTimestampFramePositionWrapCount++;
                        }
                    }
                    audioTimestampWrapper.lastTimestampRawPositionFrames = j5;
                    audioTimestampWrapper.lastTimestampPositionFrames = j5 + audioTimestampWrapper.accumulatedRawTimestampFramePosition + (audioTimestampWrapper.rawTimestampFramePositionWrapCount << 32);
                }
                if (timestamp) {
                    audioTrack = audioTrack2;
                    f = f32;
                    z4 = timestamp;
                    audioTimestamp = audioTimestamp22;
                    audioTimestampWrapper2 = audioTimestampWrapper32;
                    b2 = 4;
                } else {
                    AtomicInt atomicInt = audioTimestampPoller.errorListener;
                    long j7 = audioTimestamp22.nanoTime / j;
                    z4 = timestamp;
                    audioTimestamp = audioTimestamp22;
                    long mediaDurationForPlayoutDuration = Util.getMediaDurationForPlayoutDuration(jNanoTime - (audioTimestampWrapper32.audioTimestamp.nanoTime / j), f32) + Util.sampleCountToDurationUs(i52, audioTimestampWrapper32.lastTimestampPositionFrames);
                    if (Math.abs(j7 - jNanoTime) > 5000000) {
                        long j8 = audioTimestampWrapper.lastTimestampPositionFrames;
                        atomicInt.getClass();
                        Log.w("AudioTrackAudioOutput", "Spurious audio timestamp (system clock mismatch): " + j8 + ", " + j7 + ", " + jNanoTime + ", " + j3 + ", " + ((AudioTrackAudioOutput) atomicInt.delegate).getWrittenFrames());
                        b2 = 4;
                        audioTimestampPoller.updateState(4);
                        audioTrack = audioTrack2;
                        f = f32;
                        audioTimestampWrapper2 = audioTimestampWrapper32;
                    } else {
                        long j9 = j3;
                        if (Math.abs(mediaDurationForPlayoutDuration - j9) > 5000000) {
                            f = f32;
                            long j10 = audioTimestampWrapper.lastTimestampPositionFrames;
                            atomicInt.getClass();
                            audioTrack = audioTrack2;
                            audioTimestampWrapper2 = audioTimestampWrapper32;
                            Log.w("AudioTrackAudioOutput", "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j7 + ", " + jNanoTime + ", " + j9 + ", " + ((AudioTrackAudioOutput) atomicInt.delegate).getWrittenFrames());
                            b2 = 4;
                            audioTimestampPoller.updateState(4);
                        } else {
                            audioTrack = audioTrack2;
                            f = f32;
                            audioTimestampWrapper2 = audioTimestampWrapper32;
                            b2 = 4;
                            if (audioTimestampPoller.state == 4) {
                                audioTimestampPoller.updateState(0);
                            }
                        }
                    }
                }
                b3 = audioTimestampPoller.state;
                if (b3 != 0) {
                    AudioTimestamp audioTimestamp3 = audioTimestamp;
                    z = false;
                    if (z4) {
                        long j11 = audioTimestamp3.nanoTime;
                        if (j11 / j >= audioTimestampPoller.initializeSystemTimeUs) {
                            audioTimestampPoller.initialTimestampPositionFrames = audioTimestampWrapper.lastTimestampPositionFrames;
                            audioTimestampPoller.initialTimestampSystemTimeUs = j11 / j;
                            audioTimestampPoller.updateState(1);
                        }
                    } else if (jNanoTime - audioTimestampPoller.initializeSystemTimeUs > j2) {
                        audioTimestampPoller.updateState(3);
                    }
                } else if (b3 == 1) {
                    AudioTimestamp audioTimestamp4 = audioTimestamp;
                    if (z4) {
                        long j12 = audioTimestampWrapper.lastTimestampPositionFrames;
                        long j13 = audioTimestampPoller.initialTimestampPositionFrames;
                        if (j12 > j13) {
                            float f4 = f;
                            AudioTimestampPoller.AudioTimestampWrapper audioTimestampWrapper4 = audioTimestampWrapper2;
                            if (Math.abs((Util.getMediaDurationForPlayoutDuration(jNanoTime - (audioTimestampWrapper4.audioTimestamp.nanoTime / j), f4) + Util.sampleCountToDurationUs(i52, audioTimestampWrapper4.lastTimestampPositionFrames)) - (Util.getMediaDurationForPlayoutDuration(jNanoTime - audioTimestampPoller.initialTimestampSystemTimeUs, f4) + Util.sampleCountToDurationUs(i52, j13))) < j) {
                                audioTimestampPoller.updateState(2);
                            }
                        } else if (jNanoTime - audioTimestampPoller.initializeSystemTimeUs > 2000000) {
                            audioTimestampPoller.updateState(3);
                        } else {
                            audioTimestampPoller.initialTimestampPositionFrames = audioTimestampWrapper.lastTimestampPositionFrames;
                            audioTimestampPoller.initialTimestampSystemTimeUs = audioTimestamp4.nanoTime / j;
                        }
                    } else {
                        z = false;
                        audioTimestampPoller.updateState(0);
                    }
                } else if (b3 != 2) {
                    if (b3 != 3) {
                        if (b3 != b2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m();
                            return 0L;
                        }
                    } else if (z4) {
                        z = false;
                        audioTimestampPoller.updateState(0);
                    }
                } else if (!z4) {
                    audioTimestampPoller.updateState(0);
                }
                systemClock.getClass();
                long jNanoTime22 = System.nanoTime() / j;
                z2 = audioTimestampPoller.state == 2 ? true : z;
                if (z2) {
                    audioTrackPositionTracker2 = audioTrackPositionTracker;
                    float f5 = audioTrackPositionTracker2.audioTrackPlaybackSpeed;
                    AudioTimestampPoller.AudioTimestampWrapper audioTimestampWrapper5 = audioTimestampPoller.audioTimestamp;
                    playbackHeadPositionEstimateUs = Util.getMediaDurationForPlayoutDuration(jNanoTime22 - (audioTimestampWrapper5.audioTimestamp.nanoTime / j), f5) + Util.sampleCountToDurationUs(audioTimestampPoller.sampleRate, audioTimestampWrapper5.lastTimestampPositionFrames);
                } else {
                    audioTrackPositionTracker2 = audioTrackPositionTracker;
                    playbackHeadPositionEstimateUs = audioTrackPositionTracker2.getPlaybackHeadPositionEstimateUs(jNanoTime22);
                }
                long jConstrainValue2 = playbackHeadPositionEstimateUs;
                playState = audioTrack.getPlayState();
                if (playState == 3) {
                    if (z2 || ((b = audioTimestampPoller.state) != 0 && b != 1)) {
                        audioTrackPositionTracker2.maybeTriggerOnPositionAdvancingCallback(jConstrainValue2);
                    }
                    long j14 = audioTrackPositionTracker2.lastSystemTimeUs;
                    if (j14 != -9223372036854775807L) {
                        long j15 = jConstrainValue2 - audioTrackPositionTracker2.lastPositionUs;
                        long mediaDurationForPlayoutDuration2 = Util.getMediaDurationForPlayoutDuration(jNanoTime22 - j14, audioTrackPositionTracker2.audioTrackPlaybackSpeed);
                        long j16 = audioTrackPositionTracker2.lastPositionUs + mediaDurationForPlayoutDuration2;
                        long jAbs = Math.abs(j16 - jConstrainValue2);
                        if (j15 != 0 && jAbs < 1000000) {
                            long j17 = (mediaDurationForPlayoutDuration2 * 10) / 100;
                            jConstrainValue2 = Util.constrainValue(jConstrainValue2, j16 - j17, j16 + j17);
                        }
                    }
                    audioTrackPositionTracker2.lastSystemTimeUs = jNanoTime22;
                    audioTrackPositionTracker2.lastPositionUs = jConstrainValue2;
                } else if (playState == 1) {
                    audioTrackPositionTracker2.maybeTriggerOnPositionAdvancingCallback(jConstrainValue2);
                }
                return jConstrainValue2;
            }
            audioTrackPositionTracker = audioTrackPositionTracker3;
            systemClock = systemClock2;
            audioTrack = audioTrack2;
        } else {
            audioTrackPositionTracker = audioTrackPositionTracker3;
            systemClock = systemClock2;
            audioTrack = audioTrack2;
            j = 1000;
        }
        z = false;
        systemClock.getClass();
        long jNanoTime222 = System.nanoTime() / j;
        if (audioTimestampPoller.state == 2) {
        }
        if (z2) {
        }
        long jConstrainValue22 = playbackHeadPositionEstimateUs;
        playState = audioTrack.getPlayState();
        if (playState == 3) {
        }
        return jConstrainValue22;
    }

    public final long getWrittenFrames() {
        if (!this.isOutputPcm) {
            return this.writtenEncodedFrames;
        }
        long j = this.writtenPcmBytes;
        long j2 = this.pcmFrameSize;
        String str = Util.DEVICE_DEBUG_INFO;
        return ((j + j2) - 1) / j2;
    }

    public final boolean isOffloadedPlayback() {
        return Build.VERSION.SDK_INT >= 29 && this.audioTrack.isOffloadedPlayback();
    }

    public final void setOffloadDelayPadding(int i, int i2) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.audioTrack.setOffloadDelayPadding(i, i2);
    }

    public final void setOffloadEndOfStream() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack.getPlayState() != 3) {
            return;
        }
        audioTrack.setOffloadEndOfStream();
        AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
        audioTrackPositionTracker.expectRawPlaybackHeadReset = true;
        audioTrackPositionTracker.audioTimestampPoller.audioTimestamp.expectTimestampFramePositionReset = true;
    }

    public final void setPlayerId(PlayerId playerId) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionId = playerId.getLogSessionId();
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.audioTrack.setLogSessionId(logSessionId);
    }

    public final boolean write(int i, long j, ByteBuffer byteBuffer) {
        int iWrite;
        boolean z;
        AtomicInt atomicInt;
        AudioTrackAudioOutputProvider audioTrackAudioOutputProvider;
        AudioCapabilitiesReceiver audioCapabilitiesReceiver;
        AudioOutputProvider.OutputConfig outputConfig = this.config;
        boolean z2 = this.isOutputPcm;
        if (!z2 && this.framesPerEncodedSample == 0) {
            this.framesPerEncodedSample = DefaultAudioSink.getFramesPerEncodedSample(outputConfig.encoding, byteBuffer);
        }
        ListenerSet listenerSet = this.listeners;
        listenerSet.getClass();
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = listenerSet.thread;
        AudioTrack audioTrack = this.audioTrack;
        if (threadCurrentThread == thread) {
            getWrittenFrames();
            int underrunCount = audioTrack.getUnderrunCount();
            boolean z3 = underrunCount > this.lastUnderrunCount;
            this.lastUnderrunCount = underrunCount;
            if (z3) {
                listenerSet.sendEvent(-1, new FrameworkMediaDrm$$ExternalSyntheticLambda0((byte) 2));
            }
        }
        int iRemaining = byteBuffer.remaining();
        if (outputConfig.isTunneling) {
            if (j == Long.MIN_VALUE) {
                j = this.lastTunnelingAvSyncPresentationTimeUs;
            } else {
                this.lastTunnelingAvSyncPresentationTimeUs = j;
            }
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j * 1000);
        } else {
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite >= 0) {
            z = iWrite == iRemaining;
            if (z2) {
                this.writtenPcmBytes += iWrite;
                return z;
            }
            if (z) {
                this.writtenEncodedFrames = (this.framesPerEncodedSample * i) + this.writtenEncodedFrames;
            }
            return z;
        }
        z = iWrite == -6 || iWrite == -32;
        if (z && (atomicInt = this.capabilityChangeListener) != null && (audioCapabilitiesReceiver = (audioTrackAudioOutputProvider = (AudioTrackAudioOutputProvider) atomicInt.delegate).audioCapabilitiesReceiver) != null) {
            AudioCapabilities audioCapabilities = AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES;
            audioTrackAudioOutputProvider.audioCapabilities = audioCapabilities;
            audioCapabilitiesReceiver.onNewAudioCapabilities(audioCapabilities);
        }
        throw new AudioOutput$WriteException(iWrite, z);
    }
}
