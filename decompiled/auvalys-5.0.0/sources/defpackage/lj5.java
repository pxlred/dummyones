package defpackage;

import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj5 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ lj5(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Throwable {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                g76 g76Var = (g76) obj;
                g76Var.getClass();
                return (CharSequence) g76Var.Y;
            case 1:
                g76 g76Var2 = (g76) obj;
                g76Var2.getClass();
                return (CharSequence) g76Var2.X;
            case 2:
                g76 g76Var3 = (g76) obj;
                g76Var3.getClass();
                return (CharSequence) g76Var3.Y;
            case 3:
                g76 g76Var4 = (g76) obj;
                g76Var4.getClass();
                return (CharSequence) g76Var4.X;
            case 4:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.q(1.4f);
                z63Var.i(1.4f);
                return dj9Var;
            case 5:
                ((jn) obj).getClass();
                return new pj1(qf2.c(rw.h0(140, 0, null, 6), 0.0f, 2).a(qf2.e(rw.h0(180, 0, null, 6), 0.6f, 4)), qf2.d(rw.h0(90, 0, null, 6), 0.0f, 2).a(qf2.f(rw.h0(120, 0, null, 6), 0.6f, 4)));
            case 6:
                ((Integer) obj).getClass();
                return Float.valueOf(0.0f);
            case 7:
                o76 o76Var = (o76) obj;
                return wl1.l("[", o76Var.b, ", ", o76Var.c, ")");
            case 8:
                return Long.valueOf(((zt7) obj).a);
            case 9:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                return "  " + ((gu6) entry.getKey()).a + " = " + (value instanceof byte[] ? rt.R0((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
            case DictionaryEntry.BASE_FORM /* 10 */:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.l(ww7Var, 4);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                ww7 ww7Var2 = (ww7) obj;
                ww7Var2.getClass();
                uw7.l(ww7Var2, 4);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ww7 ww7Var3 = (ww7) obj;
                ww7Var3.getClass();
                uw7.l(ww7Var3, 4);
                return dj9Var;
            case 13:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                z63Var2.m(0.0f);
                return dj9Var;
            case 14:
                ((Long) obj).getClass();
                return dj9Var;
            case 15:
                ((Long) obj).getClass();
                return dj9Var;
            case 16:
                ((Long) obj).getClass();
                return dj9Var;
            case 17:
                ((Long) obj).getClass();
                return dj9Var;
            case 18:
                ((Long) obj).getClass();
                return dj9Var;
            case 19:
                il1 il1Var = ((iv5) obj).a;
                if (il1Var != null) {
                    il1Var.a();
                }
                return dj9Var;
            case 20:
                yv5 yv5Var = (yv5) obj;
                p74 p74Var = yv5Var.y0;
                try {
                    if (yv5Var.K()) {
                        yv5Var.b2(true);
                    }
                    return dj9Var;
                } catch (Throwable th) {
                    p74Var.Z(th);
                    throw null;
                }
            case 21:
                o46 o46Var = ((yv5) obj).X0;
                if (o46Var != null) {
                    ((y63) o46Var).c();
                }
                return dj9Var;
            case 22:
                ((Long) obj).getClass();
                return dj9Var;
            case 23:
                tx5 tx5Var = (tx5) obj;
                if (tx5Var.K()) {
                    tx5Var.X.J0();
                }
                return dj9Var;
            case 24:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 25:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b3}, 1));
            case 26:
                sb6 sb6Var = (sb6) obj;
                int i = kj.a;
                rb2 rb2Var = ch.b;
                sb6Var.getClass();
                Context context = (Context) tt3.H0(sb6Var, rb2Var);
                r02 r02Var = (r02) tt3.H0(sb6Var, jg1.i);
                g46 g46Var = (g46) tt3.H0(sb6Var, h46.a);
                if (g46Var == null) {
                    return null;
                }
                return new bi(context, r02Var, g46Var.a);
            case 27:
                p74 p74Var2 = (p74) obj;
                if (p74Var2.H()) {
                    p74.U(p74Var2, false, 7);
                }
                return dj9Var;
            case 28:
                p74 p74Var3 = (p74) obj;
                if (p74Var3.H()) {
                    p74.W(p74Var3, false, 7);
                }
                return dj9Var;
            default:
                p74 p74Var4 = (p74) obj;
                if (p74Var4.H()) {
                    p74Var4.F();
                }
                return dj9Var;
        }
    }
}
