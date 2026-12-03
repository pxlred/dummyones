package defpackage;

import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lk9 extends vt8 implements v13 {
    public File i0;
    public File j0;
    public long k0;
    public long l0;
    public int m0;
    public int n0;
    public byte o0;
    public final /* synthetic */ File p0;
    public final /* synthetic */ mk9 q0;
    public final /* synthetic */ gk5 r0;
    public final /* synthetic */ r81 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk9(File file, mk9 mk9Var, gk5 gk5Var, r81 r81Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = file;
        this.q0 = mk9Var;
        this.r0 = gk5Var;
        this.s0 = r81Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((lk9) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new lk9(this.p0, this.q0, this.r0, this.s0, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0178  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0190 -> B:24:0x00b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01d8 -> B:85:0x01d9). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        mh7 mh7Var;
        File file;
        long j;
        File file2;
        int i;
        int i2;
        jm1 jm1Var;
        int i3;
        File file3;
        long j2;
        long j3;
        r81 r81Var;
        Object objG;
        kk9 kk9Var;
        mk9 mk9Var;
        jm1 jm1Var2;
        long length;
        Object mh7Var2;
        mk9 mk9Var2 = this.q0;
        long j4 = mk9Var2.a;
        byte b = this.o0;
        s62 s62Var = s62.h0;
        gk5 gk5Var = this.r0;
        r81 r81Var2 = this.s0;
        File file4 = this.p0;
        jm1 jm1Var3 = jm1.X;
        if (b == 0) {
            mh7Var = null;
            x32.R(obj);
            if (!file4.isDirectory() && !file4.mkdirs()) {
                return new p62(s62Var);
            }
            gd7 gd7Var = qk9.a;
            File file5 = new File(file4, fo0.p(j4, "Auvalys-", ".apk"));
            file = new File(file4, fo0.p(j4, "Auvalys-", ".apk.part"));
            j = mk9Var2.c;
            if (file5.isFile()) {
                if (file5.length() == j) {
                    gk5Var.l(new Long(j), new Long(j));
                    return new o62(file5);
                }
                file5.delete();
            }
            file2 = file5;
            i = 0;
            i2 = 0;
            gd7 gd7Var2 = qk9.a;
            if (file.isFile()) {
            }
            mh7Var2 = lh7.a;
            if (length > 0) {
            }
            if (mh7Var2 instanceof kh7) {
            }
        } else if (b == 1) {
            mh7Var = null;
            long j5 = this.l0;
            int i4 = this.n0;
            int i5 = this.m0;
            j2 = this.k0;
            File file6 = this.j0;
            File file7 = this.i0;
            x32.R(obj);
            r81Var = r81Var2;
            j3 = j5;
            file3 = file7;
            i2 = i5;
            file = file6;
            jm1Var = jm1Var3;
            i3 = i4;
            objG = obj;
            kk9Var = (kk9) objG;
            mk9Var = mk9Var2;
            if (tt3.o0(kk9Var, hk9.a)) {
            }
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = this.n0;
            int i7 = this.m0;
            mh7Var = null;
            j2 = this.k0;
            File file8 = this.j0;
            File file9 = this.i0;
            x32.R(obj);
            mk9Var = mk9Var2;
            i2 = i7;
            r81Var = r81Var2;
            file3 = file9;
            gk5 gk5Var2 = gk5Var;
            jm1Var = jm1Var3;
            file = file8;
            mk9Var2 = mk9Var;
            r81Var2 = r81Var;
            jm1Var3 = jm1Var;
            j = j2;
            file2 = file3;
            gk5Var = gk5Var2;
            i = i6;
            gd7 gd7Var22 = qk9.a;
            if (file.isFile()) {
                jm1Var2 = jm1Var3;
                length = 0;
            } else {
                jm1Var2 = jm1Var3;
                length = file.length();
            }
            mh7Var2 = lh7.a;
            if (length > 0 && j > 0) {
                if (length == j) {
                    mh7Var2 = kh7.a;
                } else if (length < j) {
                    mh7Var2 = new mh7(length);
                }
            }
            if (mh7Var2 instanceof kh7) {
                if (mh7Var2 instanceof lh7) {
                    file.delete();
                }
                mh7 mh7Var3 = mh7Var2 instanceof mh7 ? (mh7) mh7Var2 : mh7Var;
                long j6 = mh7Var3 != null ? mh7Var3.a : 0L;
                long j7 = j - j6;
                if (((Number) ((h13) r81Var2.Y).b(file4)).longValue() < (j7 >= 0 ? j7 : 0L) + 16777216) {
                    return new p62(s62Var);
                }
                gk5Var.l(new Long(j6), new Long(j));
                this.i0 = file2;
                this.j0 = file;
                this.k0 = j;
                this.m0 = i2;
                this.n0 = i;
                this.l0 = j6;
                this.o0 = (byte) 1;
                long j8 = j;
                r81Var = r81Var2;
                j3 = j6;
                objG = r55.G(new z52(mk9Var2, r81Var, j3, file, gk5Var, (ek1) null), this);
                jm1Var = jm1Var2;
                if (objG != jm1Var) {
                    file3 = file2;
                    i3 = i;
                    j2 = j8;
                    kk9Var = (kk9) objG;
                    mk9Var = mk9Var2;
                    if (tt3.o0(kk9Var, hk9.a)) {
                        return r81.r(file, file3, j2, gk5Var);
                    }
                    if (tt3.o0(kk9Var, jk9.a)) {
                        file.delete();
                        i2++;
                        if (i2 > 1) {
                            return new p62(s62.j0);
                        }
                        r81Var2 = r81Var;
                        j = j2;
                        file2 = file3;
                        i = i3;
                        jm1Var3 = jm1Var;
                        mk9Var2 = mk9Var;
                        gd7 gd7Var222 = qk9.a;
                        if (file.isFile()) {
                        }
                        mh7Var2 = lh7.a;
                        if (length > 0) {
                        }
                        if (mh7Var2 instanceof kh7) {
                        }
                    } else {
                        if (!(kk9Var instanceof gk9)) {
                            if (kk9Var instanceof ik9) {
                                return new p62(((ik9) kk9Var).a);
                            }
                            k91.d();
                            return mh7Var;
                        }
                        int i8 = i3 + 1;
                        if (i8 > 1) {
                            return new p62(s62.Y);
                        }
                        v13 v13Var = (v13) r81Var.i0;
                        gk5Var2 = gk5Var;
                        Long l = new Long(((gk9) kk9Var).a * 1000);
                        this.i0 = file3;
                        this.j0 = file;
                        this.k0 = j2;
                        this.m0 = i2;
                        this.n0 = i8;
                        this.l0 = j3;
                        this.o0 = (byte) 2;
                        jm1Var = jm1Var;
                        if (v13Var.l(l, this) != jm1Var) {
                            i6 = i8;
                            mk9Var2 = mk9Var;
                            r81Var2 = r81Var;
                            jm1Var3 = jm1Var;
                            j = j2;
                            file2 = file3;
                            gk5Var = gk5Var2;
                            i = i6;
                            gd7 gd7Var2222 = qk9.a;
                            if (file.isFile()) {
                            }
                            mh7Var2 = lh7.a;
                            if (length > 0) {
                                if (length == j) {
                                }
                            }
                            if (mh7Var2 instanceof kh7) {
                                return r81.r(file, file2, j, gk5Var);
                            }
                        }
                    }
                }
                return jm1Var;
            }
        }
    }
}
