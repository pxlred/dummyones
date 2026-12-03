package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class io2 {
    public static final /* synthetic */ int c = 0;
    public final z78 a = z78.f();
    public boolean b;

    static {
        new io2(0);
    }

    public io2(int i) {
        a();
        a();
    }

    public static void b(f71 f71Var, f1a f1aVar, int i, Object obj) {
        if (f1aVar == f1a.h0) {
            f71Var.B(i, 3);
            ((q2) obj).b(f71Var);
            f71Var.B(i, 4);
        }
        f71Var.B(i, f1aVar.Y);
        switch (f1aVar.ordinal()) {
            case 0:
                f71Var.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                f71Var.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                f71Var.F(((Long) obj).longValue());
                break;
            case 3:
                f71Var.F(((Long) obj).longValue());
                break;
            case 4:
                f71Var.w(((Integer) obj).intValue());
                break;
            case 5:
                f71Var.u(((Long) obj).longValue());
                break;
            case 6:
                f71Var.s(((Integer) obj).intValue());
                break;
            case 7:
                f71Var.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof bi0)) {
                    f71Var.A((String) obj);
                    break;
                } else {
                    f71Var.q((bi0) obj);
                    break;
                }
            case 9:
                ((q2) obj).b(f71Var);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                q2 q2Var = (q2) obj;
                f71Var.D(((l33) q2Var).a(null));
                q2Var.b(f71Var);
                break;
            case DictionaryEntry.READING /* 11 */:
                if (!(obj instanceof bi0)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    f71Var.D(length);
                    f71Var.n(bArr, 0, length);
                    break;
                } else {
                    f71Var.q((bi0) obj);
                    break;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                f71Var.D(((Integer) obj).intValue());
                break;
            case 13:
                f71Var.w(((Integer) obj).intValue());
                break;
            case 14:
                f71Var.s(((Integer) obj).intValue());
                break;
            case 15:
                f71Var.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                f71Var.D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                f71Var.F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        z78 z78Var = this.a;
        int size = z78Var.X.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryC = z78Var.c(i);
            if (entryC.getValue() instanceof l33) {
                l33 l33Var = (l33) entryC.getValue();
                l33Var.getClass();
                uz6 uz6Var = uz6.c;
                uz6Var.getClass();
                uz6Var.a(l33Var.getClass()).b(l33Var);
                l33Var.h();
            }
        }
        if (!z78Var.Z) {
            if (z78Var.X.size() > 0) {
                z78Var.c(0).getKey().getClass();
                df5.b();
                return;
            } else {
                Iterator it = z78Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    df5.b();
                    return;
                }
            }
        }
        if (!z78Var.Z) {
            z78Var.Y = z78Var.Y.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(z78Var.Y);
            z78Var.i0 = z78Var.i0.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(z78Var.i0);
            z78Var.Z = true;
        }
        this.b = true;
    }

    public final Object clone() {
        io2 io2Var = new io2();
        z78 z78Var = this.a;
        if (z78Var.X.size() > 0) {
            Map.Entry entryC = z78Var.c(0);
            if (entryC.getKey() != null) {
                df5.b();
                return null;
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = z78Var.d().iterator();
        if (!it.hasNext()) {
            return io2Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            df5.b();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof io2) {
            return this.a.equals(((io2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public io2() {
    }
}
