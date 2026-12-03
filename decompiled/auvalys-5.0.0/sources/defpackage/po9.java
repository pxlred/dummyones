package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class po9 extends io9 {
    public final l73 b;
    public String c;
    public boolean d;
    public final j92 e;
    public f13 f;
    public final e86 g;
    public ad0 h;
    public final e86 i;
    public long j;
    public float k;
    public float l;
    public final oo9 m;

    public po9(l73 l73Var) {
        this.b = l73Var;
        l73Var.i = new oo9(this, (byte) 0);
        this.c = "";
        this.d = true;
        this.e = new j92();
        this.f = new f79((byte) 25);
        this.g = n62.N(null);
        this.i = n62.N(new f68(0L));
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = new oo9(this, (byte) 1);
    }

    @Override // defpackage.io9
    public final void a(n92 n92Var) {
        e(n92Var, 1.0f, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(n92 n92Var, float f, s81 s81Var) {
        int i;
        ad0 ad0Var;
        char c;
        long j;
        s81 s81Var2;
        int i2;
        int i3;
        l73 l73Var = this.b;
        boolean z = l73Var.d;
        e86 e86Var = this.g;
        if (!z || l73Var.e == 16) {
            i = 0;
        } else {
            s81 s81Var3 = (s81) e86Var.getValue();
            if (!(s81Var3 instanceof ad0) ? s81Var3 == null : !((i3 = ((ad0) s81Var3).c) != 5 && i3 != 3)) {
                if (!(s81Var instanceof ad0) ? s81Var == null : !((i2 = ((ad0) s81Var).c) != 5 && i2 != 3)) {
                    i = 1;
                }
            }
        }
        boolean z2 = this.d;
        j92 j92Var = this.e;
        if (z2 || !f68.a(this.j, n92Var.b())) {
            if (i == 1) {
                long jC = l73Var.e;
                if (p81.d(jC) != 1.0f) {
                    jC = p81.c(jC, 1.0f);
                }
                ad0Var = new ad0(jC, 5);
            } else {
                ad0Var = null;
            }
            this.h = ad0Var;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32));
            e86 e86Var2 = this.i;
            this.k = fIntBitsToFloat / Float.intBitsToFloat((int) (((f68) e86Var2.getValue()).a >> 32));
            this.l = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / Float.intBitsToFloat((int) (((f68) e86Var2.getValue()).a & 4294967295L));
            long jCeil = (((int) Math.ceil(Float.intBitsToFloat((int) (n92Var.b() >> 32)))) << 32) | (((int) Math.ceil(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)))) & 4294967295L);
            y64 layoutDirection = n92Var.getLayoutDirection();
            ti tiVarE = j92Var.a;
            wf wfVar = j92Var.b;
            if (tiVarE == null || wfVar == null) {
                c = ' ';
                j = 4294967295L;
            } else {
                int i4 = (int) (jCeil >> 32);
                Bitmap bitmap = tiVarE.a;
                c = ' ';
                j = 4294967295L;
                if (i4 > bitmap.getWidth() || ((int) (jCeil & 4294967295L)) > bitmap.getHeight() || j92Var.d != i) {
                }
                j92Var.c = jCeil;
                lt0 lt0Var = j92Var.e;
                kt0 kt0Var = lt0Var.X;
                long jE0 = y32.e0(jCeil);
                r02 r02Var = kt0Var.a;
                y64 y64Var = kt0Var.b;
                it0 it0Var = kt0Var.c;
                long j2 = kt0Var.d;
                kt0Var.a = n92Var;
                kt0Var.b = layoutDirection;
                kt0Var.c = wfVar;
                kt0Var.d = jE0;
                wfVar.i();
                n92.I0(lt0Var, -72057594037927936L, 0L, 0L, 0.0f, null, 0, 62);
                this.m.b(lt0Var);
                wfVar.q();
                kt0Var.a = r02Var;
                kt0Var.b = y64Var;
                kt0Var.c = it0Var;
                kt0Var.d = j2;
                tiVarE.a.prepareToDraw();
                this.d = false;
                this.j = n92Var.b();
            }
            tiVarE = y12.e((int) (jCeil >> c), (int) (jCeil & j), i);
            Canvas canvas = xf.a;
            wfVar = new wf();
            wfVar.a = new Canvas(tt3.p0(tiVarE));
            j92Var.a = tiVarE;
            j92Var.b = wfVar;
            j92Var.d = i;
            j92Var.c = jCeil;
            lt0 lt0Var2 = j92Var.e;
            kt0 kt0Var2 = lt0Var2.X;
            long jE02 = y32.e0(jCeil);
            r02 r02Var2 = kt0Var2.a;
            y64 y64Var2 = kt0Var2.b;
            it0 it0Var2 = kt0Var2.c;
            long j22 = kt0Var2.d;
            kt0Var2.a = n92Var;
            kt0Var2.b = layoutDirection;
            kt0Var2.c = wfVar;
            kt0Var2.d = jE02;
            wfVar.i();
            n92.I0(lt0Var2, -72057594037927936L, 0L, 0L, 0.0f, null, 0, 62);
            this.m.b(lt0Var2);
            wfVar.q();
            kt0Var2.a = r02Var2;
            kt0Var2.b = y64Var2;
            kt0Var2.c = it0Var2;
            kt0Var2.d = j22;
            tiVarE.a.prepareToDraw();
            this.d = false;
            this.j = n92Var.b();
        } else {
            ti tiVar = j92Var.a;
            if (i != (tiVar != null ? tiVar.a() : 0)) {
            }
        }
        if (s81Var != null) {
            s81Var2 = s81Var;
        } else {
            s81Var2 = ((s81) e86Var.getValue()) != null ? (s81) e86Var.getValue() : this.h;
        }
        ti tiVar2 = j92Var.a;
        if (tiVar2 == null) {
            gq3.b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        n92.v0(n92Var, tiVar2, 0L, j92Var.c, 0L, 0L, f, s81Var2, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.c);
        sb.append("\n\tviewportWidth: ");
        e86 e86Var = this.i;
        sb.append(Float.intBitsToFloat((int) (((f68) e86Var.getValue()).a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((f68) e86Var.getValue()).a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
