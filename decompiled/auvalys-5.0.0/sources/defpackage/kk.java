package defpackage;

import android.view.KeyEvent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk implements h13 {
    public final /* synthetic */ byte X;
    public Object Y;

    public /* synthetic */ kk(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        boolean z = false;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                td6.C((td6) obj, (ud6) this.Y, 0, 0);
                return dj9Var;
            case 1:
                ((et0) this.Y).cancel();
                return dj9Var;
            case 2:
                vo voVar = (vo) obj;
                float f = voVar.b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = voVar.c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = voVar.d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = voVar.a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new p81(p81.b(k75.d(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, l91.x), (h91) this.Y));
            case 3:
                xb8 xb8Var = (xb8) obj;
                xb8Var.getClass();
                return (Long) ((LinkedHashMap) this.Y).get(xb8Var.a);
            case 4:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.f(ww7Var, (String) this.Y);
                return dj9Var;
            case 5:
                ((ed1) this.Y).X(dj9Var);
                return dj9Var;
            case 6:
                ((dt0) this.Y).u(dj9Var);
                return dj9Var;
            case 7:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                yn6 yn6Var = (yn6) this.Y;
                if (yn6Var != null) {
                    yn6Var.d = zBooleanValue;
                }
                return dj9Var;
            case 8:
                KeyEvent keyEvent = ((b54) obj).a;
                pv7 pv7Var = (pv7) this.Y;
                if (s55.l.B(keyEvent) == a54.w0) {
                    pv7Var.c();
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.f(((a86) this.Y).h());
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Boolean) obj).getClass();
                ((f13) this.Y).a();
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                Throwable th = (Throwable) obj;
                bu8 bu8Var = (bu8) this.Y;
                dt0 dt0Var = bu8Var.Z;
                if (dt0Var != null) {
                    dt0Var.D(th);
                }
                bu8Var.Z = null;
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                float[] fArr = ((l75) obj).a;
                x64 x64Var = (x64) this.Y;
                if (x64Var.N()) {
                    w02.T(x64Var).C(x64Var, fArr);
                }
                return dj9Var;
            default:
                fp9 fp9Var = (fp9) this.Y;
                int iOrdinal = ((kf2) obj).ordinal();
                long j = 0;
                if (iOrdinal == 0) {
                    dp9 dp9Var = fp9Var.t0.a.e;
                    if (dp9Var != null) {
                        j = dp9Var.a;
                    }
                } else if (iOrdinal == 1) {
                    dp9 dp9Var2 = fp9Var.t0.a.e;
                    if (dp9Var2 != null) {
                        j = dp9Var2.b;
                    } else {
                        dp9 dp9Var3 = fp9Var.u0.a.e;
                        if (dp9Var3 != null) {
                            j = dp9Var3.a;
                        }
                    }
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    dp9 dp9Var4 = fp9Var.u0.a.e;
                    if (dp9Var4 != null) {
                        j = dp9Var4.b;
                    }
                }
                return new p81(j);
        }
    }

    public /* synthetic */ kk() {
        this.X = (byte) 7;
    }
}
