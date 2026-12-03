package defpackage;

import ai.onnxruntime.R;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vb implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ vb(zq5 zq5Var, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = zq5Var;
        this.Z = zq5Var2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        boolean z = false;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        zq5 zq5Var2 = this.Y;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                zq5Var2.setValue(qp5.a((qp5) zq5Var2.getValue(), iIntValue / 60, iIntValue % 60, false, null, null, false, 249));
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 1:
                fk6 fk6Var = (fk6) obj;
                fk6Var.getClass();
                zq5Var2.setValue(qp5.a((qp5) zq5Var2.getValue(), 0, 0, false, fk6Var.a, fk6Var.b, false, 207));
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 2:
                zq5Var2.setValue((ah5) obj);
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 3:
                String str = (String) obj;
                str.getClass();
                zq5Var2.setValue(str);
                zq5Var.setValue(null);
                return dj9Var;
            case 4:
                String str2 = (String) obj;
                str2.getClass();
                if (str2.length() <= 120) {
                    zq5Var2.setValue(str2);
                }
                zq5Var.setValue(null);
                return dj9Var;
            case 5:
                Set set = (Set) obj;
                set.getClass();
                zq5Var2.setValue(set);
                if (set.isEmpty()) {
                    zq5Var.setValue(Boolean.FALSE);
                }
                return dj9Var;
            case 6:
                c79 c79Var = (c79) obj;
                c79Var.getClass();
                if (!((Boolean) zq5Var2.getValue()).booleanValue()) {
                    zq5Var.setValue(Boolean.valueOf(c79Var.e()));
                }
                return dj9Var;
            case 7:
                ob6 ob6Var = (ob6) obj;
                ob6Var.getClass();
                zq5Var2.setValue(ob6Var);
                zq5Var.setValue(0);
                return dj9Var;
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                zq5Var2.setValue(str3);
                zq5Var.setValue(null);
                return dj9Var;
            case 9:
                String str4 = (String) obj;
                str4.getClass();
                ku8 ku8VarA = lu8.a(str4);
                if (ku8VarA instanceof iu8) {
                    zq5Var2.setValue(null);
                    zq5Var.setValue(new dl5(((iu8) ku8VarA).a, false));
                } else {
                    boolean zEquals = ku8VarA.equals(ju8.a);
                    el5 el5Var = el5.a;
                    if (zEquals) {
                        zq5Var.setValue(el5Var);
                        zq5Var2.setValue(Integer.valueOf(R.string.sync_wrong_version));
                    } else {
                        if (!ku8VarA.equals(hu8.a)) {
                            if (!ku8VarA.equals(gu8.a)) {
                                k91.d();
                                return null;
                            }
                            return Boolean.valueOf(z);
                        }
                        zq5Var.setValue(el5Var);
                        zq5Var2.setValue(Integer.valueOf(R.string.sync_not_local));
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            default:
                String str5 = (String) obj;
                str5.getClass();
                if (str5.codePointCount(0, str5.length()) <= 30) {
                    zq5Var2.setValue(str5);
                }
                zq5Var.setValue(null);
                return dj9Var;
        }
    }
}
