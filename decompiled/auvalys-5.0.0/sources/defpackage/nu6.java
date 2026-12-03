package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nu6 extends l33 {
    private static final nu6 DEFAULT_INSTANCE;
    private static volatile l86 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ct3 strings_ = vz6.h0;

    static {
        nu6 nu6Var = new nu6();
        DEFAULT_INSTANCE = nu6Var;
        l33.j(nu6.class, nu6Var);
    }

    public static nu6 m() {
        return DEFAULT_INSTANCE;
    }

    public static mu6 o() {
        return (mu6) ((j33) DEFAULT_INSTANCE.c(5));
    }

    @Override // defpackage.l33
    public final Object c(int i) {
        l86 k33Var;
        switch (wl1.D(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new o67(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new nu6();
            case 4:
                return new mu6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                l86 l86Var = PARSER;
                if (l86Var != null) {
                    return l86Var;
                }
                synchronized (nu6.class) {
                    try {
                        k33Var = PARSER;
                        if (k33Var == null) {
                            k33Var = new k33();
                            PARSER = k33Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return k33Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final void l(Iterable iterable) {
        ct3 ct3Var = this.strings_;
        boolean z = ((vz6) ct3Var).X;
        ct3 ct3Var2 = ct3Var;
        if (!z) {
            vz6 vz6Var = (vz6) ct3Var;
            int i = vz6Var.Z;
            vz6 vz6VarC = vz6Var.c(i == 0 ? 10 : i * 2);
            this.strings_ = vz6VarC;
            ct3Var2 = vz6VarC;
        }
        Charset charset = dt3.a;
        if (iterable instanceof ec4) {
            ((ec4) iterable).d();
            df5.b();
            return;
        }
        if (iterable instanceof sv6) {
            ((vz6) ct3Var2).addAll((Collection) iterable);
            return;
        }
        if ((ct3Var2 instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) ct3Var2).ensureCapacity(((Collection) iterable).size() + ((vz6) ct3Var2).Z);
        }
        vz6 vz6Var2 = (vz6) ct3Var2;
        int i2 = vz6Var2.Z;
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (vz6Var2.Z - i2) + " is null.";
                for (int i3 = vz6Var2.Z - 1; i3 >= i2; i3--) {
                    vz6Var2.remove(i3);
                }
                w57.e(str);
                return;
            }
            vz6Var2.add(obj);
        }
    }

    public final ct3 n() {
        return this.strings_;
    }
}
