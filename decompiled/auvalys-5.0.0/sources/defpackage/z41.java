package defpackage;

import java.io.BufferedWriter;
import java.security.MessageDigest;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z41 extends fk1 {
    public MessageDigest h0;
    public MessageDigest i0;
    public pm1 j0;
    public GZIPOutputStream k0;
    public pm1 l0;
    public BufferedWriter m0;
    public /* synthetic */ Object n0;
    public final /* synthetic */ xd5 o0;
    public int p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z41(xd5 xd5Var, fk1 fk1Var) {
        super(fk1Var);
        this.o0 = xd5Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        this.n0 = obj;
        this.p0 |= Integer.MIN_VALUE;
        return this.o0.b(null, this);
    }
}
