package defpackage;

import android.database.Cursor;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gs8 extends hs8 {
    public int[] h0;
    public long[] i0;
    public double[] j0;
    public String[] k0;
    public byte[][] l0;
    public Cursor m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs8(bz2 bz2Var, String str) {
        super(bz2Var, str);
        bz2Var.getClass();
        str.getClass();
        this.h0 = new int[0];
        this.i0 = new long[0];
        this.j0 = new double[0];
        this.k0 = new String[0];
        this.l0 = new byte[0][];
    }

    public static void p(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            w02.B0(25, "column index out of range");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public final void C(int i, String str) {
        str.getClass();
        d();
        j(3, i);
        this.h0[i] = 3;
        this.k0[i] = str;
    }

    @Override // defpackage.rm7
    public final void I(double d) {
        d();
        j(2, 7);
        this.h0[7] = 2;
        this.j0[7] = d;
    }

    @Override // defpackage.rm7
    public final String X(int i) {
        d();
        Cursor cursorS = s();
        p(cursorS, i);
        String string = cursorS.getString(i);
        string.getClass();
        return string;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.Z) {
            i();
            reset();
        }
        this.Z = true;
    }

    @Override // defpackage.rm7
    public final void g(int i, long j) {
        d();
        j(1, i);
        this.h0[i] = 1;
        this.i0[i] = j;
    }

    @Override // defpackage.rm7
    public final int getColumnCount() {
        d();
        l();
        Cursor cursor = this.m0;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.rm7
    public final String getColumnName(int i) {
        d();
        l();
        Cursor cursor = this.m0;
        if (cursor == null) {
            qi0.p("Required value was null.");
            return null;
        }
        p(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.rm7
    public final double getDouble(int i) {
        d();
        Cursor cursorS = s();
        p(cursorS, i);
        return cursorS.getDouble(i);
    }

    @Override // defpackage.rm7
    public final long getLong(int i) {
        d();
        Cursor cursorS = s();
        p(cursorS, i);
        return cursorS.getLong(i);
    }

    @Override // defpackage.rm7
    public final void h(int i) {
        d();
        j(5, i);
        this.h0[i] = 5;
    }

    @Override // defpackage.hs8, defpackage.rm7
    public final void i() {
        d();
        this.h0 = new int[0];
        this.i0 = new long[0];
        this.j0 = new double[0];
        this.k0 = new String[0];
        this.l0 = new byte[0][];
    }

    @Override // defpackage.rm7
    public final boolean isNull(int i) {
        d();
        Cursor cursorS = s();
        p(cursorS, i);
        return cursorS.isNull(i);
    }

    public final void j(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.h0;
        if (iArr.length < i3) {
            this.h0 = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.i0;
            if (jArr.length < i3) {
                this.i0 = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.j0;
            if (dArr.length < i3) {
                this.j0 = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.k0;
            if (strArr.length < i3) {
                this.k0 = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        byte[][] bArr = this.l0;
        if (bArr.length < i3) {
            this.l0 = (byte[][]) Arrays.copyOf(bArr, i3);
        }
    }

    public final void l() {
        if (this.m0 == null) {
            this.m0 = this.X.s(new tc7(this, (byte) 15));
        }
    }

    @Override // defpackage.hs8, defpackage.rm7
    public final void reset() {
        d();
        Cursor cursor = this.m0;
        if (cursor != null) {
            cursor.close();
        }
        this.m0 = null;
    }

    public final Cursor s() {
        Cursor cursor = this.m0;
        if (cursor != null) {
            return cursor;
        }
        w02.B0(21, "no row");
        throw null;
    }

    @Override // defpackage.rm7
    public final boolean u0() {
        d();
        l();
        Cursor cursor = this.m0;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        qi0.p("Required value was null.");
        return false;
    }
}
