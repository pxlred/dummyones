package defpackage;

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class et1 {
    public static final LinkedHashMap a;

    static {
        yy2 yy2Var = new yy2(4);
        xt2 xt2Var = fm3.Y;
        Object[] objArr = {"SetComposition", "SeekTo", "SetVideoOutput", "Release"};
        m52.l(4, objArr);
        yy2Var.v("CompositionPlayer", fm3.i(4, objArr));
        yy2Var.v("TransformerInternal", fm3.n("Start"));
        yy2Var.v("AssetLoader", fm3.o("InputFormat", "OutputFormat"));
        yy2Var.v("AudioDecoder", fm3.r("InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"));
        yy2Var.v("AudioGraph", fm3.o("RegisterNewInputStream", "OutputEnded"));
        Object[] objArr2 = {"RegisterNewInputStream", "OutputFormat", "ProducedOutput"};
        m52.l(3, objArr2);
        yy2Var.v("AudioMixer", fm3.i(3, objArr2));
        yy2Var.v("AudioEncoder", fm3.r("InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"));
        yy2Var.v("VideoDecoder", fm3.r("InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"));
        Object[] objArr3 = {"RegisterNewInputStream", "SurfaceTextureInput", "QueueFrame", "QueueBitmap", "QueueTexture", "RenderedToOutputSurface", "OutputTextureRendered", "ReceiveEndOfAllInput", "SignalEnded"};
        m52.l(9, objArr3);
        yy2Var.v("VideoFrameProcessor", fm3.i(9, objArr3));
        yy2Var.v("ExternalTextureManager", fm3.o("SignalEOS", "SurfaceTextureTransformFix"));
        yy2Var.v("BitmapTextureManager", fm3.n("SignalEOS"));
        yy2Var.v("TexIdTextureManager", fm3.n("SignalEOS"));
        yy2Var.v("Compositor", fm3.n("OutputTextureRendered"));
        yy2Var.v("VideoEncoder", fm3.r("InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"));
        yy2Var.v("Muxer", fm3.p("InputFormat", "CanWriteSample", "AcceptedInput", "InputEnded", "OutputEnded"));
        yy2Var.f(true);
        a = new LinkedHashMap();
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a() {
        synchronized (et1.class) {
        }
    }

    public static synchronized void b() {
        a.clear();
        SystemClock.elapsedRealtime();
    }
}
