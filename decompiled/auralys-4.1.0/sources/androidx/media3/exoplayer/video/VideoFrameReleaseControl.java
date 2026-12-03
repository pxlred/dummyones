package androidx.media3.exoplayer.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Choreographer;
import android.view.Surface;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.video.FixedFrameRateEstimator;
import androidx.media3.exoplayer.video.VideoFrameReleaseHelper;
import coil3.util.UtilsKt;
import com.yalantis.ucrop.view.CropImageView;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.internal.EocdRecord;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class VideoFrameReleaseControl {
    public final short allowedJoiningTimeMs;
    public boolean frameReadyWithoutSurface;
    public final VideoFrameReleaseHelper frameReleaseHelper;
    public final MediaCodecVideoRenderer frameTimingEvaluator;
    public boolean hasOutputSurface;
    public boolean joiningRenderNextFrameImmediately;
    public long lastReleaseRealtimeUs;
    public boolean started;
    public int firstFrameState = 0;
    public long initialPositionUs = -9223372036854775807L;
    public long lastPresentationTimeUs = -9223372036854775807L;
    public long joiningDeadlineMs = -9223372036854775807L;
    public float playbackSpeed = 1.0f;
    public SystemClock clock = SystemClock.DEFAULT;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public VideoFrameReleaseControl(Context context, MediaCodecVideoRenderer mediaCodecVideoRenderer, long j) {
        this.frameTimingEvaluator = mediaCodecVideoRenderer;
        this.allowedJoiningTimeMs = (int) j;
        this.frameReleaseHelper = new VideoFrameReleaseHelper(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ac A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0178 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getFrameReleaseAction(long j, long j2, long j3, long j4, boolean z, boolean z2, EocdRecord eocdRecord) {
        long j5;
        long j6;
        long j7;
        int i;
        int i2;
        boolean z3;
        int i3;
        int i4;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        boolean z4;
        float f;
        float f2;
        long j14;
        eocdRecord.entryCount = -9223372036854775807L;
        eocdRecord.centralDirectoryOffset = -9223372036854775807L;
        if (this.started && this.initialPositionUs == -9223372036854775807L) {
            this.initialPositionUs = j2;
        }
        if (this.lastPresentationTimeUs != j) {
            VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
            j5 = -9223372036854775807L;
            long j15 = videoFrameReleaseHelper.pendingLastAdjustedFrameIndex;
            if (j15 != -1) {
                videoFrameReleaseHelper.lastAdjustedFrameIndex = j15;
                videoFrameReleaseHelper.lastAdjustedReleaseTimeNs = videoFrameReleaseHelper.pendingLastAdjustedReleaseTimeNs;
                videoFrameReleaseHelper.lastAdjustedPresentationTimeUs = videoFrameReleaseHelper.pendingLastPresentationTimeUs;
                videoFrameReleaseHelper.lastVsyncHysteresisOffsetNs = videoFrameReleaseHelper.pendingVsyncHysteresisOffsetNs;
            }
            videoFrameReleaseHelper.frameIndex++;
            FixedFrameRateEstimator fixedFrameRateEstimator = videoFrameReleaseHelper.frameRateEstimator;
            j6 = 1000;
            long j16 = j * 1000;
            fixedFrameRateEstimator.currentMatcher.onNextFrame(j16);
            if (fixedFrameRateEstimator.currentMatcher.isSynced()) {
                fixedFrameRateEstimator.candidateMatcherActive = false;
                j7 = 0;
            } else {
                j7 = 0;
                if (fixedFrameRateEstimator.lastFramePresentationTimeNs != -9223372036854775807L) {
                    if (fixedFrameRateEstimator.candidateMatcherActive) {
                        FixedFrameRateEstimator.Matcher matcher = fixedFrameRateEstimator.candidateMatcher;
                        long j17 = matcher.frameCount;
                        if (j17 == 0 ? false : matcher.recentFrameOutlierFlags[(int) ((j17 - 1) % 15)]) {
                            fixedFrameRateEstimator.candidateMatcher.reset();
                            fixedFrameRateEstimator.candidateMatcher.onNextFrame(fixedFrameRateEstimator.lastFramePresentationTimeNs);
                        }
                        fixedFrameRateEstimator.candidateMatcherActive = true;
                        fixedFrameRateEstimator.candidateMatcher.onNextFrame(j16);
                    }
                }
            }
            if (fixedFrameRateEstimator.candidateMatcherActive && fixedFrameRateEstimator.candidateMatcher.isSynced()) {
                FixedFrameRateEstimator.Matcher matcher2 = fixedFrameRateEstimator.currentMatcher;
                fixedFrameRateEstimator.currentMatcher = fixedFrameRateEstimator.candidateMatcher;
                fixedFrameRateEstimator.candidateMatcher = matcher2;
                fixedFrameRateEstimator.candidateMatcherActive = false;
            }
            fixedFrameRateEstimator.lastFramePresentationTimeNs = j16;
            fixedFrameRateEstimator.framesWithoutSyncCount = fixedFrameRateEstimator.currentMatcher.isSynced() ? 0 : fixedFrameRateEstimator.framesWithoutSyncCount + 1;
            videoFrameReleaseHelper.updateSurfaceMediaFrameRate();
            this.lastPresentationTimeUs = j;
        } else {
            j5 = -9223372036854775807L;
            j6 = 1000;
            j7 = 0;
        }
        long jMsToUs = (long) ((j - j2) / this.playbackSpeed);
        if (this.started) {
            this.clock.getClass();
            jMsToUs -= Util.msToUs(android.os.SystemClock.elapsedRealtime()) - j3;
        }
        eocdRecord.entryCount = jMsToUs;
        if (!z || z2) {
            if (this.hasOutputSurface) {
                if (this.joiningDeadlineMs == j5 || this.joiningRenderNextFrameImmediately) {
                    int i5 = this.firstFrameState;
                    if (i5 != 0) {
                        if (i5 == 1) {
                            i = 3;
                            i2 = 5;
                        } else if (i5 == 2) {
                            i = 3;
                            i2 = 5;
                            if (j2 >= j4) {
                            }
                        } else {
                            if (i5 != 3) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m();
                                return 0;
                            }
                            this.clock.getClass();
                            i = 3;
                            i2 = 5;
                            long jMsToUs2 = Util.msToUs(android.os.SystemClock.elapsedRealtime()) - this.lastReleaseRealtimeUs;
                            if (this.started) {
                                long j18 = this.initialPositionUs;
                                if (j18 == j5 || j18 == j2 || jMsToUs >= -30000 || jMsToUs2 <= 100000) {
                                }
                            }
                        }
                        z3 = true;
                    } else {
                        i = 3;
                        i2 = 5;
                        z3 = this.started;
                    }
                    if (!z3) {
                        return 0;
                    }
                    if (this.started && j2 != this.initialPositionUs) {
                        this.clock.getClass();
                        long jNanoTime = System.nanoTime();
                        VideoFrameReleaseHelper videoFrameReleaseHelper2 = this.frameReleaseHelper;
                        long j19 = (eocdRecord.entryCount * j6) + jNanoTime;
                        if (videoFrameReleaseHelper2.lastAdjustedFrameIndex != -1) {
                            if (videoFrameReleaseHelper2.frameRateEstimator.currentMatcher.isSynced()) {
                                FixedFrameRateEstimator fixedFrameRateEstimator2 = videoFrameReleaseHelper2.frameRateEstimator;
                                if (fixedFrameRateEstimator2.currentMatcher.isSynced()) {
                                    FixedFrameRateEstimator.Matcher matcher3 = fixedFrameRateEstimator2.currentMatcher;
                                    i4 = 2;
                                    long j20 = matcher3.matchingFrameCount;
                                    i3 = 1;
                                    j14 = j20 == j7 ? j7 : matcher3.matchingFrameDurationSumNs / j20;
                                } else {
                                    i3 = 1;
                                    i4 = 2;
                                    j14 = j5;
                                }
                                j8 = -30000;
                                f = (videoFrameReleaseHelper2.frameIndex - videoFrameReleaseHelper2.lastAdjustedFrameIndex) * j14;
                                f2 = videoFrameReleaseHelper2.playbackSpeed;
                            } else {
                                i3 = 1;
                                i4 = 2;
                                j8 = -30000;
                                f = (j - videoFrameReleaseHelper2.lastAdjustedPresentationTimeUs) * j6;
                                f2 = videoFrameReleaseHelper2.playbackSpeed;
                            }
                            long j21 = videoFrameReleaseHelper2.lastAdjustedReleaseTimeNs + ((long) (f / f2));
                            if (Math.abs(j19 - j21) <= 20000000) {
                                j19 = j21;
                            } else {
                                videoFrameReleaseHelper2.resetAdjustment();
                            }
                        } else {
                            i3 = 1;
                            i4 = 2;
                            j8 = -30000;
                        }
                        videoFrameReleaseHelper2.pendingLastAdjustedFrameIndex = videoFrameReleaseHelper2.frameIndex;
                        videoFrameReleaseHelper2.pendingLastAdjustedReleaseTimeNs = j19;
                        videoFrameReleaseHelper2.pendingLastPresentationTimeUs = j;
                        VideoFrameReleaseHelper.VSyncSampler vSyncSampler = videoFrameReleaseHelper2.vsyncSampler;
                        if (vSyncSampler == null) {
                            j11 = jNanoTime;
                            eocdRecord.centralDirectoryOffset = j19;
                            j13 = (j19 - j11) / j6;
                            eocdRecord.entryCount = j13;
                            z4 = (this.joiningDeadlineMs != j5 || this.joiningRenderNextFrameImmediately) ? 0 : i3;
                            if (!this.frameTimingEvaluator.shouldIgnoreFrame(j13, j2, z2, z4)) {
                                return 4;
                            }
                            long j22 = eocdRecord.entryCount;
                            if (j22 < j8 && !z2) {
                                return z4 != 0 ? i : i4;
                            }
                            if (j22 <= 50000) {
                                return i3;
                            }
                        } else {
                            long j23 = vSyncSampler.sampledVsyncTimeNs;
                            long j24 = videoFrameReleaseHelper2.vsyncSampler.vsyncDurationNs;
                            if (j23 != j5 && j24 != j5) {
                                long j25 = (((j19 - j23) / j24) * j24) + j23;
                                if (j19 <= j25) {
                                    j9 = j25 - j24;
                                } else {
                                    j25 += j24;
                                    j9 = j25;
                                }
                                long j26 = j25 - j19;
                                long j27 = j19 - j9;
                                long jAbs = Math.abs(j26 - j27);
                                if (jAbs < j24 / 2) {
                                    j10 = j9;
                                    j12 = j24 / 4;
                                    if (jAbs < j12) {
                                        j11 = jNanoTime;
                                        long j28 = videoFrameReleaseHelper2.lastVsyncHysteresisOffsetNs;
                                        if (j28 != j7) {
                                            videoFrameReleaseHelper2.pendingVsyncHysteresisOffsetNs = j28;
                                            j12 = j28;
                                        } else {
                                            if (j26 < j27) {
                                                j12 = -j12;
                                            }
                                            videoFrameReleaseHelper2.pendingVsyncHysteresisOffsetNs = j12;
                                        }
                                    } else {
                                        j11 = jNanoTime;
                                        j12 = j7;
                                        videoFrameReleaseHelper2.pendingVsyncHysteresisOffsetNs = j12;
                                    }
                                } else {
                                    j10 = j9;
                                    j11 = jNanoTime;
                                    j12 = videoFrameReleaseHelper2.lastVsyncHysteresisOffsetNs;
                                    videoFrameReleaseHelper2.pendingVsyncHysteresisOffsetNs = j12;
                                }
                                if (j26 + j12 >= j27) {
                                    j25 = j10;
                                }
                                j19 = j25 - ((j24 * 80) / 100);
                            }
                            eocdRecord.centralDirectoryOffset = j19;
                            j13 = (j19 - j11) / j6;
                            eocdRecord.entryCount = j13;
                            if (this.joiningDeadlineMs != j5) {
                                if (!this.frameTimingEvaluator.shouldIgnoreFrame(j13, j2, z2, z4)) {
                                }
                            }
                        }
                    }
                    return i2;
                }
                i = 3;
                i2 = 5;
                z3 = false;
                if (!z3) {
                }
            } else {
                if (this.frameTimingEvaluator.shouldIgnoreFrame(jMsToUs, j2, z2, true)) {
                    return 4;
                }
                if (!this.started || eocdRecord.entryCount >= 30000) {
                    this.frameReadyWithoutSurface = true;
                    return 5;
                }
            }
        }
        return 3;
    }

    public final boolean isReady(boolean z) {
        if (z && (this.firstFrameState == 3 || (this.frameReadyWithoutSurface && !this.hasOutputSurface))) {
            this.joiningDeadlineMs = -9223372036854775807L;
            return true;
        }
        if (this.joiningDeadlineMs == -9223372036854775807L) {
            return false;
        }
        this.clock.getClass();
        if (android.os.SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
            return true;
        }
        this.joiningDeadlineMs = -9223372036854775807L;
        return false;
    }

    public final void join(boolean z) {
        long jElapsedRealtime;
        this.joiningRenderNextFrameImmediately = z;
        long j = this.allowedJoiningTimeMs;
        if (j > 0) {
            this.clock.getClass();
            jElapsedRealtime = android.os.SystemClock.elapsedRealtime() + j;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.joiningDeadlineMs = jElapsedRealtime;
    }

    public final void onStarted() {
        this.started = true;
        this.clock.getClass();
        this.lastReleaseRealtimeUs = Util.msToUs(android.os.SystemClock.elapsedRealtime());
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
        videoFrameReleaseHelper.started = true;
        videoFrameReleaseHelper.resetAdjustment();
        DisplayManager displayManager = (DisplayManager) videoFrameReleaseHelper.context.getSystemService("display");
        VideoFrameReleaseHelper.VSyncSampler vSyncSamplerV33 = null;
        if (displayManager != null) {
            try {
                Choreographer choreographer = Choreographer.getInstance();
                vSyncSamplerV33 = Build.VERSION.SDK_INT >= 33 ? new VideoFrameReleaseHelper.VSyncSamplerV33(choreographer, displayManager) : new VideoFrameReleaseHelper.VSyncSamplerBase(choreographer, displayManager);
            } catch (RuntimeException e) {
                Log.w("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
        }
        videoFrameReleaseHelper.vsyncSampler = vSyncSamplerV33;
        if (vSyncSamplerV33 != null) {
            vSyncSamplerV33.register();
        }
        videoFrameReleaseHelper.updateSurfacePlaybackFrameRate(false);
    }

    public final void onStreamChanged(int i) {
        if (i == 0) {
            this.firstFrameState = 1;
        } else if (i == 1) {
            this.firstFrameState = 0;
        } else {
            if (i != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m();
                return;
            }
            this.firstFrameState = Math.min(this.firstFrameState, 2);
        }
        this.frameReleaseHelper.resetAdjustment();
    }

    public final void setFrameRate(float f) {
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
        videoFrameReleaseHelper.formatFrameRate = f;
        FixedFrameRateEstimator fixedFrameRateEstimator = videoFrameReleaseHelper.frameRateEstimator;
        fixedFrameRateEstimator.currentMatcher.reset();
        fixedFrameRateEstimator.candidateMatcher.reset();
        fixedFrameRateEstimator.candidateMatcherActive = false;
        fixedFrameRateEstimator.lastFramePresentationTimeNs = -9223372036854775807L;
        fixedFrameRateEstimator.framesWithoutSyncCount = 0;
        videoFrameReleaseHelper.updateSurfaceMediaFrameRate();
    }

    public final void setOutputSurface(Surface surface) {
        this.hasOutputSurface = surface != null;
        this.frameReadyWithoutSurface = false;
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
        if (videoFrameReleaseHelper.surface != surface) {
            videoFrameReleaseHelper.clearSurfaceFrameRate();
            videoFrameReleaseHelper.surface = surface;
            videoFrameReleaseHelper.updateSurfacePlaybackFrameRate(true);
        }
        this.firstFrameState = Math.min(this.firstFrameState, 1);
    }

    public final void setPlaybackSpeed(float f) {
        UtilsKt.checkArgument(f > CropImageView.DEFAULT_ASPECT_RATIO);
        if (f == this.playbackSpeed) {
            return;
        }
        this.playbackSpeed = f;
        VideoFrameReleaseHelper videoFrameReleaseHelper = this.frameReleaseHelper;
        videoFrameReleaseHelper.playbackSpeed = f;
        videoFrameReleaseHelper.updateSurfacePlaybackFrameRate(false);
    }
}
