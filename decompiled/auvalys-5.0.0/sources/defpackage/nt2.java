package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nt2 implements sh0 {
    public int a;
    public int b;
    public long c;
    public final Object d;

    public nt2(rt2 rt2Var, long j, int i, int i2) {
        this.d = rt2Var;
        this.c = j;
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.sh0
    public d68 a(int i, int i2) {
        this.a = i;
        this.b = i2;
        pr9 pr9Var = (pr9) this.d;
        float f = i;
        float f2 = i2;
        float fMin = Math.min(1.0f, Math.min(pr9Var.e / f, pr9Var.f / f2));
        float f3 = fMin > 0.0f ? fMin : 1.0f;
        return new d68(u06.b(f, f3, 2), u06.b(f2, f3, 2));
    }

    @Override // defpackage.sh0
    public j00 b() {
        return new j00(this.a, this.b, 0);
    }

    @Override // defpackage.sh0
    public void c(h43 h43Var, Object obj) {
        ((dj9) obj).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    @Override // defpackage.sh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tk4 d(rh0 rh0Var, long j) {
        dj9 dj9Var = dj9.a;
        rh0Var.getClass();
        if (((pr9) this.d).r) {
            return new tl3(dj9Var);
        }
        long j2 = this.c;
        if (j2 == Long.MIN_VALUE) {
            this.c = j;
            j2 = j;
        }
        long j3 = j - j2;
        Bitmap bitmapCreateBitmap = (Bitmap) ((pr9) this.d).t.poll();
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(rh0Var.a, rh0Var.b, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
        } else {
            if (bitmapCreateBitmap.getWidth() != rh0Var.a || bitmapCreateBitmap.getHeight() != rh0Var.b) {
                bitmapCreateBitmap = null;
            }
            if (bitmapCreateBitmap == null) {
            }
        }
        Bitmap bitmap = bitmapCreateBitmap;
        rh0Var.c.rewind();
        bitmap.copyPixelsFromBuffer(rh0Var.c);
        if (((pr9) this.d).r || ((pr9) this.d).x.isShutdown()) {
            bitmap.recycle();
            return new tl3(dj9Var);
        }
        pr9 pr9Var = (pr9) this.d;
        tk4 tk4VarD = pr9Var.y.d(new cq9(pr9Var, bitmap, j3, (byte) 1));
        tk4VarD.getClass();
        return tk4VarD;
    }

    public e32 e(mt2 mt2Var, boolean z, int i, int i2, int i3, int i4) {
        if (!mt2Var.Y) {
            return null;
        }
        ((rt2) this.d).getClass();
        return null;
    }

    public mt2 f(boolean z, int i, long j, gs3 gs3Var, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5 = this.a;
        int i6 = this.b;
        long j2 = this.c;
        rt2 rt2Var = (rt2) this.d;
        int i7 = i3 + i4;
        if (gs3Var == null) {
            return new mt2(true, true);
        }
        long j3 = gs3Var.a;
        rt2Var.getClass();
        return (i2 < Integer.MAX_VALUE && ((int) (j & 4294967295L)) - ((int) (j3 & 4294967295L)) >= 0) ? (i != 0 && (i >= Integer.MAX_VALUE || ((int) (j >> 32)) - ((int) (j3 >> 32)) < 0)) ? z2 ? new mt2(true, true) : new mt2(true, f(z, 0, gs3.a(qi1.h(j2), (((int) (j & 4294967295L)) - i6) - i4), new gs3(gs3.a(((int) (j3 >> 32)) - i5, (int) (j3 & 4294967295L))), i2 + 1, i7, 0, true, false).Y) : new mt2(false, false) : new mt2(true, true);
    }

    public nt2(pr9 pr9Var) {
        this.d = pr9Var;
        this.c = Long.MIN_VALUE;
    }
}
