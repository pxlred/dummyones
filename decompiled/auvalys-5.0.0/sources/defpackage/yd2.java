package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yd2 {
    public byte a = 1;
    public final si5 b;
    public si5 c;
    public si5 d;
    public int e;
    public int f;

    public yd2(si5 si5Var) {
        this.b = si5Var;
        this.c = si5Var;
    }

    public final void a() {
        this.a = (byte) 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        pi5 pi5VarB = this.c.b.b();
        int iA = pi5VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) pi5VarB.h0).get(iA + pi5VarB.X) == 0) || this.e == 65039;
    }
}
