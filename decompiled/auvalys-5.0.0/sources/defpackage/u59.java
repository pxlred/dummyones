package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u59 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ b69 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u59(b69 b69Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = b69Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                long j = ((dy5) obj).a;
                return new u59(this.k0, (ek1) obj2, (byte) 0).q(dj9Var);
            default:
                return ((u59) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        b69 b69Var = this.k0;
        switch (b) {
            case 0:
                return new u59(b69Var, ek1Var, (byte) 0);
            default:
                return new u59(b69Var, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x016c  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object x21Var;
        Object cpVar;
        CharSequence text;
        CharSequence charSequence;
        int i;
        Spanned spanned;
        cp cpVar2;
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        b69 b69Var = this.k0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (b69Var.t(this) == jm1Var) {
                    }
                } else if (b2 == 1) {
                    x32.R(obj);
                } else if (b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                g76 g76VarF = b69Var.f();
                if (g76VarF != null) {
                    String str = (String) g76VarF.X;
                    long j = ((q79) g76VarF.Y).a;
                    qe6 qe6Var = b69Var.i;
                    if (qe6Var != null) {
                        this.j0 = (byte) 2;
                        Object objD = ((ue6) qe6Var).d(str, j, this);
                        if (objD != jm1Var) {
                            objD = dj9Var;
                        }
                        if (objD == jm1Var) {
                        }
                    }
                }
                break;
            default:
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    e31 e31Var = b69Var.g;
                    if (e31Var != null) {
                        this.j0 = (byte) 1;
                        ClipData primaryClip = ((bg) e31Var).a.n().getPrimaryClip();
                        x21Var = primaryClip != null ? new x21(primaryClip) : null;
                        if (x21Var == jm1Var) {
                        }
                    }
                } else if (b3 == 1) {
                    x32.R(obj);
                    x21Var = obj;
                } else if (b3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    cpVar = obj;
                    cpVar2 = (cp) cpVar;
                    if (cpVar2 != null && b69Var.h()) {
                        ap apVar = new ap(jp8.h(b69Var.l(), b69Var.l().a.Y.length()));
                        apVar.a(cpVar2);
                        cp cpVarH = apVar.h();
                        cp cpVarG = jp8.g(b69Var.l(), b69Var.l().a.Y.length());
                        ap apVar2 = new ap(cpVarH);
                        apVar2.a(cpVarG);
                        cp cpVarH2 = apVar2.h();
                        int length = cpVar2.Y.length() + q79.f(b69Var.l().b);
                        b69Var.c.b(b69.b(cpVarH2, or8.a(length, length)));
                        b69Var.r(o83.X);
                        b69Var.a.e = true;
                    }
                    break;
                }
                x21 x21Var2 = (x21) x21Var;
                if (x21Var2 != null) {
                    this.j0 = (byte) 2;
                    int i2 = 0;
                    ClipData.Item itemAt = x21Var2.a.getItemAt(0);
                    if (itemAt == null || (text = itemAt.getText()) == null) {
                        cpVar = null;
                    } else if (text instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned2.getSpans(0, spanned2.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        annotationArr.getClass();
                        int length2 = annotationArr.length - 1;
                        if (length2 >= 0) {
                            int i3 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i3];
                                if (tt3.o0(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned2.getSpanStart(annotation);
                                    int spanEnd = spanned2.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    lt1 lt1Var = new lt1();
                                    Parcel parcelObtain = Parcel.obtain();
                                    lt1Var.a = parcelObtain;
                                    byte[] bArrDecode = Base64.decode(value, i2);
                                    parcelObtain.unmarshall(bArrDecode, i2, bArrDecode.length);
                                    parcelObtain.setDataPosition(i2);
                                    Parcel parcel = lt1Var.a;
                                    di7 di7Var = l91.u;
                                    long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                                    i = i2;
                                    spanned = spanned2;
                                    long jM = hk8.m(0L, Float.NaN);
                                    long jM2 = hk8.m(0L, Float.NaN);
                                    long jA = jD;
                                    long jB = jM;
                                    long jD2 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                                    ax2 ax2Var = null;
                                    ww2 ww2Var = null;
                                    xw2 xw2Var = null;
                                    String string = null;
                                    la0 la0Var = null;
                                    m69 m69Var = null;
                                    l49 l49Var = null;
                                    g08 g08Var = null;
                                    while (parcel.dataAvail() > 1) {
                                        byte b4 = parcel.readByte();
                                        if (b4 == 1) {
                                            if (parcel.dataAvail() >= 8) {
                                                jA = lt1Var.a();
                                            } else {
                                                charSequence = text;
                                            }
                                        } else if (b4 == 2) {
                                            if (parcel.dataAvail() >= 5) {
                                                jB = lt1Var.b();
                                            } else {
                                                charSequence = text;
                                            }
                                        } else if (b4 == 3) {
                                            if (parcel.dataAvail() >= 4) {
                                                ax2Var = new ax2(parcel.readInt());
                                            } else {
                                                charSequence = text;
                                            }
                                        } else if (b4 == 4) {
                                            if (parcel.dataAvail() >= 1) {
                                                byte b5 = parcel.readByte();
                                                ww2Var = new ww2((b5 != 0 && b5 == 1) ? 1 : i);
                                            } else {
                                                charSequence = text;
                                            }
                                        } else if (b4 == 5) {
                                            if (parcel.dataAvail() >= 1) {
                                                byte b6 = parcel.readByte();
                                                if (b6 != 0) {
                                                    int i4 = b6 == 1 ? 65535 : b6 == 3 ? 2 : b6 == 2 ? 1 : i;
                                                    xw2Var = new xw2(i4);
                                                }
                                            } else {
                                                charSequence = text;
                                            }
                                        } else if (b4 == 6) {
                                            string = parcel.readString();
                                        } else if (b4 == 7) {
                                            if (parcel.dataAvail() >= 5) {
                                                jM2 = lt1Var.b();
                                            } else {
                                                charSequence = text;
                                            }
                                        } else if (b4 == 8) {
                                            if (parcel.dataAvail() >= 4) {
                                                la0Var = new la0(parcel.readFloat());
                                            } else {
                                                charSequence = text;
                                            }
                                        } else if (b4 == 9) {
                                            if (parcel.dataAvail() >= 8) {
                                                m69Var = new m69(parcel.readFloat(), parcel.readFloat());
                                            } else {
                                                charSequence = text;
                                            }
                                        } else if (b4 != 10) {
                                            if (b4 != 11) {
                                                charSequence = text;
                                                if (b4 == 12) {
                                                    if (parcel.dataAvail() >= 20) {
                                                        text = charSequence;
                                                        g08Var = new g08(lt1Var.a(), (Float.floatToRawIntBits(parcel.readFloat()) << 32) | (Float.floatToRawIntBits(parcel.readFloat()) & 4294967295L), parcel.readFloat());
                                                    }
                                                }
                                            } else if (parcel.dataAvail() >= 4) {
                                                int i5 = parcel.readInt();
                                                int i6 = (i5 & 2) != 0 ? 1 : i;
                                                int i7 = (i5 & 1) != 0 ? 1 : i;
                                                l49 l49Var2 = l49.d;
                                                l49 l49Var3 = l49.c;
                                                if (i6 == 0 || i7 == 0) {
                                                    charSequence = text;
                                                    l49Var = i6 != 0 ? l49Var2 : i7 != 0 ? l49Var3 : l49.b;
                                                } else {
                                                    List listZ = r55.Z(l49Var2, l49Var3);
                                                    Integer numValueOf = Integer.valueOf(i);
                                                    int size = listZ.size();
                                                    int i8 = i;
                                                    while (i8 < size) {
                                                        numValueOf = Integer.valueOf(((l49) listZ.get(i8)).a | numValueOf.intValue());
                                                        i8++;
                                                        text = text;
                                                    }
                                                    charSequence = text;
                                                    l49Var = new l49(numValueOf.intValue());
                                                }
                                            } else {
                                                charSequence = text;
                                            }
                                            text = charSequence;
                                        } else if (parcel.dataAvail() >= 8) {
                                            jD2 = lt1Var.a();
                                        } else {
                                            charSequence = text;
                                        }
                                        arrayList.add(new bp(spanStart, spanEnd, new ke8(jA, jB, ax2Var, ww2Var, xw2Var, (aw2) null, string, jM2, la0Var, m69Var, (vw4) null, jD2, l49Var, g08Var, 49152)));
                                    }
                                    charSequence = text;
                                    arrayList.add(new bp(spanStart, spanEnd, new ke8(jA, jB, ax2Var, ww2Var, xw2Var, (aw2) null, string, jM2, la0Var, m69Var, (vw4) null, jD2, l49Var, g08Var, 49152)));
                                } else {
                                    charSequence = text;
                                    i = i2;
                                    spanned = spanned2;
                                }
                                if (i3 != length2) {
                                    i3++;
                                    i2 = i;
                                    spanned2 = spanned;
                                    text = charSequence;
                                }
                            }
                        } else {
                            charSequence = text;
                        }
                        cpVar = new cp(charSequence.toString(), arrayList, ge2.X);
                    } else {
                        cpVar = new cp(text.toString());
                    }
                    if (cpVar == jm1Var) {
                    }
                    cpVar2 = (cp) cpVar;
                    if (cpVar2 != null) {
                        ap apVar3 = new ap(jp8.h(b69Var.l(), b69Var.l().a.Y.length()));
                        apVar3.a(cpVar2);
                        cp cpVarH3 = apVar3.h();
                        cp cpVarG2 = jp8.g(b69Var.l(), b69Var.l().a.Y.length());
                        ap apVar22 = new ap(cpVarH3);
                        apVar22.a(cpVarG2);
                        cp cpVarH22 = apVar22.h();
                        int length3 = cpVar2.Y.length() + q79.f(b69Var.l().b);
                        b69Var.c.b(b69.b(cpVarH22, or8.a(length3, length3)));
                        b69Var.r(o83.X);
                        b69Var.a.e = true;
                    }
                }
                break;
        }
        return dj9Var;
    }
}
