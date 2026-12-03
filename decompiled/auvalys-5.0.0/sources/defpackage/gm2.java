package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gm2 extends Exception {
    public static final id7 Y;
    public final int X;

    static {
        vl3 vl3Var = new vl3(4);
        vl3Var.E("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        vl3Var.E("ERROR_CODE_IO_UNSPECIFIED", 2000);
        vl3Var.E("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        vl3Var.E("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        vl3Var.E("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        vl3Var.E("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        vl3Var.E("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        vl3Var.E("ERROR_CODE_IO_NO_PERMISSION", 2006);
        vl3Var.E("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        vl3Var.E("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        vl3Var.E("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        vl3Var.E("ERROR_CODE_DECODING_FAILED", 3002);
        vl3Var.E("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        vl3Var.E("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        vl3Var.E("ERROR_CODE_ENCODING_FAILED", 4002);
        vl3Var.E("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        vl3Var.E("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        vl3Var.E("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        vl3Var.E("ERROR_CODE_MUXING_FAILED", 7001);
        vl3Var.E("ERROR_CODE_MUXING_TIMEOUT", 7002);
        vl3Var.E("ERROR_CODE_MUXING_APPEND", 7003);
        Y = vl3Var.B();
    }

    public gm2(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.X = i;
        SystemClock.elapsedRealtime();
    }

    public static gm2 a(Throwable th, int i) {
        return new gm2("Asset loader error", th, i, 0);
    }

    public static gm2 b(b00 b00Var, String str) {
        return new gm2("Audio error: " + str + ", audioFormat=" + b00Var.X, b00Var, 6001, 0);
    }

    public static gm2 c(Exception exc, int i, oh1 oh1Var) {
        return new gm2("Codec exception: " + oh1Var, exc, i, 0);
    }

    public static gm2 d(Exception exc) {
        return exc instanceof RuntimeException ? new gm2("Unexpected runtime error", exc, 1001, 0) : new gm2("Unexpected error", exc, 1000, 0);
    }

    public static gm2 e(vq9 vq9Var) {
        return new gm2("Video frame processing error", vq9Var, 5001, 0);
    }
}
