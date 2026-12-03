package defpackage;

import android.media.MediaCodecInfo;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Range;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rv1 implements vv1, bl4, lb5, ui1, i43 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ rv1(int i, ey7 ey7Var, Bundle bundle) {
        this.X = (byte) 4;
        this.Y = i;
        this.Z = ey7Var;
    }

    @Override // defpackage.i43
    public void a(j43 j43Var, h43 h43Var, long j) {
        lp5 lp5Var = (lp5) this.Z;
        int i = this.Y;
        et1.a();
        zy1 zy1Var = lp5Var.p;
        zy1Var.getClass();
        v81 v81Var = lp5Var.b;
        synchronized (zy1Var) {
            try {
                w02.L(ao9.j(zy1Var.f, i));
                yy1 yy1Var = (yy1) zy1Var.f.get(i);
                w02.L(!yy1Var.b);
                w02.K("HDR input is not supported.", !v81.h(v81Var));
                v81 v81Var2 = zy1Var.l;
                if (v81Var2 == null) {
                    zy1Var.l = v81Var;
                    v81Var2 = v81Var;
                }
                w02.K("Mixing different ColorInfos is not supported.", v81Var2.equals(v81Var));
                ga9 ga9Var = new ga9(h43Var, j);
                zy1Var.k.getClass();
                yy1Var.a.add(new xy1(j43Var, ga9Var, new jm8((byte) 20)));
                if (i == zy1Var.o) {
                    zy1Var.c();
                } else {
                    zy1Var.d(yy1Var);
                }
                zy1Var.e.f(new uy1(zy1Var, (byte) 2), true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        de4 de4VarB;
        md5 md5Var = (md5) this.Z;
        int i = this.Y;
        try {
            de4VarB = (de4) ((tk4) obj).get();
            w02.F("LibraryResult must not be null", de4VarB);
        } catch (InterruptedException e) {
            e = e;
            r55.q0("MediaSessionStub", "Library operation failed", e);
            de4VarB = de4.b(-1);
        } catch (CancellationException e2) {
            r55.q0("MediaSessionStub", "Library operation cancelled", e2);
            de4VarB = de4.b(1);
        } catch (ExecutionException e3) {
            e = e3;
            r55.q0("MediaSessionStub", "Library operation failed", e);
            de4VarB = de4.b(-1);
        }
        try {
            ld5 ld5Var = md5Var.d;
            ld5Var.getClass();
            ld5Var.g(i, de4VarB);
        } catch (RemoteException e4) {
            r55.q0("MediaSessionStub", "Failed to send result to browser " + md5Var, e4);
        }
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        lh6 lh6Var = (lh6) obj;
        lh6Var.p(this.Y, (fc5) this.Z);
    }

    @Override // defpackage.lb5
    public void c(db5 db5Var) {
        byte b = this.X;
        Object obj = this.Z;
        int i = this.Y;
        switch (b) {
            case 2:
                y95 y95Var = db5Var.a;
                fm3 fm3Var = (fm3) obj;
                if (db5Var.Q0()) {
                    jd7 jd7Var = db5Var.u;
                    jd7 jd7Var2 = db5Var.v;
                    db5Var.t = fm3.k(fm3Var);
                    jd7 jd7VarU1 = db5.u1(fm3Var, db5Var.s, db5Var.w, db5Var.z, db5Var.I);
                    db5Var.u = jd7VarU1;
                    db5Var.v = db5.t1(jd7VarU1, db5Var.s, db5Var.I, db5Var.w, db5Var.z, db5Var.g1());
                    boolean zEquals = db5Var.u.equals(jd7Var);
                    db5Var.v.equals(jd7Var2);
                    y95Var.getClass();
                    w02.L(Looper.myLooper() == y95Var.e.getLooper());
                    w95 w95Var = y95Var.d;
                    w95Var.getClass();
                    tl3 tl3VarT = w95.t();
                    if (!zEquals) {
                        w95Var.q();
                    }
                    db5Var.x1(i, tl3VarT);
                    break;
                }
                break;
            case 3:
                y95 y95Var2 = db5Var.a;
                List list = (List) obj;
                if (db5Var.Q0()) {
                    jd7 jd7Var3 = db5Var.u;
                    jd7 jd7Var4 = db5Var.v;
                    db5Var.s = fm3.k(list);
                    jd7 jd7VarU12 = db5.u1(db5Var.t, list, db5Var.w, db5Var.z, db5Var.I);
                    db5Var.u = jd7VarU12;
                    db5Var.v = db5.t1(jd7VarU12, list, db5Var.I, db5Var.w, db5Var.z, db5Var.g1());
                    boolean zEquals2 = db5Var.u.equals(jd7Var3);
                    db5Var.v.equals(jd7Var4);
                    y95Var2.getClass();
                    w02.L(Looper.myLooper() == y95Var2.e.getLooper());
                    w95 w95Var2 = y95Var2.d;
                    w95Var2.getClass();
                    tl3 tl3VarT2 = w95.t();
                    if (!zEquals2) {
                        w95Var2.q();
                    }
                    db5Var.x1(i, tl3VarT2);
                    break;
                }
                break;
            default:
                ey7 ey7Var = (ey7) obj;
                y95 y95Var3 = db5Var.a;
                if (db5Var.Q0()) {
                    y95Var3.getClass();
                    w02.L(Looper.myLooper() == y95Var3.e.getLooper());
                    tl3 tl3VarV = y95Var3.d.v(ey7Var);
                    tl3VarV.a(new sm0(db5Var, tl3VarV, i), z22.X);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.vv1
    public int e(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.Z;
        gt gtVar = se2.a;
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        int i = this.Y;
        return Math.abs(((Integer) bitrateRange.clamp(Integer.valueOf(i))).intValue() - i);
    }

    public /* synthetic */ rv1(int i, jd7 jd7Var, byte b) {
        this.X = b;
        this.Y = i;
        this.Z = jd7Var;
    }

    public /* synthetic */ rv1(Object obj, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
    }
}
