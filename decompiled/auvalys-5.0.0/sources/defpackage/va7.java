package defpackage;

import com.auvalys.music.feature.recognition.RecognitionActivity;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class va7 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ RecognitionActivity Y;

    public /* synthetic */ va7(RecognitionActivity recognitionActivity, byte b) {
        this.X = b;
        this.Y = recognitionActivity;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = 0;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = RecognitionActivity.D0;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    Object[] objArr = new Object[0];
                    Object objP = b33Var.P();
                    byte b3 = 10;
                    Object obj3 = kf1.a;
                    if (objP == obj3) {
                        objP = new e87((byte) 10);
                        b33Var.k0(objP);
                    }
                    zq5 zq5Var = (zq5) f72.T(objArr, (f13) objP, b33Var, 48);
                    boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                    boolean zG = b33Var.g(zq5Var);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == obj3) {
                        objP2 = new f37(zq5Var, b3);
                        b33Var.k0(objP2);
                    }
                    sd0.a(zBooleanValue, (f13) objP2, b33Var, 0, 0);
                    WeakHashMap weakHashMap = f0a.v;
                    tr3 tr3VarY = sd0.y(lp8.c(b33Var).e, b33Var);
                    ll5 ll5VarH = bi1.h(l68.c, ((k76) b33Var.k(i89.a)).a, oz.z);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    RecognitionActivity recognitionActivity = this.Y;
                    bq bqVarD = y76.D(recognitionActivity);
                    String strK = u06.k(recognitionActivity.A0.h(), "activity:");
                    boolean zBooleanValue2 = ((Boolean) recognitionActivity.B0.getValue()).booleanValue();
                    Long l = (Long) recognitionActivity.C0.getValue();
                    boolean zI = b33Var.i(recognitionActivity);
                    Object objP3 = b33Var.P();
                    if (zI || objP3 == obj3) {
                        objP3 = new ir6(0, recognitionActivity, RecognitionActivity.class, "finish", "finish()V", 0, (byte) 3);
                        b33Var.k0(objP3);
                    }
                    f13 f13Var = (f13) ((h23) objP3);
                    boolean zG2 = b33Var.g(zq5Var);
                    Object objP4 = b33Var.P();
                    if (zG2 || objP4 == obj3) {
                        objP4 = new f37(zq5Var, (byte) 11);
                        b33Var.k0(objP4);
                    }
                    f13 f13Var2 = (f13) objP4;
                    boolean zI2 = b33Var.i(recognitionActivity);
                    Object objP5 = b33Var.P();
                    if (zI2 || objP5 == obj3) {
                        objP5 = new bm0(2, recognitionActivity, RecognitionActivity.class, "play", "play(Lcom/auvalys/music/core/db/RecognitionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6);
                        b33Var.k0(objP5);
                    }
                    v13 v13Var = (v13) ((h23) objP5);
                    boolean zI3 = b33Var.i(recognitionActivity);
                    Object objP6 = b33Var.P();
                    if (zI3 || objP6 == obj3) {
                        objP6 = new ir6(0, recognitionActivity, RecognitionActivity.class, "finish", "finish()V", 0, (byte) 4);
                        b33Var.k0(objP6);
                    }
                    ah.q(bqVarD, strK, zBooleanValue2, l, f13Var, f13Var2, v13Var, (f13) ((h23) objP6), tr3VarY, b33Var, 8);
                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        b33Var.b0(539941683);
                        bq bqVarD2 = y76.D(recognitionActivity);
                        boolean zG3 = b33Var.g(zq5Var);
                        Object objP7 = b33Var.P();
                        if (zG3 || objP7 == obj3) {
                            objP7 = new f37(zq5Var, (byte) 12);
                            b33Var.k0(objP7);
                        }
                        f13 f13Var3 = (f13) objP7;
                        boolean zI4 = b33Var.i(recognitionActivity);
                        Object objP8 = b33Var.P();
                        if (zI4 || objP8 == obj3) {
                            objP8 = new bm0(2, recognitionActivity, RecognitionActivity.class, "play", "play(Lcom/auvalys/music/core/db/RecognitionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 7);
                            b33Var.k0(objP8);
                        }
                        ah.p(bqVarD2, f13Var3, (v13) ((h23) objP8), tr3VarY, b33Var, 8);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(540085833);
                        b33Var.q(false);
                    }
                    b33Var.q(true);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = RecognitionActivity.D0;
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    i89.a(rw.Y(-973568385, new va7(this.Y, b2), b33Var2), b33Var2, 6);
                    break;
                }
        }
        return dj9Var;
    }
}
