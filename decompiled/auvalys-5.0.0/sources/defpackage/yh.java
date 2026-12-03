package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yh extends sg7 implements v13 {
    public final /* synthetic */ byte Z;
    public byte h0;
    public /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yh(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.Z = b;
        this.j0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.Z;
        dj9 dj9Var = dj9.a;
        bu8 bu8Var = (bu8) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((yh) o(ek1Var, bu8Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.Z;
        Object obj2 = this.j0;
        switch (b) {
            case 0:
                yh yhVar = new yh((ai) obj2, ek1Var, (byte) 0);
                yhVar.i0 = obj;
                return yhVar;
            case 1:
                yh yhVar2 = new yh((yq) obj2, ek1Var, (byte) 1);
                yhVar2.i0 = obj;
                return yhVar2;
            default:
                yh yhVar3 = new yh((h13) obj2, ek1Var, (byte) 2);
                yhVar3.i0 = obj;
                return yhVar3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        if (r0 == r7) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
    
        if (r0 == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e4, code lost:
    
        if (r6 == r7) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f9, code lost:
    
        if (r6 != r7) goto L52;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f9 -> B:52:0x00fe). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        bu8 bu8Var;
        Object objB;
        Object objD;
        kn6 kn6Var;
        Object obj2;
        Object objE;
        bu8 bu8Var2;
        Object objH;
        Object objJ;
        byte b = this.Z;
        int i = 0;
        kn6 kn6Var2 = kn6.Y;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.j0;
        jm1 jm1Var = jm1.X;
        byte b2 = 2;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                ai aiVar = (ai) obj3;
                byte b3 = this.h0;
                if (b3 != 0) {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            bu8Var = (bu8) this.i0;
                            x32.R(obj);
                            objD = obj;
                            List list = ((jn6) objD).a;
                            ArrayList arrayList = new ArrayList(list.size());
                            int size = list.size();
                            for (int i2 = i; i2 < size; i2++) {
                                Object obj4 = list.get(i2);
                                if (((rn6) obj4).d) {
                                    arrayList.add(obj4);
                                }
                            }
                            int size2 = arrayList.size();
                            int i3 = i;
                            while (true) {
                                if (i3 < size2) {
                                    obj2 = arrayList.get(i3);
                                    kn6Var = kn6Var2;
                                    if (!qn6.a(((rn6) obj2).a, aiVar.h)) {
                                        i3++;
                                        kn6Var2 = kn6Var;
                                    }
                                } else {
                                    kn6Var = kn6Var2;
                                    obj2 = null;
                                }
                            }
                            rn6 rn6Var = (rn6) obj2;
                            if (rn6Var == null) {
                                rn6Var = (rn6) i81.L0(arrayList);
                            }
                            if (rn6Var != null) {
                                aiVar.h = rn6Var.a;
                                aiVar.b = rn6Var.c;
                            }
                            if (arrayList.isEmpty()) {
                                aiVar.h = -1L;
                                break;
                            } else {
                                kn6Var2 = kn6Var;
                                i = 0;
                                this.i0 = bu8Var;
                                this.h0 = (byte) 2;
                                objD = bu8Var.d(kn6Var2, this);
                                break;
                            }
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        bu8Var = (bu8) this.i0;
                        x32.R(obj);
                        objB = obj;
                    }
                } else {
                    x32.R(obj);
                    bu8Var = (bu8) this.i0;
                    this.i0 = bu8Var;
                    this.h0 = (byte) 1;
                    objB = ly8.b(bu8Var, this, 2);
                    break;
                }
                rn6 rn6Var2 = (rn6) objB;
                aiVar.h = rn6Var2.a;
                aiVar.b = rn6Var2.c;
                this.i0 = bu8Var;
                this.h0 = (byte) 2;
                objD = bu8Var.d(kn6Var2, this);
            case 1:
                bu8 bu8Var3 = (bu8) this.i0;
                byte b4 = this.h0;
                if (b4 != 0) {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            x32.R(obj);
                            objE = obj;
                            if (((Boolean) objE) == null) {
                                ((yq) obj3).a();
                                break;
                            }
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                    }
                } else {
                    x32.R(obj);
                    this.i0 = bu8Var3;
                    this.h0 = (byte) 1;
                    if (ly8.a(bu8Var3, false, kn6.X, this) != jm1Var) {
                    }
                    break;
                }
                bw3 bw3Var = new bw3(b2, ek1Var, b2);
                this.i0 = null;
                this.h0 = (byte) 2;
                objE = bu8Var3.E(15000L, bw3Var, this);
                break;
            default:
                byte b5 = this.h0;
                if (b5 != 0) {
                    if (b5 != 1) {
                        if (b5 == 2) {
                            x32.R(obj);
                            objJ = obj;
                            rn6 rn6Var3 = (rn6) objJ;
                            if (rn6Var3 != null) {
                                rn6Var3.a();
                                break;
                            }
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        bu8Var2 = (bu8) this.i0;
                        x32.R(obj);
                        objH = obj;
                    }
                } else {
                    x32.R(obj);
                    bu8Var2 = (bu8) this.i0;
                    this.i0 = bu8Var2;
                    this.h0 = (byte) 1;
                    objH = o42.H(bu8Var2, this);
                    if (objH != jm1Var) {
                    }
                    break;
                }
                rn6 rn6Var4 = (rn6) objH;
                rn6Var4.a();
                ((h13) obj3).b(new dy5(rn6Var4.c));
                this.i0 = null;
                this.h0 = (byte) 2;
                objJ = ly8.j(bu8Var2, kn6Var2, this);
                break;
        }
        return dj9Var;
    }
}
