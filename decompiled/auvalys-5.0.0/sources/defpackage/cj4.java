package defpackage;

import android.app.Notification;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.media.Rating;
import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.util.Log;
import android.util.Size;
import android.util.SparseArray;
import android.view.Surface;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.playback.PlaybackService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class cj4 implements rj0, o65, gu5, rk3, nj0, h42, x94, is1, xw6, nx5 {
    public Object X;

    public cj4(byte b) {
        switch (b) {
            case 13:
                this.X = new Bundle();
                break;
            case 21:
                this.X = Build.VERSION.SDK_INT >= 28 ? new r24((byte) 25) : new r24((byte) 26);
                break;
            case 24:
                this.X = new sy4();
                break;
            default:
                this.X = new bq5();
                new HashMap();
                break;
        }
    }

    public static lk3 w(nk3 nk3Var) {
        if (nk3Var == null) {
            return null;
        }
        return new lk3(nk3Var, new Size(nk3Var.b(), nk3Var.a()), new fn0(new rv9(null, rx8.b, nk3Var.Y().g())));
    }

    public void A(int i, long j) throws m86 {
        q75 q75Var = (q75) this.X;
        if (i == 240) {
            if (q75Var.z) {
                return;
            }
            q75Var.g(i);
            if (q75Var.H == -1) {
                q75Var.H = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (q75Var.z) {
                return;
            }
            q75Var.g(i);
            if (q75Var.G == -1) {
                q75Var.G = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw m86.a(null, "ContentEncodingOrder " + j + " not supported");
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw m86.a(null, "ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    q75Var.h(i);
                    q75Var.y.e = 2;
                    return;
                }
                if (i2 == 2) {
                    q75Var.h(i);
                    q75Var.y.e = 1;
                    return;
                } else if (i2 == 17) {
                    q75Var.h(i);
                    q75Var.y.e = 3;
                    return;
                } else if (i2 != 33) {
                    q75Var.h(i);
                    q75Var.y.e = -1;
                    return;
                } else {
                    q75Var.h(i);
                    q75Var.y.e = 5;
                    return;
                }
            case 136:
                q75Var.h(i);
                q75Var.y.Y = j == 1;
                return;
            case 155:
                q75Var.Q = q75Var.n(j);
                return;
            case 159:
                q75Var.h(i);
                q75Var.y.Q = (int) j;
                return;
            case 176:
                q75Var.h(i);
                q75Var.y.n = (int) j;
                return;
            case 179:
                if (q75Var.z) {
                    return;
                }
                q75Var.g(i);
                q75Var.E = q75Var.n(j);
                return;
            case 186:
                q75Var.h(i);
                q75Var.y.o = (int) j;
                return;
            case 215:
                q75Var.h(i);
                q75Var.y.d = (int) j;
                return;
            case 231:
                q75Var.M = q75Var.n(j);
                return;
            case 238:
                q75Var.X = (int) j;
                return;
            case 247:
                if (q75Var.z) {
                    return;
                }
                q75Var.g(i);
                q75Var.F = (int) j;
                return;
            case 251:
                q75Var.Y = true;
                return;
            case 16871:
                q75Var.h(i);
                q75Var.y.h = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw m86.a(null, "ContentCompAlgo " + j + " not supported");
            case 17029:
                if (j < 1 || j > 2) {
                    throw m86.a(null, "DocTypeReadVersion " + j + " not supported");
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw m86.a(null, "EBMLReadVersion " + j + " not supported");
            case 18401:
                if (j == 5) {
                    return;
                }
                throw m86.a(null, "ContentEncAlgo " + j + " not supported");
            case 18408:
                if (j == 1) {
                    return;
                }
                throw m86.a(null, "AESSettingsCipherMode " + j + " not supported");
            case 21420:
                q75Var.B = j + q75Var.s;
                return;
            case 21432:
                int i3 = (int) j;
                q75Var.h(i);
                if (i3 == 0) {
                    q75Var.y.y = 0;
                    return;
                }
                if (i3 == 1) {
                    q75Var.y.y = 2;
                    return;
                } else if (i3 == 3) {
                    q75Var.y.y = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    q75Var.y.y = 3;
                    return;
                }
            case 21680:
                q75Var.h(i);
                q75Var.y.q = (int) j;
                return;
            case 21682:
                q75Var.h(i);
                q75Var.y.s = (int) j;
                return;
            case 21690:
                q75Var.h(i);
                q75Var.y.r = (int) j;
                return;
            case 21930:
                q75Var.h(i);
                q75Var.y.X = j == 1;
                return;
            case 21938:
                q75Var.h(i);
                p75 p75Var = q75Var.y;
                p75Var.z = true;
                p75Var.p = (int) j;
                return;
            case 21998:
                q75Var.h(i);
                q75Var.y.g = (int) j;
                return;
            case 22186:
                q75Var.h(i);
                q75Var.y.T = j;
                return;
            case 22203:
                q75Var.h(i);
                q75Var.y.U = j;
                return;
            case 25188:
                q75Var.h(i);
                q75Var.y.R = (int) j;
                return;
            case 30114:
                q75Var.Z = j;
                return;
            case 30321:
                q75Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    q75Var.y.t = 0;
                    return;
                }
                if (i4 == 1) {
                    q75Var.y.t = 1;
                    return;
                } else if (i4 == 2) {
                    q75Var.y.t = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    q75Var.y.t = 3;
                    return;
                }
            case 2352003:
                q75Var.h(i);
                q75Var.y.f = (int) j;
                return;
            case 2807729:
                q75Var.t = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        q75Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            q75Var.y.C = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            q75Var.y.C = 1;
                            return;
                        }
                    case 21946:
                        q75Var.h(i);
                        int iJ = v81.j((int) j);
                        if (iJ != -1) {
                            q75Var.y.B = iJ;
                            return;
                        }
                        return;
                    case 21947:
                        q75Var.h(i);
                        q75Var.y.z = true;
                        int i6 = v81.i((int) j);
                        if (i6 != -1) {
                            q75Var.y.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        q75Var.h(i);
                        q75Var.y.D = (int) j;
                        return;
                    case 21949:
                        q75Var.h(i);
                        q75Var.y.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lg5 B(yk3 yk3Var, Object obj, j26 j26Var, u02 u02Var) {
        String str;
        String strN;
        ri0 ri0Var = yk3Var.i;
        Map map = yk3Var.d;
        if (ri0Var != ri0.DISABLED) {
            List list = ((p77) this.X).d.c;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    g76 g76Var = (g76) list.get(i);
                    qk qkVar = (qk) g76Var.X;
                    if (((k21) g76Var.Y).d(obj)) {
                        qkVar.getClass();
                        switch (qkVar.a) {
                            case 0:
                                el9 el9Var = (el9) obj;
                                if (!tt3.o0(el9Var.c, "android.resource")) {
                                    str = null;
                                    break;
                                } else {
                                    Configuration configuration = j26Var.a.getResources().getConfiguration();
                                    Bitmap.Config[] configArr = fo9.a;
                                    str = el9Var + ":" + (configuration.uiMode & 48);
                                    break;
                                }
                            case 1:
                                el9 el9Var2 = (el9) obj;
                                String str2 = el9Var2.c;
                                if ((str2 == null || str2.equals("file")) && el9Var2.e != null) {
                                    Bitmap.Config[] configArr2 = fo9.a;
                                    if ((!tt3.o0(el9Var2.c, "file") || !tt3.o0(i81.L0(ym8.o(el9Var2)), "android_asset")) && ((Boolean) y12.X(j26Var, al3.c)).booleanValue() && (strN = ym8.n(el9Var2)) != null) {
                                        ap2 ap2Var = j26Var.f;
                                        String str3 = v86.Y;
                                        str = el9Var2 + "-" + ((Long) ap2Var.B(r24.x(strN)).g);
                                        break;
                                    }
                                }
                                break;
                            default:
                                str = ((el9) obj).a;
                                break;
                        }
                        if (str != null) {
                        }
                    }
                    i++;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                if (((List) y12.W(yk3Var, al3.a)).isEmpty()) {
                    return new lg5(str, map);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("coil#size", j26Var.b.toString());
                return new lg5(str, linkedHashMap);
            }
        }
        return null;
    }

    public void C(Exception exc) {
        r55.N("MediaCodecAudioRenderer", "Audio sink error", exc);
        yq3 yq3Var = ((c95) this.X).M1;
        Handler handler = (Handler) yq3Var.Y;
        if (handler != null) {
            handler.post(new e00(yq3Var, (Object) exc, (byte) 7));
        }
    }

    public void D(b87 b87Var, Throwable th, kg7 kg7Var) {
        String str;
        int i;
        Object tg7Var;
        hg0 hg0Var = (hg0) this.X;
        if (kg7Var == null || 400 > (i = kg7Var.h0) || i >= 500) {
            str = null;
        } else {
            try {
                p34 p34Var = ua8.a;
                tg7Var = ua8.a(kg7Var.p().s());
            } catch (Throwable th2) {
                tg7Var = new tg7(th2);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            str = (String) tg7Var;
        }
        hg0Var.b(new bn4(kg7Var != null ? Integer.valueOf(kg7Var.h0) : null, str));
        hg0Var.d(null);
    }

    public void E(String str, List list, Bundle bundle, Bundle bundle2) throws RemoteException {
        Bundle bundle3 = new Bundle();
        bundle3.putString("data_media_item_id", str);
        bundle3.putBundle("data_options", bundle);
        bundle3.putBundle("data_notify_children_changed_options", bundle2);
        if (list != null) {
            bundle3.putParcelableArrayList("data_media_item_list", o32.w(list, MediaBrowserCompat$MediaItem.CREATOR));
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.arg1 = 2;
        messageObtain.setData(bundle3);
        ((Messenger) this.X).send(messageObtain);
    }

    public xi F(z44 z44Var, rg rgVar) {
        long j;
        boolean z;
        long jF;
        sy4 sy4Var = (sy4) this.X;
        ArrayList arrayList = (ArrayList) z44Var.Y;
        sy4 sy4Var2 = new sy4(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            tn6 tn6Var = (tn6) arrayList.get(i);
            long j2 = tn6Var.a;
            sn6 sn6Var = (sn6) sy4Var.a(j2);
            if (sn6Var == null) {
                j = tn6Var.b;
                jF = tn6Var.d;
                z = false;
            } else {
                long j3 = sn6Var.a;
                j = j3;
                z = sn6Var.c;
                jF = rgVar.F(sn6Var.b);
            }
            long j4 = tn6Var.a;
            int i2 = i;
            ArrayList arrayList2 = arrayList;
            int i3 = size;
            sy4Var2.c(j4, new rn6(j4, tn6Var.b, tn6Var.d, tn6Var.e, tn6Var.f, j, jF, z, tn6Var.g, tn6Var.i, tn6Var.j, tn6Var.k, tn6Var.l, tn6Var.m));
            boolean z2 = tn6Var.e;
            if (z2) {
                sy4Var.c(j2, new sn6(tn6Var.b, tn6Var.c, z2));
            } else {
                sy4Var.d(j2);
            }
            i = i2 + 1;
            arrayList = arrayList2;
            size = i3;
        }
        return new xi((Object) sy4Var2, (Object) z44Var, (byte) 4);
    }

    public void G(String str, Bitmap bitmap) {
        Integer num = (Integer) xc5.h0.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.X).putParcelable(str, bitmap);
        } else {
            qi0.n(u06.n("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public void H(String str, long j) {
        Integer num = (Integer) xc5.h0.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.X).putLong(str, j);
        } else {
            qi0.n(u06.n("The ", str, " key cannot be used to put a long"));
        }
    }

    public void I(String str, m67 m67Var) {
        float f = m67Var.Y;
        Integer num = (Integer) xc5.h0.get(str);
        if (num != null && num.intValue() != 3) {
            qi0.n(u06.n("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.X;
        Object objNewUnratedRating = m67Var.Z;
        if (objNewUnratedRating == null) {
            boolean zC = m67Var.c();
            int i = m67Var.X;
            if (zC) {
                switch (i) {
                    case 1:
                        objNewUnratedRating = Rating.newHeartRating(i == 1 && f == 1.0f);
                        m67Var.Z = objNewUnratedRating;
                        break;
                    case 2:
                        objNewUnratedRating = Rating.newThumbRating(i == 2 && f == 1.0f);
                        m67Var.Z = objNewUnratedRating;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        objNewUnratedRating = Rating.newStarRating(i, m67Var.b());
                        m67Var.Z = objNewUnratedRating;
                        break;
                    case 6:
                        if (i != 6 || !m67Var.c()) {
                            f = -1.0f;
                        }
                        objNewUnratedRating = Rating.newPercentageRating(f);
                        m67Var.Z = objNewUnratedRating;
                        break;
                    default:
                        objNewUnratedRating = null;
                        break;
                }
            } else {
                objNewUnratedRating = Rating.newUnratedRating(i);
                m67Var.Z = objNewUnratedRating;
            }
        }
        bundle.putParcelable(str, (Parcelable) objNewUnratedRating);
    }

    public void J(String str, String str2) {
        Integer num = (Integer) xc5.h0.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.X).putCharSequence(str, str2);
        } else {
            qi0.n(u06.n("The ", str, " key cannot be used to put a String"));
        }
    }

    public void K(CharSequence charSequence, String str) {
        Integer num = (Integer) xc5.h0.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.X).putCharSequence(str, charSequence);
        } else {
            qi0.n(u06.n("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public void L(String str, Bundle bundle) {
        if (str != null && ((str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) && (bundle == null || !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")))) {
            qi0.n(u06.n("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action ", str, "."));
        } else {
            ((MediaController.TransportControls) this.X).sendCustomAction(str, bundle);
        }
    }

    public void M(Object obj) {
        MediaBrowserService.Result result = (MediaBrowserService.Result) this.X;
        if (!(obj instanceof List)) {
            if (!(obj instanceof Parcel)) {
                result.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
            return;
        }
        List<Parcel> list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        for (Parcel parcel2 : list) {
            parcel2.setDataPosition(0);
            arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
            parcel2.recycle();
        }
        result.sendResult(arrayList);
    }

    public void N(float f) {
        if (f == 0.0f) {
            qi0.n("speed must not be zero");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", f);
        L("android.support.v4.media.session.action.SET_PLAYBACK_SPEED", bundle);
    }

    public void O(r27 r27Var) {
        PlaybackService playbackService = (PlaybackService) this.X;
        xf6 xf6Var = playbackService.C0;
        if (xf6Var == null) {
            tt3.N0("guard");
            throw null;
        }
        xf6Var.d();
        dq1 dq1Var = playbackService.H0;
        if (dq1Var == null) {
            tt3.N0("crossfader");
            throw null;
        }
        dq1Var.b();
        j27 j27Var = playbackService.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        j27Var.s(r27Var);
        playbackService.v();
    }

    public void P(long j, long j2, int i) throws m86 {
        q75 q75Var = (q75) this.X;
        q75Var.j0.getClass();
        if (i == 160) {
            q75Var.Y = false;
            q75Var.Z = 0L;
            return;
        }
        if (i == 174) {
            p75 p75Var = new p75();
            p75Var.n = -1;
            p75Var.o = -1;
            p75Var.p = -1;
            p75Var.q = -1;
            p75Var.r = -1;
            p75Var.s = 0;
            p75Var.t = -1;
            p75Var.u = 0.0f;
            p75Var.v = 0.0f;
            p75Var.w = 0.0f;
            p75Var.x = null;
            p75Var.y = -1;
            p75Var.z = false;
            p75Var.A = -1;
            p75Var.B = -1;
            p75Var.C = -1;
            p75Var.D = 1000;
            p75Var.E = 200;
            p75Var.F = -1.0f;
            p75Var.G = -1.0f;
            p75Var.H = -1.0f;
            p75Var.I = -1.0f;
            p75Var.J = -1.0f;
            p75Var.K = -1.0f;
            p75Var.L = -1.0f;
            p75Var.M = -1.0f;
            p75Var.N = -1.0f;
            p75Var.O = -1.0f;
            p75Var.Q = 1;
            p75Var.R = -1;
            p75Var.S = 8000;
            p75Var.T = 0L;
            p75Var.U = 0L;
            p75Var.W = false;
            p75Var.Y = true;
            p75Var.Z = "eng";
            q75Var.y = p75Var;
            p75Var.a = q75Var.w;
            return;
        }
        if (i == 183) {
            if (q75Var.z) {
                return;
            }
            q75Var.g(i);
            q75Var.F = -1;
            q75Var.G = -1L;
            q75Var.H = -1L;
            return;
        }
        if (i == 187) {
            if (q75Var.z) {
                return;
            }
            q75Var.g(i);
            q75Var.E = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            q75Var.A = -1;
            q75Var.B = -1L;
            return;
        }
        if (i == 20533) {
            q75Var.h(i);
            q75Var.y.i = true;
            return;
        }
        if (i == 21968) {
            q75Var.h(i);
            q75Var.y.z = true;
            return;
        }
        if (i == 408125543) {
            long j3 = q75Var.s;
            if (j3 != -1 && j3 != j) {
                throw m86.a(null, "Multiple Segment elements not supported");
            }
            q75Var.s = j;
            q75Var.r = j2;
            return;
        }
        if (i == 475249515) {
            if (q75Var.z) {
                return;
            }
            q75Var.D = true;
        } else if (i == 524531317 && !q75Var.z) {
            if (q75Var.d && q75Var.K != -1) {
                q75Var.J = true;
            } else {
                q75Var.j0.H(new h70(q75Var.v));
                q75Var.z = true;
            }
        }
    }

    public void Q(int i, String str) throws m86 {
        q75 q75Var = (q75) this.X;
        if (i == 134) {
            q75Var.h(i);
            q75Var.y.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                q75Var.w = str.equals("webm");
                return;
            }
            throw m86.a(null, "DocType " + str + " not supported");
        }
        if (i == 21358) {
            q75Var.h(i);
            q75Var.y.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            q75Var.h(i);
            q75Var.y.Z = str;
        }
    }

    @Override // defpackage.gu5
    public long U0(long j, long j2, int i) {
        pt5 pt5Var = (pt5) this.X;
        if (((Boolean) pt5Var.d.getValue()).booleanValue()) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
            if (fIntBitsToFloat < 0.0f) {
                pt5Var.e += -fIntBitsToFloat;
                pt5Var.f = 0.0f;
                if (!pt5Var.a() && pt5Var.e > pt5Var.a) {
                    pt5Var.b(true);
                }
            } else if (fIntBitsToFloat > 0.0f) {
                pt5Var.f += fIntBitsToFloat;
                pt5Var.e = 0.0f;
                if (pt5Var.a() && pt5Var.f > pt5Var.b) {
                    pt5Var.b(false);
                }
            }
            if (Float.intBitsToFloat((int) (j2 & 4294967295L)) > 0.5f && i == 1 && pt5Var.a()) {
                pt5Var.b(false);
                pt5Var.e = 0.0f;
            }
        } else if (pt5Var.a()) {
            pt5Var.b(false);
            return 0L;
        }
        return 0L;
    }

    @Override // defpackage.rk3
    public int a() {
        return ((xi) this.X).a();
    }

    @Override // defpackage.rk3
    public int b() {
        return ((xi) this.X).b();
    }

    @Override // defpackage.rk3
    public nk3 c() {
        return w(((xi) this.X).c());
    }

    @Override // defpackage.rk3
    public void close() {
        ((xi) this.X).close();
    }

    @Override // defpackage.o65
    public Object d(Object obj, Object obj2) {
        return ((r13) this.X).apply(obj2);
    }

    @Override // defpackage.x94
    public boolean e() {
        return false;
    }

    @Override // defpackage.rk3
    public int f() {
        return ((xi) this.X).f();
    }

    @Override // defpackage.rk3
    public void g() {
        ((xi) this.X).g();
    }

    @Override // defpackage.rk3
    public Surface getSurface() {
        return ((xi) this.X).getSurface();
    }

    @Override // defpackage.xw6
    public void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.xw6
    public void i(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case DictionaryEntry.READING /* 11 */:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.X).setResultCode(i);
    }

    @Override // defpackage.is1
    public js2 j() {
        return ((is1) this.X).j();
    }

    @Override // defpackage.h42
    public pz1 k() {
        return (qz1) this.X;
    }

    @Override // defpackage.x94
    public int l(r02 r02Var, int i) {
        return 0;
    }

    @Override // defpackage.nx5
    public void m(Object obj) {
        ((vi1) this.X).accept(obj);
    }

    @Override // defpackage.x94
    public int n(r02 r02Var, int i) {
        return ((v66) this.X).o;
    }

    @Override // defpackage.rj0
    public Object o(qj0 qj0Var) {
        pk4 pk4Var = (pk4) this.X;
        d6.w("The result can only set once!", pk4Var.j0 == null);
        pk4Var.j0 = qj0Var;
        return "ListFuture[" + this + "]";
    }

    @Override // defpackage.nx5
    public void onError(Throwable th) {
        o32.E("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
    }

    @Override // defpackage.rk3
    public void p(qk3 qk3Var, Executor executor) {
        ((xi) this.X).p(new nv5(this, qk3Var, (byte) 0), executor);
    }

    @Override // defpackage.rk3
    public int q() {
        return ((xi) this.X).q();
    }

    @Override // defpackage.rk3
    public nk3 r() {
        return w(((xi) this.X).r());
    }

    @Override // defpackage.nj0
    public void s(e77 e77Var, kg7 kg7Var) {
        ((lz7) this.X).k(kg7Var);
    }

    @Override // defpackage.is1
    public Object t(v13 v13Var, fk1 fk1Var) {
        return ((is1) this.X).t(new eu6(v13Var, null, (byte) 0), fk1Var);
    }

    public void u(h13 h13Var) {
        PlaybackService playbackService = (PlaybackService) this.X;
        j27 j27Var = playbackService.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        j27Var.w();
        h13Var.b(j27Var.d.a());
        j27Var.r();
        playbackService.v();
    }

    public void v(int i, int i2, en2 en2Var) throws m86 {
        int i3;
        byte b;
        int i4;
        int i5;
        byte b2;
        int i6;
        long j;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        q75 q75Var = (q75) this.X;
        mo9 mo9Var = q75Var.b;
        SparseArray sparseArray = q75Var.c;
        i86 i86Var = q75Var.k;
        i86 i86Var2 = q75Var.i;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (q75Var.O != 2) {
                    return;
                }
                p75 p75Var = (p75) sparseArray.get(q75Var.U);
                int i12 = q75Var.X;
                i86 i86Var3 = q75Var.p;
                if (i12 != 4 || !"V_VP9".equals(p75Var.c)) {
                    en2Var.w(i2);
                    return;
                } else {
                    i86Var3.K(i2);
                    en2Var.readFully(i86Var3.a, 0, i2);
                    return;
                }
            }
            if (i == 16877) {
                q75Var.h(i);
                p75 p75Var2 = q75Var.y;
                int i13 = p75Var2.h;
                if (i13 != 1685485123 && i13 != 1685480259) {
                    en2Var.w(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                p75Var2.P = bArr;
                en2Var.readFully(bArr, 0, i2);
                return;
            }
            if (i == 16981) {
                q75Var.h(i);
                byte[] bArr2 = new byte[i2];
                q75Var.y.j = bArr2;
                en2Var.readFully(bArr2, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr3 = new byte[i2];
                en2Var.readFully(bArr3, 0, i2);
                q75Var.h(i);
                q75Var.y.k = new uc9(1, 0, 0, bArr3);
                return;
            }
            if (i == 21419) {
                Arrays.fill(i86Var.a, (byte) 0);
                en2Var.readFully(i86Var.a, 4 - i2, i2);
                i86Var.N(0);
                q75Var.A = (int) i86Var.C();
                return;
            }
            if (i == 25506) {
                q75Var.h(i);
                byte[] bArr4 = new byte[i2];
                q75Var.y.l = bArr4;
                en2Var.readFully(bArr4, 0, i2);
                return;
            }
            if (i != 30322) {
                throw m86.a(null, "Unexpected id: " + i);
            }
            q75Var.h(i);
            byte[] bArr5 = new byte[i2];
            q75Var.y.x = bArr5;
            en2Var.readFully(bArr5, 0, i2);
            return;
        }
        int i14 = 8;
        if (q75Var.O == 0) {
            q75Var.U = (int) mo9Var.e(en2Var, false, true, 8);
            q75Var.V = mo9Var.b;
            q75Var.Q = -9223372036854775807L;
            q75Var.O = (byte) 1;
            i86Var2.K(0);
        }
        p75 p75Var3 = (p75) sparseArray.get(q75Var.U);
        if (p75Var3 == null) {
            en2Var.w(i2 - q75Var.V);
            q75Var.O = (byte) 0;
            return;
        }
        p75Var3.a0.getClass();
        if (q75Var.O == 1) {
            q75Var.l(en2Var, 3);
            int i15 = (i86Var2.a[2] & 6) >> 1;
            if (i15 == 0) {
                q75Var.S = 1;
                int[] iArr2 = q75Var.T;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length * 2, 1)];
                }
                q75Var.T = iArr2;
                iArr2[0] = (i2 - q75Var.V) - 3;
            } else {
                q75Var.l(en2Var, 4);
                int i16 = (i86Var2.a[3] & 255) + 1;
                q75Var.S = i16;
                int[] iArr3 = q75Var.T;
                if (iArr3 == null) {
                    iArr3 = new int[i16];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i16) {
                        iArr3 = new int[Math.max(iArr3.length * 2, i16)];
                    }
                }
                q75Var.T = iArr3;
                if (i15 == 2) {
                    int i17 = (i2 - q75Var.V) - 4;
                    int i18 = q75Var.S;
                    Arrays.fill(iArr3, 0, i18, i17 / i18);
                } else {
                    if (i15 != 1) {
                        if (i15 != 3) {
                            throw m86.a(null, "Unexpected lacing value: " + i15);
                        }
                        int i19 = 0;
                        int i20 = 0;
                        int i21 = i3;
                        while (true) {
                            int i22 = q75Var.S - 1;
                            int[] iArr4 = q75Var.T;
                            if (i19 >= i22) {
                                b = b3;
                                i4 = i11;
                                iArr4[i22] = ((i2 - q75Var.V) - i21) - i20;
                                break;
                            }
                            iArr4[i19] = i11;
                            int i23 = i21 + 1;
                            q75Var.l(en2Var, i23);
                            if (i86Var2.a[i21] == 0) {
                                throw m86.a(null, "No valid varint length mask found");
                            }
                            int i24 = i11;
                            while (true) {
                                if (i24 >= i14) {
                                    i5 = i14;
                                    b2 = b3;
                                    i6 = i11;
                                    j = 0;
                                    i7 = i23;
                                    break;
                                }
                                i5 = i14;
                                int i25 = 1 << (7 - i24);
                                i6 = i11;
                                if ((i86Var2.a[i21] & i25) != 0) {
                                    i7 = i23 + i24;
                                    q75Var.l(en2Var, i7);
                                    b2 = b3;
                                    j = (~i25) & i86Var2.a[i21] & 255;
                                    while (i23 < i7) {
                                        j = (j << i5) | (i86Var2.a[i23] & 255);
                                        i23++;
                                    }
                                    if (i19 > 0) {
                                        j -= (1 << ((i24 * 7) + 6)) - 1;
                                    }
                                } else {
                                    i24++;
                                    i11 = i6;
                                    i14 = i5;
                                }
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                break;
                            }
                            int i26 = (int) j;
                            int[] iArr5 = q75Var.T;
                            if (i19 != 0) {
                                i26 += iArr5[i19 - 1];
                            }
                            iArr5[i19] = i26;
                            i20 += i26;
                            i19++;
                            i21 = i7;
                            i11 = i6;
                            i14 = i5;
                            b3 = b2;
                        }
                        throw m86.a(null, "EBML lacing sample size out of range.");
                    }
                    int i27 = 0;
                    int i28 = 0;
                    int i29 = i3;
                    while (true) {
                        i8 = q75Var.S - 1;
                        iArr = q75Var.T;
                        if (i27 >= i8) {
                            break;
                        }
                        iArr[i27] = 0;
                        while (true) {
                            i9 = i29 + 1;
                            q75Var.l(en2Var, i9);
                            int i30 = i86Var2.a[i29] & 255;
                            int[] iArr6 = q75Var.T;
                            i10 = iArr6[i27] + i30;
                            iArr6[i27] = i10;
                            if (i30 != 255) {
                                break;
                            } else {
                                i29 = i9;
                            }
                        }
                        i28 += i10;
                        i27++;
                        i29 = i9;
                    }
                    iArr[i8] = ((i2 - q75Var.V) - i29) - i28;
                }
            }
            b = 2;
            i4 = 0;
            byte[] bArr6 = i86Var2.a;
            q75Var.P = q75Var.n((bArr6[1] & 255) | (bArr6[i4] << 8)) + q75Var.M;
            q75Var.W = (p75Var3.e == 1 || (i == 163 && (i86Var2.a[b] & 128) == 128)) ? 1 : i4;
            q75Var.O = b;
            q75Var.R = i4;
        }
        if (i == 163) {
            while (true) {
                int i31 = q75Var.R;
                if (i31 >= q75Var.S) {
                    q75Var.O = (byte) 0;
                    return;
                } else {
                    q75Var.i(p75Var3, ((q75Var.R * p75Var3.f) / 1000) + q75Var.P, q75Var.W, q75Var.o(en2Var, p75Var3, q75Var.T[i31], false), 0);
                    q75Var.R++;
                }
            }
        } else {
            while (true) {
                int i32 = q75Var.R;
                if (i32 >= q75Var.S) {
                    return;
                }
                int[] iArr7 = q75Var.T;
                iArr7[i32] = q75Var.o(en2Var, p75Var3, iArr7[i32], true);
                q75Var.R++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mg5 x(yk3 yk3Var, lg5 lg5Var, e68 e68Var, zo7 zo7Var) {
        mg5 mg5Var;
        boolean zR;
        int iAbs;
        mg5 mg5Var2;
        ri0 ri0Var = yk3Var.i;
        nt6 nt6Var = yk3Var.q;
        if (ri0Var.X) {
            s77 s77VarC = ((p77) this.X).c();
            if (s77VarC != null) {
                synchronized (s77VarC.c) {
                    try {
                        v77 v77Var = (v77) ((LinkedHashMap) ((ie0) s77VarC.a.Z).Z).get(lg5Var);
                        mg5Var = v77Var != null ? new mg5(v77Var.a, v77Var.b) : null;
                        if (mg5Var == null) {
                            jd1 jd1Var = s77VarC.b;
                            ArrayList arrayList = (ArrayList) ((LinkedHashMap) jd1Var.Z).get(lg5Var);
                            if (arrayList == null) {
                                mg5Var = null;
                            } else {
                                int size = arrayList.size();
                                int i = 0;
                                while (true) {
                                    if (i >= size) {
                                        mg5Var2 = null;
                                        break;
                                    }
                                    x77 x77Var = (x77) arrayList.get(i);
                                    ti3 ti3Var = (ti3) x77Var.a.get();
                                    mg5Var2 = ti3Var != null ? new mg5(ti3Var, x77Var.b) : null;
                                    if (mg5Var2 != null) {
                                        break;
                                    }
                                    i++;
                                }
                                jd1Var.g();
                                mg5Var = mg5Var2;
                            }
                        }
                        if (mg5Var != null && !mg5Var.a.d()) {
                            synchronized (s77VarC.c) {
                                ie0 ie0Var = (ie0) s77VarC.a.Z;
                                Object objRemove = ((LinkedHashMap) ie0Var.Z).remove(lg5Var);
                                if (objRemove != null) {
                                    ie0Var.Y = ie0Var.g() - ie0Var.j(lg5Var, objRemove);
                                    ie0Var.d(lg5Var, objRemove, null);
                                }
                                if (objRemove != null) {
                                }
                                if (((LinkedHashMap) s77VarC.b.Z).remove(lg5Var) != null) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                mg5Var = null;
            }
            if (mg5Var != null) {
                ti3 ti3Var2 = mg5Var.a;
                jc0 jc0Var = ti3Var2 instanceof jc0 ? (jc0) ti3Var2 : null;
                if (jc0Var == null) {
                    zR = true;
                } else {
                    Bitmap.Config config = jc0Var.a.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    zR = xd5.r(yk3Var, config);
                }
                if (zR) {
                    String str = (String) lg5Var.b.get("coil#size");
                    if (str == null) {
                        Object obj = mg5Var.b.get("coil#is_sampled");
                        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                        if ((bool != null ? bool.booleanValue() : false) || (!tt3.o0(e68Var, e68.c) && nt6Var != nt6.Y)) {
                            int iB = ti3Var2.b();
                            int iA = ti3Var2.a();
                            e68 e68Var2 = ti3Var2 instanceof jc0 ? (e68) y12.W(yk3Var, al3.b) : e68.c;
                            v22 v22Var = e68Var.a;
                            int i2 = v22Var instanceof t22 ? ((t22) v22Var).a : Integer.MAX_VALUE;
                            v22 v22Var2 = e68Var2.a;
                            int iMin = Math.min(i2, v22Var2 instanceof t22 ? ((t22) v22Var2).a : Integer.MAX_VALUE);
                            v22 v22Var3 = e68Var.b;
                            int i3 = v22Var3 instanceof t22 ? ((t22) v22Var3).a : Integer.MAX_VALUE;
                            v22 v22Var4 = e68Var2.b;
                            int iMin2 = Math.min(i3, v22Var4 instanceof t22 ? ((t22) v22Var4).a : Integer.MAX_VALUE);
                            double d = iMin / iB;
                            double d2 = iMin2 / iA;
                            int iOrdinal = ((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? zo7.Y : zo7Var).ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    k91.d();
                                    return null;
                                }
                                if (d < d2) {
                                    iAbs = Math.abs(iMin - iB);
                                    if (iAbs > 1) {
                                        int iOrdinal2 = nt6Var.ordinal();
                                        if (iOrdinal2 != 0) {
                                            if (iOrdinal2 != 1) {
                                                k91.d();
                                                return null;
                                            }
                                            if (d <= 1.0d) {
                                            }
                                        } else if (d == 1.0d) {
                                        }
                                    }
                                } else {
                                    iAbs = Math.abs(iMin2 - iA);
                                    d = d2;
                                    if (iAbs > 1) {
                                    }
                                }
                            } else if (d > d2) {
                                iAbs = Math.abs(iMin - iB);
                                if (iAbs > 1) {
                                }
                            } else {
                                iAbs = Math.abs(iMin2 - iA);
                                d = d2;
                                if (iAbs > 1) {
                                }
                            }
                        }
                        return mg5Var;
                    }
                    if (str.equals(e68Var.toString())) {
                        return mg5Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.nj0
    public void y(e77 e77Var, IOException iOException) {
        ((lz7) this.X).l(iOException);
    }

    public el2 z() {
        el2 el2Var = ((PlaybackService) this.X).p0;
        if (el2Var != null) {
            return el2Var;
        }
        tt3.N0("exo");
        throw null;
    }

    public /* synthetic */ cj4(Object obj) {
        this.X = obj;
    }

    public cj4(Notification notification) {
        notification.getClass();
        this.X = notification;
    }
}
