package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rt1 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int i7 = this.g;
        int i8 = this.h;
        int i9 = this.i;
        int i10 = this.j;
        long j = this.k;
        int i11 = this.l;
        String str = ao9.a;
        Locale locale = Locale.US;
        StringBuilder sbU = u06.u("DecoderCounters {\n decoderInits=", i, ",\n decoderReleases=", i2, "\n queuedInputBuffers=");
        u06.v(i3, i4, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", sbU);
        u06.v(i5, i6, "\n skippedOutputBuffers=", "\n droppedBuffers=", sbU);
        u06.v(i7, i8, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", sbU);
        u06.v(i9, i10, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", sbU);
        sbU.append(j);
        sbU.append("\n videoFrameProcessingOffsetCount=");
        sbU.append(i11);
        sbU.append("\n}");
        return sbU.toString();
    }
}
