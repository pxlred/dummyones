package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mq3 {
    public final /* synthetic */ byte a;
    public final ze3 b;
    public final ze3 c;
    public final ze3 d;
    public final ze3 e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public mq3(mq3[] mq3VarArr) {
        final byte b = 0;
        this.a = (byte) 0;
        this.f = mq3VarArr;
        int length = mq3VarArr.length;
        final ze3[] ze3VarArr = new ze3[length];
        for (int i = 0; i < length; i++) {
            ze3VarArr[i] = ((mq3[]) this.f)[i].b();
        }
        final byte b2 = 1;
        this.b = new ze3(new v13() { // from class: tp9
            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) {
                float fJ;
                byte b3 = b2;
                ze3[] ze3VarArr2 = ze3VarArr;
                td6 td6Var = (td6) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fJ = k02.J(td6Var, false, ze3VarArr2, fFloatValue);
                        break;
                    default:
                        fJ = k02.J(td6Var, true, ze3VarArr2, fFloatValue);
                        break;
                }
                return Float.valueOf(fJ);
            }
        }, (byte) 1);
        int length2 = ((mq3[]) this.f).length;
        final ze3[] ze3VarArr2 = new ze3[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            ze3VarArr2[i2] = ((mq3[]) this.f)[i2].d();
        }
        this.c = new ze3(new v13() { // from class: ye3
            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) {
                float fJ;
                byte b3 = b2;
                ze3[] ze3VarArr3 = ze3VarArr2;
                td6 td6Var = (td6) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fJ = k02.J(td6Var, false, ze3VarArr3, fFloatValue);
                        break;
                    default:
                        fJ = k02.J(td6Var, true, ze3VarArr3, fFloatValue);
                        break;
                }
                return Float.valueOf(fJ);
            }
        }, (byte) 0);
        int length3 = ((mq3[]) this.f).length;
        final ze3[] ze3VarArr3 = new ze3[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            ze3VarArr3[i3] = ((mq3[]) this.f)[i3].c();
        }
        this.d = new ze3(new v13() { // from class: tp9
            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) {
                float fJ;
                byte b3 = b;
                ze3[] ze3VarArr22 = ze3VarArr3;
                td6 td6Var = (td6) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fJ = k02.J(td6Var, false, ze3VarArr22, fFloatValue);
                        break;
                    default:
                        fJ = k02.J(td6Var, true, ze3VarArr22, fFloatValue);
                        break;
                }
                return Float.valueOf(fJ);
            }
        }, (byte) 1);
        int length4 = ((mq3[]) this.f).length;
        final ze3[] ze3VarArr4 = new ze3[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            ze3VarArr4[i4] = ((mq3[]) this.f)[i4].a();
        }
        this.e = new ze3(new v13() { // from class: ye3
            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) {
                float fJ;
                byte b3 = b;
                ze3[] ze3VarArr32 = ze3VarArr4;
                td6 td6Var = (td6) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fJ = k02.J(td6Var, false, ze3VarArr32, fFloatValue);
                        break;
                    default:
                        fJ = k02.J(td6Var, true, ze3VarArr32, fFloatValue);
                        break;
                }
                return Float.valueOf(fJ);
            }
        }, (byte) 0);
    }

    public final ze3 a() {
        byte b = this.a;
        return this.e;
    }

    public final ze3 b() {
        byte b = this.a;
        return this.b;
    }

    public final ze3 c() {
        byte b = this.a;
        return this.d;
    }

    public final ze3 d() {
        byte b = this.a;
        return this.c;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                return rt.S0((mq3[]) obj, null, "innermostOf(", ")", null, 57);
            default:
                String str = (String) obj;
                return str != null ? u06.n("RectRulers(", str, ")") : super.toString();
        }
    }

    public mq3(String str) {
        this.a = (byte) 1;
        this.f = str;
        this.b = new ze3(null, (byte) 1);
        this.c = new ze3(null, (byte) 0);
        this.d = new ze3(null, (byte) 1);
        this.e = new ze3(null, (byte) 0);
    }
}
