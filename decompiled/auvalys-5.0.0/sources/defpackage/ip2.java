package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ip2 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ip2(byte b, ek1 ek1Var, Object obj, Object obj2, Object obj3, String str) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
        this.n0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                return new ip2((jp2) obj3, obj2, (ek1) obj).q(dj9Var);
            case 1:
                return new ip2((byte) 1, (ek1) obj, (qc6) this.k0, (jv8) this.l0, (Map) obj3, (String) obj2).q(dj9Var);
            default:
                return new ip2((byte) 2, (ek1) obj, (v2a) this.k0, (String) this.l0, (String) obj3, (String) obj2).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Exception {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                File file = ((jp2) obj3).a;
                boolean z = this.j0;
                dj9 dj9Var = dj9.a;
                if (!z) {
                    x32.R(obj);
                    try {
                        FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                        try {
                            vi9 vi9Var = new vi9(fileOutputStream3);
                            this.k0 = fileOutputStream3;
                            this.l0 = fileOutputStream3;
                            this.j0 = true;
                            js5.U(obj2, vi9Var);
                            if (dj9Var == jm1Var) {
                                return jm1Var;
                            }
                            fileOutputStream = fileOutputStream3;
                            fileOutputStream2 = fileOutputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream3;
                            throw th;
                        }
                    } catch (Exception e) {
                        if (e instanceof FileNotFoundException) {
                            throw w22.U(file.getParent(), (FileNotFoundException) e);
                        }
                        throw e;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = (FileOutputStream) this.l0;
                    fileOutputStream = (FileOutputStream) this.k0;
                    try {
                        x32.R(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            s38.w0(fileOutputStream, th);
                            throw th4;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                s38.w0(fileOutputStream, null);
                return dj9Var;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB = ((qc6) this.k0).b((jv8) this.l0, (Map) obj3, (String) obj2, this);
                    return objB == jm1Var ? jm1Var : objB;
                }
                if (z2) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                v2a v2aVar = (v2a) this.k0;
                Map map = v2a.c;
                aj0 aj0Var = v2aVar.a.f;
                String str = (String) this.l0;
                List listY = r55.Y(new ck6((String) obj3, (String) obj2));
                this.j0 = true;
                Object objL0 = aj0Var.l0(str, listY, this);
                return objL0 == jm1Var ? jm1Var : objL0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip2(jp2 jp2Var, Object obj, ek1 ek1Var) {
        super(1, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = jp2Var;
        this.n0 = obj;
    }
}
