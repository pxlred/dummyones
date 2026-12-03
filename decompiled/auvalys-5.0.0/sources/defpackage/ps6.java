package defpackage;

import ai.onnxruntime.R;
import android.graphics.Bitmap;
import android.net.Uri;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ps6 extends vt8 implements v13 {
    public lt9 i0;
    public Bitmap j0;
    public int k0;
    public long l0;
    public byte m0;
    public final /* synthetic */ it6 n0;
    public final /* synthetic */ Uri o0;
    public final /* synthetic */ mr6 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps6(it6 it6Var, Uri uri, mr6 mr6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = it6Var;
        this.o0 = uri;
        this.p0 = mr6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ps6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new ps6(this.n0, this.o0, this.p0, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objX0;
        jm1 jm1Var;
        int i;
        it6 it6Var;
        Object objX02;
        lt9 lt9Var;
        long j;
        Bitmap bitmap;
        Bitmap bitmap2;
        int i2;
        Bitmap bitmap3;
        lt9 lt9Var2;
        long j2;
        byte b = this.m0;
        int i3 = R.string.poster_msg_video_unreadable;
        dj9 dj9Var = dj9.a;
        Uri uri = this.o0;
        it6 it6Var2 = this.n0;
        jm1 jm1Var2 = jm1.X;
        if (b == 0) {
            x32.R(obj);
            it6Var2.Z(true);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            qd6 qd6Var = new qd6(it6Var2, uri, null, (byte) 3);
            this.m0 = (byte) 1;
            objX0 = rr5.x0(mw1Var, qd6Var, this);
            if (objX0 == jm1Var2) {
                return jm1Var2;
            }
        } else if (b == 1) {
            x32.R(obj);
            objX0 = obj;
        } else {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j3 = this.l0;
                    i2 = this.k0;
                    lt9Var2 = this.i0;
                    x32.R(obj);
                    j2 = j3;
                    it6Var = it6Var2;
                    it6Var.v.setValue(Boolean.TRUE);
                    String string = uri.toString();
                    string.getClass();
                    it6Var.i(new yl2(i2, lt9Var2, new cs6(string, lt9Var2.a, lt9Var2.b, lt9Var2.c, lt9Var2.e, j2), (byte) 5));
                    return dj9Var;
                }
                long j4 = this.l0;
                i2 = this.k0;
                bitmap3 = this.j0;
                lt9Var = this.i0;
                x32.R(obj);
                bitmap2 = null;
                jm1Var = jm1Var2;
                j = j4;
                it6Var = it6Var2;
                this.i0 = lt9Var;
                this.j0 = bitmap2;
                this.k0 = i2;
                this.l0 = j;
                this.m0 = (byte) 4;
                if (it6Var.h0(bitmap3, true, this) != jm1Var) {
                    return jm1Var;
                }
                lt9Var2 = lt9Var;
                j2 = j;
                it6Var.v.setValue(Boolean.TRUE);
                String string2 = uri.toString();
                string2.getClass();
                it6Var.i(new yl2(i2, lt9Var2, new cs6(string2, lt9Var2.a, lt9Var2.b, lt9Var2.c, lt9Var2.e, j2), (byte) 5));
                return dj9Var;
            }
            j = this.l0;
            int i4 = this.k0;
            lt9Var = this.i0;
            x32.R(obj);
            objX02 = obj;
            i = i4;
            it6Var = it6Var2;
            jm1Var = jm1Var2;
            bitmap = (Bitmap) objX02;
            it6Var.Z(false);
            if (bitmap != null) {
                it6Var.E.i(new Integer(R.string.poster_msg_video_unreadable));
                return dj9Var;
            }
            it6Var.h();
            it6Var.m();
            px1 px1Var2 = w32.a;
            mw1 mw1Var2 = mw1.Z;
            bitmap2 = null;
            ns6 ns6Var = new ns6(this.p0, null, (byte) 0);
            this.i0 = lt9Var;
            this.j0 = bitmap;
            this.k0 = i;
            this.l0 = j;
            this.m0 = (byte) 3;
            if (rr5.x0(mw1Var2, ns6Var, this) == jm1Var) {
                return jm1Var;
            }
            i2 = i;
            bitmap3 = bitmap;
            this.i0 = lt9Var;
            this.j0 = bitmap2;
            this.k0 = i2;
            this.l0 = j;
            this.m0 = (byte) 4;
            if (it6Var.h0(bitmap3, true, this) != jm1Var) {
            }
        }
        lt9 lt9Var3 = (lt9) objX0;
        if (lt9Var3 != null) {
            long j5 = lt9Var3.a;
            if (j5 >= 2000) {
                try {
                    it6Var2.b.getContentResolver().takePersistableUriPermission(uri, 1);
                } catch (Throwable unused) {
                }
                List list = cp6.a;
                int iA = cp6.a(it6Var2.s().o.b, new Long(j5));
                long j6 = j5 < (((long) iA) * 1000) + 400 ? 0L : 400L;
                px1 px1Var3 = w32.a;
                mw1 mw1Var3 = mw1.Z;
                jm1Var = jm1Var2;
                i = iA;
                long j7 = j6;
                it6Var = it6Var2;
                os6 os6Var = new os6(this.n0, uri, j7, lt9Var3, null, (byte) 0);
                this.i0 = lt9Var3;
                this.k0 = i;
                this.l0 = j7;
                this.m0 = (byte) 2;
                objX02 = rr5.x0(mw1Var3, os6Var, this);
                if (objX02 == jm1Var) {
                    return jm1Var;
                }
                lt9Var = lt9Var3;
                j = j7;
                bitmap = (Bitmap) objX02;
                it6Var.Z(false);
                if (bitmap != null) {
                }
            }
        }
        it6Var2.Z(false);
        f28 f28Var = it6Var2.E;
        if (lt9Var3 != null) {
            i3 = R.string.poster_msg_video_short;
        }
        f28Var.i(new Integer(i3));
        return dj9Var;
    }
}
