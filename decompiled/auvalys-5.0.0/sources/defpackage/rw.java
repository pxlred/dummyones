package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class rw {
    public static hl3 J;
    public static hl3 K;
    public static final us d;
    public static final vs e;
    public static final vs f;
    public static final ce1 o;
    public static final ce1 p;
    public static final ce1 q;
    public static final int[] a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final us c = new us(3);
    public static final n69 g = new n69(21);
    public static final n69 h = new n69(23);
    public static final n69 i = new n69(22);
    public static final double[][] j = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[][] k = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};
    public static final double[] l = {95.047d, 100.0d, 108.883d};
    public static final ce1 m = new ce1(-796775262, false, new wa1(10));
    public static final ce1 n = new ce1(1925501225, false, new wa1(29));
    public static final ce1 r = new ce1(-1112295631, false, new me1(6));
    public static final ce1 s = new ce1(-1274096018, false, new me1(7));
    public static final ce1 t = new ce1(1867190205, false, new me1(8));
    public static final ce1 u = new ce1(1485909186, false, new le1(25));
    public static final Object v = new Object();
    public static final float[] w = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
    public static final long[] x = {-6499023860262858360L, -3512093806901185046L, -9112587656954322510L, -6779048552765515233L, -3862124672529506138L, -215969822234494768L, -7052510166537641086L, -4203951689744663454L, -643253593753441413L, -7319562523736982739L, -4537767136243840520L, -1060522901877412746L, -7580355841314464822L, -4863758783215693124L, -1468012460592228501L, -7835036815511224669L, -5182110000961642932L, -1865951482774665761L, -8083748704375247957L, -5492999862041672042L, -2254563809124702148L, -8326631408344020699L, -5796603242002637969L, -2634068034075909558L, -8563821548938525330L, -6093090917745768758L, -3004677628754823043L, -8795452545612846258L, -6382629663588669919L, -3366601061058449494L, -9021654690802612790L, -6665382345075878084L, -3720041912917459700L, -38366372719436721L, -6941508010590729807L, -4065198994811024355L, -469812725086392539L, -7211161980820077193L, -4402266457597708587L, -891147053569747830L, -7474495936122174250L, -4731433901725329908L, -1302606358729274481L, -7731658001846878407L, -5052886483881210105L, -1704422086424124727L, -7982792831656159810L, -5366805021142811859L, -2096820258001126919L, -8228041688891786181L, -5673366092687344822L, -2480021597431793123L, -8467542526035952558L, -5972742139117552794L, -2854241655469553088L, -8701430062309552536L, -6265101559459552766L, -3219690930897053053L, -8929835859451740015L, -6550608805887287114L, -3576574988931720989L, -9152888395723407474L, -6829424476226871438L, -3925094576856201394L, -294682202642863838L, -7101705404292871755L, -4265445736938701790L, -720121152745989333L, -7367604748107325189L, -4597819916706768583L, -1135588877456072824L, -7627272076051127371L, -4922404076636521310L, -1541319077368263733L, -7880853450996246689L, -5239380795317920458L, -1937539975720012668L, -8128491512466089774L, -5548928372155224313L, -2324474446766642487L, -8370325556870233411L, -5851220927660403859L, -2702340141148116920L, -8606491615858654931L, -6146428501395930760L, -3071349608317525546L, -8837122532839535322L, -6434717147622031249L, -3431710416100151157L, -9062348037703676329L, -6716249028702207507L, -3783625267450371480L, -117845565885576446L, -6991182506319567135L, -4127292114472071014L, -547429124662700864L, -7259672230555269896L, -4462904269766699466L, -966944318780986428L, -7521869226879198374L, -4790650515171610063L, -1376627125537124675L, -7777920981101784778L, -5110715207949843068L, -1776707991509915931L, -8027971522334779313L, -5423278384491086237L, -2167411962186469893L, -8272161504007625539L, -5728515861582144020L, -2548958808550292121L, -8510628282985014432L, -6026599335303880135L, -2921563150702462265L, -8743505996830120772L, -6317696477610263061L, -3285434578585440922L, -8970925639256982432L, -6601971030643840136L, -3640777769877412266L, -9193015133814464522L, -6879582898840692749L, -3987792605123478032L, -373054737976959636L, -7150688238876681629L, -4326674280168464132L, -796656831783192261L, -7415439547505577019L, -4657613415954583370L, -1210330751515841308L, -7673985747338482674L, -4980796165745715438L, -1614309188754756393L, -7926472270612804602L, -5296404319838617848L, -2008819381370884406L, -8173041140997884610L, -5604615407819967859L, -2394083241347571919L, -8413831053483314306L, -5905602798426754978L, -2770317479606055818L, -8648977452394866743L, -6199535797066195524L, -3137733727905356501L, -8878612607581929669L, -6486579741050024183L, -3496538657885142324L, -9102865688819295809L, -6766896092596731857L, -3846934097318526917L, -196981603220770742L, -7040642529654063570L, -4189117143640191558L, -624710411122851544L, -7307973034592864071L, -4523280274813692185L, -1042414325089727327L, -7569037980822161435L, -4849611457600313890L, -1450328303573004458L, -7823984217374209643L, -5168294253290374149L, -1848681798185579782L, -8072955151507069220L, -5479507920956448621L, -2237698882768172872L, -8316090829371189901L, -5783427518286599473L, -2617598379430861437L, -8553528014785370254L, -6080224000054324913L, -2988593981640518238L, -8785400266166405755L, -6370064314280619289L, -3350894374423386208L, -9011838011655698236L, -6653111496142234891L, -3704703351750405709L, -19193171260619233L, -6929524759678968877L, -4050219931171323192L, -451088895536766085L, -7199459587351560659L, -4387638465762062920L, -872862063775190746L, -7463067817500576073L, -4717148753448332187L, -1284749923383027329L, -7720497729755473937L, -5038936143766954517L, -1686984161281305242L, -7971894128441897632L, -5353181642124984136L, -2079791034228842266L, -8217398424034108273L, -5660062011615247437L, -2463391496091671392L, -8457148712698376476L, -5959749872445582691L, -2838001322129590460L, -8691279853972075893L, -6252413799037706963L, -3203831230369745799L, -8919923546622172981L, -6538218414850328322L, -3561087000135522498L, -9143208402725783417L, -6817324484979841368L, -3909969587797413806L, -275775966319379353L, -7089889006590693952L, -4250675239810979535L, -701658031336336515L, -7356065297226292178L, -4583395603105477319L, -1117558485454458744L, -7616003081050118571L, -4908317832885260310L, -1523711272679187483L, -7869848573065574033L, -5225624697904579637L, -1920344853953336643L, -8117744561361917258L, -5535494683275008668L, -2307682335666372931L, -8359830487432564938L, -5838102090863318269L, -2685941595151759932L, -8596242524610931813L, -6133617137336276863L, -3055335403242958174L, -8827113654667930715L, -6422206049907525490L, -3416071543957018958L, -9052573742614218705L, -6704031159840385477L, -3768352931373093942L, -98755145788979524L, -6979250993759194058L, -4112377723771604669L, -528786136287117932L, -7248020362820530564L, -4448339435098275301L, -948738275445456222L, -7510490449794491995L, -4776427043815727089L, -1358847786342270957L, -7766808894105001205L, -5096825099203863602L, -1759345355577441598L, -8017119874876982855L, -5409713825168840664L, -2150456263033662926L, -8261564192037121185L, -5715269221619013577L, -2532400508596379068L, -8500279345513818773L, -6013663163464885563L, -2905392935903719049L, -8733399612580906262L, -6305063497298744923L, -3269643353196043250L, -8961056123388608887L, -6589634135808373205L, -3625356651333078602L, -9183376934724255983L, -6867535149977932074L, -3972732919045027189L, -354230130378896082L, -7138922859127891907L, -4311967555482476980L, -778273425925708321L, -7403949918844649557L, -4643251380128424042L, -1192378206733142148L, -7662765406849295699L, -4966770740134231719L, -1596777406740401745L, -7915514906853832947L, -5282707615139903279L, -1991698500497491195L, -8162340590452013853L, -5591239719637629412L, -2377363631119648861L, -8403381297090862394L, -5892540602936190089L, -2753989735242849707L, -8638772612167862923L, -6186779746782440750L, -3121788665050663033L, -8868646943297746252L, -6474122660694794911L, -3480967307441105734L, -9093133594791772940L, -6754730975062328271L, -3831727700400522434L, -177973607073265139L, -7028762532061872568L, -4174267146649952806L, -606147914885053103L, -7296371474444240046L, -4508778324627912153L, -1024286887357502287L, -7557708332239520786L, -4835449396872013078L, -1432625727662628443L, -7812920107430224633L, -5154464115860392887L, -1831394126398103205L, -8062150356639896359L, -5466001927372482545L, -2220816390788215277L, -8305539271883716405L, -5770238071427257602L, -2601111570856684098L, -8543223759426509417L, -6067343680855748868L, -2972493582642298180L, -8775337516792518219L, -6357485877563259869L, -3335171328526686933L, -9002011107970261189L, -6640827866535438582L, -3689348814741910324L, Long.MIN_VALUE, -6917529027641081856L, -4035225266123964416L, -432345564227567616L, -7187745005283311616L, -4372995238176751616L, -854558029293551616L, -7451627795949551616L, -4702848726509551616L, -1266874889709551616L, -7709325833709551616L, -5024971273709551616L, -1669528073709551616L, -7960984073709551616L, -5339544073709551616L, -2062744073709551616L, -8206744073709551616L, -5646744073709551616L, -2446744073709551616L, -8446744073709551616L, -5946744073709551616L, -2821744073709551616L, -8681119073709551616L, -6239712823709551616L, -3187955011209551616L, -8910000909647051616L, -6525815118631426616L, -3545582879861895366L, -9133518327554766460L, -6805211891016070171L, -3894828845342699810L, -256850038250986858L, -7078060301547948643L, -4235889358507547899L, -683175679707046970L, -7344513827457986212L, -4568956265895094861L, -1099509313941480672L, -7604722348854507276L, -4894216917640746191L, -1506085128623544835L, -7858832233030797378L, -5211854272861108819L, -1903131822648998119L, -8106986416796705681L, -5522047002568494197L, -2290872734783229842L, -8349324486880600507L, -5824969590173362730L, -2669525969289315508L, -8585982758446904049L, -6120792429631242157L, -3039304518611664792L, -8817094351773372351L, -6409681921289327535L, -3400416383184271515L, -9042789267131251553L, -6691800565486676537L, -3753064688430957767L, -79644842111309304L, -6967307053960650171L, -4097447799023424810L, -510123730351893109L, -7236356359111015049L, -4433759430461380907L, -930513269649338230L, -7499099821171918250L, -4762188758037509908L, -1341049929119499481L, -7755685233340769032L, -5082920523248573386L, -1741964635633328828L, -8006256924911912374L, -5396135137712502563L, -2133482903713240300L, -8250955842461857044L, -5702008784649933400L, -2515824962385028846L, -8489919629131724885L, -6000713517987268202L, -2889205879056697349L, -8723282702051517699L, -6292417359137009220L, -3253835680493873621L, -8951176327949752869L, -6577284391509803182L, -3609919470959866074L, -9173728696990998152L, -6855474852811359786L, -3957657547586811828L, -335385916056126881L, -7127145225176161157L, -4297245513042813542L, -759870872876129024L, -7392448323188662496L, -4628874385558440216L, -1174406963520662366L, -7651533379841495835L, -4952730706374481889L, -1579227364540714458L, -7904546130479028392L, -5268996644671397586L, -1974559787411859078L, -8151628894773493780L, -5577850100039479321L, -2360626606621961247L, -8392920656779807636L, -5879464802547371641L, -2737644984756826647L, -8628557143114098510L, -6174010410465235234L, -3105826994654156138L, -8858670899299929442L, -6461652605697523899L, -3465379738694516970L, -9083391364325154962L, -6742553186979055799L, -3816505465296431844L, -158945813193151901L, -7016870160886801794L, -4159401682681114339L, -587566084924005019L, -7284757830718584993L, -4494261269970843337L, -1006140569036166268L, -7546366883288685774L, -4821272585683469313L, -1414904713676948737L, -7801844473689174817L, -5140619573684080617L, -1814088448677712867L, -8051334308064652398L, -5452481866653427593L, -2203916314889396588L, -8294976724446954723L, -5757034887131305500L, -2584607590486743971L, -8532908771695296838L, -6054449946191733143L, -2956376414312278525L, -8765264286586255934L, -6344894339805432014L, -3319431906329402113L, -8992173969096958177L, -6628531442943809817L, -3673978285252374367L, -9213765455923815836L, -6905520801477381891L, -4020214983419339459L, -413582710846786420L, -7176018221920323369L, -4358336758973016307L, -836234930288882479L, -7440175859071633406L, -4688533805412153853L, -1248981238337804412L, -7698142301602209614L, -5010991858575374113L, -1652053804791829737L, -7950062655635975442L, -5325892301117581398L, -2045679357969588844L, -8196078626372074883L, -5633412264537705700L, -2430079312244744221L, -8436328597794046994L, -5933724728815170839L, -2805469892591575644L, -8670947710510816634L, -6226998619711132888L, -3172062256211528206L, -8900067937773286985L, -6513398903789220827L, -3530062611309138130L, -9123818159709293187L, -6793086681209228580L, -3879672333084147821L, -237904397927796872L, -7066219276345954901L, -4221088077005055722L, -664674077828931749L, -7332950326284164199L, -4554501889427817345L, -1081441343357383777L, -7593429867239446717L, -4880101315621920492L, -1488440626100012711L, -7847804418953589800L, -5198069505264599346L, -1885900863153361279L, -8096217067111932656L, -5508585315462527915L, -2274045625900771990L, -8338807543829064350L, -5811823411358942533L, -2653093245771290262L, -8575712306248138270L, -6107954364382784934L, -3023256937051093263L, -8807064613298015146L, -6397144748195131028L, -3384744916816525881L, -9032994600651410532L, -6679557232386875260L, -3737760522056206171L, -60514634142869810L, -6955350673980375487L, -4082502324048081455L, -491441886632713915L, -7224680206786528053L, -4419164240055772162L, -912269281642327298L, -7487697328667536418L, -4747935642407032618L, -1323233534581402868L, -7744549986754458649L, -5069001465015685407L, -1724565812842218855L, -7995382660667468640L, -5382542307406947896L, -2116491865831296966L, -8240336443785642460L, -5688734536304665171L, -2499232151953443560L, -8479549122611984081L, -5987750384837592197L, -2873001962619602342L, -8713155254278333320L, -6279758049420528746L, -3238011543348273028L, -8941286242233752499L, -6564921784364802720L, -3594466212028615495L, -9164070410158966541L, -6843401994271320272L, -3942566474411762436L, -316522074587315140L, -7115355324258153819L, -4282508136895304370L, -741449152691742558L, -7380934748073420955L, -4614482416664388289L, -1156417002403097458L, -7640289654143017767L, -4938676049251384305L, -1561659043136842477L, -7893565929601608404L, -5255271393574622601L, -1957403223540890347L, -8140906042354138323L, -5564446534515285000L, -2343872149716718346L, -8382449121214030822L, -5866375383090150624L, -2721283210435300376L, -8618331034163144591L, -6161227774276542835L, -3089848699418290639L, -8848684464777513506L, -6449169562544503978L, -3449775934753242068L, -9073638986861858149L, -6730362715149934782L, -3801267375510030573L, -139898200960150313L, -7004965403241175802L, -4144520735624081848L, -568964901102714406L, -7273132090830278360L, -4479729095110460046L, -987975350460687153L, -7535013621679011327L, -4807081008671376254L, -1397165242411832414L, -7790757304148477115L, -5126760611758208489L, -1796764746270372707L, -8040506994060064798L, -5438947724147693094L, -2186998636757228463L, -8284403175614349646L, -5743817951090549153L, -2568086420435798537L, -8522583040413455942L, -6041542782089432023L, -2940242459184402125L, -8755180564631333184L, -6332289687361778576L, -3303676090774835316L, -8982326584375353929L, -6616222212041804507L, -3658591746624867729L, -9204148869281624187L, -6893500068174642330L, -4005189066790915008L, -394800315061255856L, -7164279224554366766L, -4343663012265570553L, -817892746904575288L, -7428711994456441411L, -4674203974643163860L, -1231068949876566920L, -7686947121313936181L, -4996997883215032323L, -1634561335591402499L, -7939129862385708418L, -5312226309554747619L, -2028596868516046619L, -8185402070463610993L};
    public static final yx9 y = new yx9(0.31006f, 0.31616f);
    public static final yx9 z = new yx9(0.34567f, 0.3585f);
    public static final yx9 A = new yx9(0.32168f, 0.33767f);
    public static final yx9 B = new yx9(0.31271f, 0.32902f);
    public static final float[] C = {0.964212f, 1.0f, 0.825188f};
    public static final byte[] D = {0, 15, 8, 7, 4, 11, 12, 3, 2, 13, 10, 5, 6, 9, 14, 1};
    public static final byte[] E = {0, 9, 6, 3, 4, 5, 8, 1, 2, 7};
    public static final StackTraceElement[] F = new StackTraceElement[0];
    public static final long[] G = new long[0];
    public static final byte[] H = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] I = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    static {
        byte b2 = 2;
        d = new us(b2);
        byte b3 = 1;
        e = new vs(b3);
        byte b4 = 0;
        f = new vs(b4);
        o = new ce1(1784344008, false, new le1(b4));
        p = new ce1(409616055, false, new le1(b3));
        q = new ce1(-1126546162, false, new de1(b2));
    }

    public static boolean B(en2 en2Var) {
        i86 i86Var = new i86(8);
        int i2 = as3.a(en2Var, i86Var).X;
        if (i2 != 1380533830 && i2 != 1380333108) {
            return false;
        }
        en2Var.z(i86Var.a, 0, 4);
        i86Var.N(0);
        int iM = i86Var.m();
        if (iM == 1463899717) {
            return true;
        }
        r55.M("WavHeaderReader", "Unsupported form type: " + iM);
        return false;
    }

    public static String C(String str) {
        String string = str != null ? rp8.D0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() != 0 && string.length() <= 300) {
            int i2 = 0;
            while (true) {
                if (i2 < string.length()) {
                    char cCharAt = string.charAt(i2);
                    if (y76.L(cCharAt) || Character.isISOControl(cCharAt) || cCharAt == '\\' || cCharAt == '@' || cCharAt == '#') {
                        break;
                    }
                    i2++;
                } else {
                    String strF = hr7.a.f();
                    if (strF != null) {
                        if (zp8.N(string, "/v1/avatars/", false)) {
                            string = strF.concat(string);
                        }
                        if (zp8.N(string, strF.concat("/v1/avatars/"), false)) {
                            String strW0 = rp8.w0(string.substring(strF.length() + 12), '?');
                            if (strW0.length() != 0 && !rp8.S(strW0, '/') && !rp8.R(strW0, "..", false)) {
                                return string;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final ll5 D(ll5 ll5Var, aq5 aq5Var, f13 f13Var, f13 f13Var2) {
        ll5Var.getClass();
        aq5Var.getClass();
        f13Var.getClass();
        return eh9.a0(ll5Var, aq5Var, null, false, null, null, f13Var2, f13Var, 444);
    }

    public static int E(double d2) {
        double d3 = d2 / 100.0d;
        return (int) v62.z(Math.rint((d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d), 0.0d, 255.0d);
    }

    public static final hl3 F() {
        hl3 hl3Var = J;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Bluetooth", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(17.0f, 7.0f, -4.29f, -4.29f);
        w86VarE.e(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f);
        w86VarE.n(6.18f);
        w86VarE.h(7.11f, 5.7f);
        w86VarE.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarE.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarE.h(10.59f, 12.0f);
        w86VarE.h(5.7f, 16.89f);
        w86VarE.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarE.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarE.h(11.0f, 14.41f);
        w86VarE.n(6.18f);
        w86VarE.e(0.0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f);
        w86VarE.h(17.0f, 17.0f);
        w86VarE.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarE.h(13.41f, 12.0f);
        w86VarE.h(17.0f, 8.42f);
        w86VarE.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        w86VarE.c();
        w86VarE.j(13.0f, 5.83f);
        w86VarE.i(1.88f, 1.88f);
        w86VarE.h(13.0f, 9.59f);
        w86VarE.h(13.0f, 5.83f);
        w86VarE.c();
        w86VarE.j(14.88f, 16.29f);
        w86VarE.h(13.0f, 18.17f);
        w86VarE.n(-3.76f);
        w86VarE.i(1.88f, 1.88f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        J = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 G() {
        hl3 hl3Var = K;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Cloud", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(19.35f, 10.04f);
        w86VarD.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        w86VarD.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        w86VarD.d(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
        w86VarD.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        w86VarD.g(13.0f);
        w86VarD.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        w86VarD.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        K = hl3VarD;
        return hl3VarD;
    }

    public static final dt0 H(ek1 ek1Var) {
        Unsafe unsafe;
        dt0 dt0Var;
        dt0 dt0Var2;
        if (!(ek1Var instanceof q32)) {
            return new dt0(1, ek1Var);
        }
        q32 q32Var = (q32) ek1Var;
        ln0 ln0Var = k75.s;
        long j2 = q32.l0;
        loop0: while (true) {
            unsafe = vt.a;
            Object objectVolatile = unsafe.getObjectVolatile(q32Var, j2);
            dt0Var = null;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(q32Var, j2, ln0Var);
                dt0Var2 = null;
                break;
            }
            if (objectVolatile instanceof dt0) {
                do {
                    unsafe = vt.a;
                    if (unsafe.compareAndSwapObject(q32Var, q32.l0, objectVolatile, ln0Var)) {
                        dt0Var2 = (dt0) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(q32Var, j2) == objectVolatile);
            } else if (objectVolatile != ln0Var && !(objectVolatile instanceof Throwable)) {
                ju1.n("Inconsistent state ", objectVolatile);
                return null;
            }
        }
        if (dt0Var2 != null) {
            long j3 = dt0.l0;
            Object objectVolatile2 = unsafe.getObjectVolatile(dt0Var2, j3);
            if (!(objectVolatile2 instanceof fd1) || ((fd1) objectVolatile2).d == null) {
                unsafe.putIntVolatile(dt0Var2, dt0.j0, 536870911);
                unsafe.putObjectVolatile(dt0Var2, j3, h9.X);
                dt0Var = dt0Var2;
            } else {
                dt0Var2.l();
            }
            if (dt0Var != null) {
                return dt0Var;
            }
        }
        return new dt0(2, ek1Var);
    }

    public static int I(bv0 bv0Var) throws m86 {
        int iG = bv0Var.g(4);
        if (iG == 15) {
            if (bv0Var.b() >= 24) {
                return bv0Var.g(24);
            }
            throw m86.a(null, "AAC header insufficient data");
        }
        if (iG < 13) {
            return a[iG];
        }
        throw m86.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static tp3 J(ua2 ua2Var, ve7 ve7Var, long j2, int i2) {
        if ((i2 & 2) != 0) {
            ve7Var = ve7.X;
        }
        if ((i2 & 4) != 0) {
            j2 = 0;
        }
        return new tp3(ua2Var, ve7Var, j2);
    }

    public static boolean K(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static double L(double d2) {
        return d2 > 0.008856451679035631d ? Math.pow(d2, 0.3333333333333333d) : ((d2 * 903.2962962962963d) + 16.0d) / 116.0d;
    }

    public static double[] M(int i2) {
        double dP = P((i2 >> 16) & 255);
        double dP2 = P((i2 >> 8) & 255);
        double dP3 = P(i2 & 255);
        double[][] dArr = j;
        double[] dArr2 = dArr[0];
        double d2 = (dArr2[2] * dP3) + (dArr2[1] * dP2) + (dArr2[0] * dP);
        double[] dArr3 = dArr[1];
        double d3 = (dArr3[2] * dP3) + (dArr3[1] * dP2) + (dArr3[0] * dP);
        double[] dArr4 = dArr[2];
        double d4 = (dArr4[2] * dP3) + (dArr4[1] * dP2) + (dArr4[0] * dP);
        double[] dArr5 = l;
        double d5 = d2 / dArr5[0];
        double d6 = d3 / dArr5[1];
        double d7 = d4 / dArr5[2];
        double dL = L(d5);
        double dL2 = L(d6);
        return new double[]{(116.0d * dL2) - 16.0d, (dL - dL2) * 500.0d, (dL2 - L(d7)) * 200.0d};
    }

    public static double N(double d2) {
        double d3 = d2 * d2 * d2;
        return d3 > 0.008856451679035631d ? d3 : ((116.0d * d2) - 16.0d) / 903.2962962962963d;
    }

    public static final ll5 O(ll5 ll5Var, dj djVar, rc4 rc4Var, b69 b69Var) {
        return ll5Var.c(new ic4(djVar, rc4Var, b69Var));
    }

    public static double P(int i2) {
        double d2 = i2 / 255.0d;
        return (d2 <= 0.040449936d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    public static double Q(int i2) {
        return (L(i0(i2)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long R(int i2, int i3, String str) {
        char cCharAt;
        int i4;
        long j2;
        char c2;
        char c3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        long j3;
        char c4;
        int i10;
        int i11;
        int i12;
        long j4 = 4294967295L;
        if (i2 == i3) {
            return (i2 << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
        }
        char cCharAt2 = str.charAt(i2);
        boolean z3 = cCharAt2 == '-';
        if (z3) {
            i4 = i2 + 1;
            if (i4 == i3) {
                return (i4 << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
            }
            cCharAt = str.charAt(i4);
            if (((char) (cCharAt - '0')) >= '\n' && cCharAt != '.') {
                return (i4 << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
            }
        } else {
            cCharAt = cCharAt2;
            i4 = i2;
        }
        int length = str.length();
        int i13 = i4;
        long j5 = 0;
        while (true) {
            if (i13 == i3) {
                j2 = j4;
                break;
            }
            j2 = j4;
            int i14 = cCharAt - '0';
            if (((char) i14) >= '\n') {
                break;
            }
            j5 = (j5 * 10) + i14;
            i13++;
            cCharAt = i13 < length ? str.charAt(i13) : (char) 0;
            j4 = j2;
        }
        int i15 = i13 - i4;
        char c5 = '0';
        if (i13 == i3 || cCharAt != '.') {
            c2 = ' ';
            c3 = 1;
            i5 = i13;
            i6 = i5;
            i7 = 0;
        } else {
            int i16 = i13 + 1;
            c2 = ' ';
            i5 = i16;
            while (true) {
                c3 = 1;
                if (i3 - i5 < 4) {
                    i12 = i16;
                    break;
                }
                i12 = i16;
                long jCharAt = str.charAt(i5) | (str.charAt(i5 + 1) << 16) | (str.charAt(i5 + 2) << 32) | (str.charAt(i5 + 3) << 48);
                long j6 = jCharAt - 13511005043687472L;
                int i17 = (((jCharAt + 19703549022044230L) | j6) & (-35747867511423104L)) != 0 ? -1 : (int) ((j6 * 281475406208040961L) >>> 48);
                if (i17 < 0) {
                    break;
                }
                j5 = (j5 * 10000) + i17;
                i5 += 4;
                i16 = i12;
            }
            char cCharAt3 = i5 < length ? str.charAt(i5) : (char) 0;
            loop2: while (true) {
                cCharAt = cCharAt3;
                while (i5 != i3) {
                    int i18 = cCharAt - '0';
                    if (((char) i18) >= '\n') {
                        break loop2;
                    }
                    j5 = (j5 * 10) + i18;
                    i5++;
                    if (i5 < length) {
                        break;
                    }
                    cCharAt = 0;
                }
                cCharAt3 = str.charAt(i5);
            }
            i7 = i12 - i5;
            i15 -= i7;
            i6 = i12;
        }
        if (i15 == 0) {
            return (i5 << c2) | (Float.floatToRawIntBits(Float.NaN) & j2);
        }
        if ((cCharAt | ' ') == 101) {
            i8 = i5 + 1;
            char cCharAt4 = i8 < length ? str.charAt(i8) : (char) 0;
            char c6 = cCharAt4 == '-' ? c3 : (char) 0;
            if (c6 != 0 || cCharAt4 == '+') {
                i8 = i5 + 2;
            }
            char cCharAt5 = str.charAt(i8);
            i9 = 0;
            while (true) {
                if (i8 == i3) {
                    i11 = i7;
                    break;
                }
                int i19 = cCharAt5 - c5;
                i11 = i7;
                if (((char) i19) >= '\n') {
                    break;
                }
                if (i9 < 1024) {
                    i9 = (i9 * 10) + i19;
                }
                i8++;
                cCharAt5 = i8 < length ? str.charAt(i8) : (char) 0;
                i7 = i11;
                c5 = '0';
            }
            if (c6 != 0) {
                i9 = -i9;
            }
            i7 = i11 + i9;
        } else {
            i8 = i5;
            i9 = 0;
        }
        int i20 = 19;
        if (i15 > 19) {
            char cCharAt6 = str.charAt(i4);
            int i21 = i4;
            while (true) {
                if (i8 == i3) {
                    i10 = i20;
                    break;
                }
                if (cCharAt6 != '0' && cCharAt6 != '.') {
                    i10 = 19;
                    break;
                }
                if (cCharAt6 == '0') {
                    i15--;
                }
                i21++;
                cCharAt6 = i21 < length ? str.charAt(i21) : (char) 0;
                i20 = 19;
            }
            if (i15 > i10) {
                char cCharAt7 = str.charAt(i4);
                z2 = z3;
                j3 = 0;
                while (i4 != i13 && Long.compareUnsigned(j3, 1000000000000000000L) < 0) {
                    j3 = (j3 * 10) + (cCharAt7 - '0');
                    i4++;
                    cCharAt7 = i4 < length ? str.charAt(i4) : (char) 0;
                }
                if (Long.compareUnsigned(j3, 1000000000000000000L) >= 0) {
                    i7 = (i13 - i4) + i9;
                } else {
                    char cCharAt8 = str.charAt(i6);
                    int i22 = i6;
                    while (i22 != i5 && Long.compareUnsigned(j3, 1000000000000000000L) < 0) {
                        j3 = (j3 * 10) + (cCharAt8 - '0');
                        i22++;
                        cCharAt8 = i22 < length ? str.charAt(i22) : (char) 0;
                    }
                    i7 = (i6 - i22) + i9;
                }
                c4 = c3;
            } else {
                z2 = z3;
                j3 = j5;
                c4 = 0;
            }
        }
        if (-10 <= i7 && i7 < 11 && c4 == 0 && Long.compareUnsigned(j3, 16777216L) <= 0) {
            float f2 = j3;
            float[] fArr = w;
            float f3 = i7 < 0 ? f2 / fArr[-i7] : f2 * fArr[i7];
            if (z2) {
                f3 = -f3;
            }
            return (i8 << c2) | (Float.floatToRawIntBits(f3) & j2);
        }
        if (j3 == 0) {
            return (i8 << c2) | (Float.floatToRawIntBits(z2 ? -0.0f : 0.0f) & j2);
        }
        if (-126 > i7 || i7 >= 128) {
            return (i8 << c2) | (Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8))) & j2);
        }
        long j7 = x[i7 + 325];
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j3);
        long j8 = j3 << iNumberOfLeadingZeros;
        long j9 = j8 & j2;
        long j10 = j8 >>> c2;
        long j11 = j7 & j2;
        long j12 = j7 >>> c2;
        long j13 = j10 * j12;
        long j14 = j12 * j9;
        long j15 = j13 + ((((j10 * j11) + ((j9 * j11) >>> c2)) + (j14 & j2)) >>> c2) + (j14 >>> c2);
        int i23 = (int) (j15 >>> 63);
        long j16 = j15 >>> (i23 + 9);
        int i24 = iNumberOfLeadingZeros + (i23 ^ 1);
        long j17 = j15 & 511;
        if (j17 == 511 || (j17 == 0 && (3 & j16) == 1)) {
            return (i8 << c2) | (Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8))) & j2);
        }
        long j18 = (j16 + 1) >>> c3;
        if (j18 >= 9007199254740992L) {
            i24--;
            j18 = 4503599627370496L;
        }
        long j19 = j18 & (-4503599627370497L);
        long j20 = (((i7 * 217706) >> 16) + 1087) - i24;
        if (j20 < 1 || j20 > 2046) {
            return (i8 << c2) | (Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8))) & j2);
        }
        return (i8 << c2) | (Float.floatToRawIntBits((float) Double.longBitsToDouble((j20 << 52) | j19 | (z2 ? Long.MIN_VALUE : 0L))) & j2);
    }

    public static f S(bv0 bv0Var, boolean z2) throws m86 {
        int iG = bv0Var.g(5);
        if (iG == 31) {
            iG = bv0Var.g(6) + 32;
        }
        int I2 = I(bv0Var);
        int iG2 = bv0Var.g(4);
        String strK = u06.k(iG, "mp4a.40.");
        if (iG == 5 || iG == 29) {
            I2 = I(bv0Var);
            int iG3 = bv0Var.g(5);
            if (iG3 == 31) {
                iG3 = bv0Var.g(6) + 32;
            }
            iG = iG3;
            if (iG == 22) {
                iG2 = bv0Var.g(4);
            }
        }
        if (z2) {
            if (iG != 1 && iG != 2 && iG != 3 && iG != 4 && iG != 6 && iG != 7 && iG != 17) {
                switch (iG) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw m86.b("Unsupported audio object type: " + iG);
                }
            }
            if (bv0Var.f()) {
                r55.p0("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (bv0Var.f()) {
                bv0Var.o(14);
            }
            boolean zF = bv0Var.f();
            if (iG2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iG == 6 || iG == 20) {
                bv0Var.o(3);
            }
            if (zF) {
                if (iG == 22) {
                    bv0Var.o(16);
                }
                if (iG == 17 || iG == 19 || iG == 20 || iG == 23) {
                    bv0Var.o(3);
                }
                bv0Var.o(1);
            }
            switch (iG) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iG4 = bv0Var.g(2);
                    if (iG4 == 2 || iG4 == 3) {
                        throw m86.b("Unsupported epConfig: " + iG4);
                    }
            }
        }
        int i2 = b[iG2];
        if (i2 != -1) {
            return new f(I2, i2, strK);
        }
        throw m86.a(null, null);
    }

    public static void T(int i2, int[] iArr, int[] iArr2, boolean z2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float f2 = (i2 - i4) / 2.0f;
        if (!z2) {
            int length = iArr.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i8;
        }
    }

    public static void U(int i2, int[] iArr, int[] iArr2, boolean z2) {
        if (iArr.length == 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float fMax = (i2 - i4) / Math.max(iArr.length - 1, 1);
        float f2 = (z2 && iArr.length == 1) ? fMax : 0.0f;
        if (z2) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i6 = iArr[length];
                iArr2[length] = Math.round(f2);
                f2 += i6 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i7 = 0;
        while (i3 < length2) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f2);
            f2 += i8 + fMax;
            i3++;
            i7++;
        }
    }

    public static void V(int i2, int[] iArr, int[] iArr2, boolean z2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = (i2 - i4) / (iArr.length + 1);
        if (z2) {
            float f2 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i6 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f3 = length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f3);
            f3 += i8 + length;
            i3++;
            i7++;
        }
    }

    public static final ce1 Y(int i2, w13 w13Var, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = new ce1(i2, true, w13Var);
            b33Var.k0(objP);
        }
        ce1 ce1Var = (ce1) objP;
        if (!ce1Var.Z.equals(w13Var)) {
            ce1Var.Z = w13Var;
            if (ce1Var.Y) {
                zb7 zb7Var = ce1Var.h0;
                if (zb7Var != null) {
                    zb7Var.b();
                    ce1Var.h0 = null;
                }
                ArrayList arrayList = ce1Var.i0;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((zb7) arrayList.get(i3)).b();
                    }
                    arrayList.clear();
                }
            }
        }
        return ce1Var;
    }

    public static boolean Z(String str) {
        char cCharAt;
        int i2 = 0;
        while (i2 < str.length() && str.charAt(i2) == '\'') {
            i2++;
        }
        return i2 < str.length() && ((cCharAt = str.charAt(i2)) == '=' || cCharAt == '+' || cCharAt == '-' || cCharAt == '@' || cCharAt == '\t' || cCharAt == '\r');
    }

    public static final void a(f13 f13Var, boolean z2, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        boolean z3;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1220951284);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(f13Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= b33Var.i(ce1Var) ? 2048 : 1024;
        }
        if (b33Var.S(i4 & 1, (i4 & 1155) != 1154)) {
            w02.d(f13Var, false, false, false, 0.0f, 0.0f, false, ce1Var, b33Var, (i4 & 910) | ((i4 << 12) & 29360128), 122);
            z3 = true;
        } else {
            b33Var.V();
            z3 = z2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq((Object) f13Var, z3, (w13) ce1Var, i2, (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a0(short[] sArr, short[] sArr2, int i2) {
        int i3;
        boolean z2;
        int i4;
        int i5;
        int[] iArr;
        int iI0;
        int[] iArr2 = new int[i2];
        boolean z3 = true;
        int i6 = (i2 / 2) + 1;
        int[] iArr3 = new int[i6];
        int[] iArr4 = new int[i6];
        int[] iArr5 = new int[i2];
        int i7 = 0;
        sd0.s(i2 == 10 || i2 == 16);
        byte[] bArr = i2 == 16 ? D : E;
        for (int i8 = 0; i8 < i2; i8++) {
            sd0.s(sArr2[i8] >= 0);
            short s2 = sArr2[i8];
            int i9 = s2 >> 8;
            int i10 = s2 - (i9 << 8);
            sd0.s(i9 >= 0);
            sd0.s(i9 < 128);
            short[] sArr3 = w48.a;
            short s3 = sArr3[i9];
            iArr2[bArr[i8]] = sd0.d0(((sArr3[i9 + 1] - s3) * i10) + (s3 << 8), 4);
        }
        int i11 = i2 >> 1;
        b0(iArr3, iArr2, 0, i11);
        b0(iArr4, iArr2, 1, i11);
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i12 + 1;
            int i14 = iArr3[i13] + iArr3[i12];
            int i15 = iArr4[i13] - iArr4[i12];
            iArr5[i12] = (-i15) - i14;
            iArr5[(i2 - i12) - 1] = i15 - i14;
            i12 = i13;
        }
        int i16 = 0;
        int i17 = 0;
        while (true) {
            i3 = 2;
            if (i16 >= 10) {
                break;
            }
            int i18 = 0;
            for (int i19 = 0; i19 < i2; i19++) {
                int i20 = iArr5[i19];
                if (i20 <= 0) {
                    i20 = -i20;
                }
                if (i20 > i18) {
                    i17 = i19;
                    i18 = i20;
                }
            }
            int iD0 = sd0.d0(i18, 5);
            if (iD0 <= 32767) {
                break;
            }
            if (iD0 >= 163838) {
                iD0 = 163838;
            }
            a52.c0(i2, 65470 - (((iD0 - 32767) << 14) / (((i17 + 1) * iD0) >> 2)), iArr5);
            i16++;
        }
        if (i16 == 10) {
            for (int i21 = 0; i21 < i2; i21++) {
                short sF0 = (short) sd0.f0(sd0.d0(iArr5[i21], 5));
                sArr[i21] = sF0;
                iArr5[i21] = sF0 << 5;
            }
        } else {
            for (int i22 = 0; i22 < i2; i22++) {
                sArr[i22] = (short) sd0.d0(iArr5[i22], 5);
            }
        }
        int i23 = 0;
        for (int i24 = 16; i23 < i24; i24 = 16) {
            int[][] iArr6 = {new int[i2], new int[i2]};
            int[] iArr7 = iArr6[i7];
            int i25 = i7;
            int i26 = i25;
            while (i25 < i2) {
                short s4 = sArr[i25];
                i26 += s4;
                iArr7[i25] = s4 << 12;
                i25++;
            }
            if (i26 >= 4096) {
                z2 = z3;
                iI0 = i7;
                i4 = iI0;
                i5 = i3;
                iArr = iArr5;
            } else {
                int[] iArr8 = iArr6[i7];
                int i27 = i2 - 1;
                int iI02 = 1073741824;
                while (i27 > 0) {
                    int i28 = iArr8[i27];
                    if (i28 > 16773022 || i28 < -16773022) {
                        z2 = z3;
                        i4 = i7;
                        i5 = i3;
                        iArr = iArr5;
                        break;
                    }
                    int i29 = 0 - (i28 << 7);
                    int iI03 = 1073741824 - sd0.i0(i29, i29);
                    sd0.s(iI03 > 32768 ? z3 : i7);
                    sd0.s(iI03 <= 1073741824 ? z3 : i7);
                    int iZ = sd0.Z(iI03 > 0 ? iI03 : -iI03);
                    boolean z4 = z3;
                    int i30 = 32 - iZ;
                    int iA0 = sd0.a0(iI03, 62 - iZ);
                    iI02 = sd0.i0(iI02, iI03) << i3;
                    sd0.s(iI02 >= 0 ? z4 : i7);
                    sd0.s(iI02 <= 1073741824 ? z4 : i7);
                    int[] iArr9 = iArr6[i27 & 1];
                    int i31 = i7;
                    while (i31 < i27) {
                        iArr9[i31] = (int) sd0.e0(i30, (iArr8[i31] - ((int) sd0.e0(31, iArr8[(i27 - i31) - 1] * i29))) * iA0);
                        i31++;
                        i3 = i3;
                        iArr5 = iArr5;
                        i27 = i27;
                        i7 = i7;
                    }
                    i27--;
                    iArr8 = iArr9;
                    z3 = z4;
                    i7 = i7;
                }
                z2 = z3;
                i4 = i7;
                i5 = i3;
                iArr = iArr5;
                int i32 = iArr8[i4];
                if (i32 > 16773022 || i32 < -16773022) {
                    iI0 = i4;
                } else {
                    int i33 = 0 - (i32 << 7);
                    iI0 = sd0.i0(iI02, 1073741824 - sd0.i0(i33, i33)) << 2;
                    sd0.s(iI0 >= 0 ? z2 : i4);
                    sd0.s(iI0 <= 1073741824 ? z2 : i4);
                }
            }
            if (iI0 >= 107374) {
                return;
            }
            a52.c0(i2, 65536 - (i5 << i23), iArr);
            for (int i34 = i4; i34 < i2; i34++) {
                sArr[i34] = (short) sd0.d0(iArr[i34], 5);
            }
            i23++;
            i3 = i5;
            iArr5 = iArr;
            z3 = z2;
            i7 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final float f2, final h13 h13Var, ll5 ll5Var, x31 x31Var, int i2, boolean z2, f13 f13Var, long j2, long j3, long j4, lf1 lf1Var, final int i3, final int i4) {
        int i5;
        ll5 ll5Var2;
        x31 x31Var2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        f13 f13Var2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        final ll5 ll5Var3;
        final x31 x31Var3;
        final int i15;
        final boolean z4;
        b33 b33Var;
        final f13 f13Var3;
        final long j5;
        final long j6;
        final long j7;
        zb7 zb7VarU;
        x31 x31Var4;
        ll5 ll5Var4;
        int i16;
        long jD;
        long j8;
        f13 f13Var4;
        boolean z5;
        long j9;
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1126388175);
        if ((i3 & 6) == 0) {
            i5 = (b33Var2.d(f2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= b33Var2.i(h13Var) ? 32 : 16;
        }
        int i17 = i4 & 4;
        if (i17 != 0) {
            i5 |= 384;
        } else {
            if ((i3 & 384) == 0) {
                ll5Var2 = ll5Var;
                i5 |= b33Var2.g(ll5Var2) ? 256 : 128;
            }
            if ((i3 & 3072) != 0) {
                if ((i4 & 8) == 0) {
                    x31Var2 = x31Var;
                    int i18 = b33Var2.g(x31Var2) ? 2048 : 1024;
                    i5 |= i18;
                } else {
                    x31Var2 = x31Var;
                }
                i5 |= i18;
            } else {
                x31Var2 = x31Var;
            }
            i6 = i4 & 16;
            if (i6 == 0) {
                i5 |= 24576;
            } else {
                if ((i3 & 24576) == 0) {
                    i7 = i2;
                    i5 |= b33Var2.e(i7) ? 16384 : 8192;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= 196608;
                } else {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        i5 |= b33Var2.h(z3) ? 131072 : 65536;
                    }
                    i9 = i4 & 64;
                    if (i9 == 0) {
                        i5 |= 1572864;
                    } else {
                        if ((1572864 & i3) == 0) {
                            f13Var2 = f13Var;
                            i5 |= b33Var2.i(f13Var2) ? 1048576 : 524288;
                        }
                        i10 = i4 & 128;
                        if (i10 != 0) {
                            i11 = i5 | 12582912;
                        } else {
                            int i19 = i5;
                            if ((i3 & 12582912) == 0) {
                                i11 = i19 | (b33Var2.f(j2) ? 8388608 : 4194304);
                            } else {
                                i11 = i19;
                            }
                        }
                        i12 = i4 & 256;
                        if (i12 == 0) {
                            i13 = i12;
                            if ((100663296 & i3) == 0) {
                                i11 |= b33Var2.f(j3) ? 67108864 : 33554432;
                            }
                            i14 = i11 | 805306368;
                            if (b33Var2.S(i14 & 1, (306783379 & i14) == 306783378)) {
                                b33Var2.V();
                                ll5Var3 = ll5Var2;
                                x31Var3 = x31Var2;
                                i15 = i7;
                                z4 = z3;
                                b33Var = b33Var2;
                                f13Var3 = f13Var2;
                                j5 = j2;
                                j6 = j3;
                                j7 = j4;
                            } else {
                                b33Var2.X();
                                if ((i3 & 1) == 0 || b33Var2.B()) {
                                    ll5 ll5Var5 = i17 != 0 ? il5.b : ll5Var2;
                                    if ((i4 & 8) != 0) {
                                        x31Var4 = new x31(0.0f, 1.0f);
                                        i14 &= -7169;
                                    } else {
                                        x31Var4 = x31Var2;
                                    }
                                    if (i6 != 0) {
                                        i7 = 0;
                                    }
                                    boolean z6 = i8 == 0 ? z3 : true;
                                    f13 f13Var5 = i9 != 0 ? null : f13Var2;
                                    long jD2 = i10 != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j2;
                                    long jD3 = i13 != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j3;
                                    ll5Var4 = ll5Var5;
                                    i16 = i7;
                                    jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
                                    j8 = jD3;
                                    long j10 = jD2;
                                    f13Var4 = f13Var5;
                                    z5 = z6;
                                    j9 = j10;
                                } else {
                                    b33Var2.V();
                                    if ((i4 & 8) != 0) {
                                        i14 &= -7169;
                                    }
                                    j9 = j2;
                                    j8 = j3;
                                    jD = j4;
                                    ll5Var4 = ll5Var2;
                                    x31Var4 = x31Var2;
                                    i16 = i7;
                                    z5 = z3;
                                    f13Var4 = f13Var2;
                                }
                                b33Var2.r();
                                k76 k76Var = (k76) b33Var2.k(i89.a);
                                long j11 = j9 != 16 ? j9 : k76Var.h;
                                long j12 = j8 != 16 ? j8 : k76Var.n ? 6663208139845795840L : 2988270843911471104L;
                                if (jD == 16) {
                                    long j13 = k76Var.f;
                                }
                                b33Var2.b0(-347870284);
                                int i20 = i14 >> 3;
                                h(f2, h13Var, x31Var4, i16, z5, f13Var4, j11, j12, ll5Var4, b33Var2, (i14 & 126) | (i20 & 896) | (i20 & 7168) | (57344 & i20) | (i20 & 458752) | ((i14 << 18) & 234881024));
                                b33Var2.q(false);
                                z4 = z5;
                                f13Var3 = f13Var4;
                                b33Var = b33Var2;
                                j5 = j9;
                                j7 = jD;
                                x31Var3 = x31Var4;
                                i15 = i16;
                                ll5Var3 = ll5Var4;
                                j6 = j8;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                zb7VarU.d = new v13() { // from class: rk1
                                    @Override // defpackage.v13
                                    public final Object l(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT0 = o42.t0(i3 | 1);
                                        rw.b(f2, h13Var, ll5Var3, x31Var3, i15, z4, f13Var3, j5, j6, j7, (lf1) obj, iT0, i4);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i11 |= 100663296;
                        i13 = i12;
                        i14 = i11 | 805306368;
                        if (b33Var2.S(i14 & 1, (306783379 & i14) == 306783378)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    f13Var2 = f13Var;
                    i10 = i4 & 128;
                    if (i10 != 0) {
                    }
                    i12 = i4 & 256;
                    if (i12 == 0) {
                    }
                    i14 = i11 | 805306368;
                    if (b33Var2.S(i14 & 1, (306783379 & i14) == 306783378)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                z3 = z2;
                i9 = i4 & 64;
                if (i9 == 0) {
                }
                f13Var2 = f13Var;
                i10 = i4 & 128;
                if (i10 != 0) {
                }
                i12 = i4 & 256;
                if (i12 == 0) {
                }
                i14 = i11 | 805306368;
                if (b33Var2.S(i14 & 1, (306783379 & i14) == 306783378)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            i7 = i2;
            i8 = i4 & 32;
            if (i8 != 0) {
            }
            z3 = z2;
            i9 = i4 & 64;
            if (i9 == 0) {
            }
            f13Var2 = f13Var;
            i10 = i4 & 128;
            if (i10 != 0) {
            }
            i12 = i4 & 256;
            if (i12 == 0) {
            }
            i14 = i11 | 805306368;
            if (b33Var2.S(i14 & 1, (306783379 & i14) == 306783378)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        if ((i3 & 3072) != 0) {
        }
        i6 = i4 & 16;
        if (i6 == 0) {
        }
        i7 = i2;
        i8 = i4 & 32;
        if (i8 != 0) {
        }
        z3 = z2;
        i9 = i4 & 64;
        if (i9 == 0) {
        }
        f13Var2 = f13Var;
        i10 = i4 & 128;
        if (i10 != 0) {
        }
        i12 = i4 & 256;
        if (i12 == 0) {
        }
        i14 = i11 | 805306368;
        if (b33Var2.S(i14 & 1, (306783379 & i14) == 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static void b0(int[] iArr, int[] iArr2, int i2, int i3) {
        iArr[0] = 65536;
        iArr[1] = 0 - iArr2[i2];
        int i4 = 1;
        while (i4 < i3) {
            int i5 = iArr2[(i4 * 2) + i2];
            int i6 = i4 + 1;
            long j2 = i5;
            iArr[i6] = (iArr[i4 - 1] << 1) - ((int) sd0.e0(16, iArr[i4] * j2));
            while (i4 > 1) {
                iArr[i4] = (iArr[i4 - 2] - ((int) sd0.e0(16, iArr[i4 - 1] * j2))) + iArr[i4];
                i4--;
            }
            iArr[1] = iArr[1] - i5;
            i4 = i6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final boolean z2, final h13 h13Var, boolean z3, ll5 ll5Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        boolean z4;
        int i5;
        final ll5 ll5Var2;
        final boolean z5;
        zb7 zb7VarU;
        Object obj;
        long j2;
        vm vmVar;
        long j3;
        int i6;
        ll5 ll5VarJ;
        boolean z6;
        ll5 ll5VarB;
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-261284461);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.h(z2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.i(h13Var) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                z4 = z3;
                i4 |= b33Var.h(z4) ? 256 : 128;
            }
            i5 = i4 | 3072;
            if (b33Var.S(i5 & 1, (i5 & 1171) == 1170)) {
                b33Var.V();
                ll5Var2 = ll5Var;
                z5 = z4;
            } else {
                boolean z7 = i7 != 0 ? true : z4;
                k76 k76Var = (k76) b33Var.k(i89.a);
                z83 z83Var = (z83) b33Var.k(jg1.m);
                Object objP = b33Var.P();
                Object obj2 = kf1.a;
                if (objP == obj2) {
                    objP = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP;
                zq5 zq5VarO = w22.o(aq5Var, b33Var, 6);
                Object objP2 = b33Var.P();
                if (objP2 == obj2) {
                    objP2 = n62.N(Boolean.FALSE);
                    b33Var.k0(objP2);
                }
                zq5 zq5Var = (zq5) objP2;
                vm vmVarA = wm.a((((Boolean) zq5VarO.getValue()).booleanValue() || ((Boolean) zq5Var.getValue()).booleanValue()) ? 34.0f : 28.0f, h0(140, 0, null, 6), "thumbW", b33Var, 432, 8);
                Object objB = wm.b(z2 ? 1.0f : 0.0f, f0(0.75f, 700.0f, null, 4), "thumb", b33Var, 3120, 20);
                zq5 zq5VarT = n62.T(h13Var, b33Var);
                int i8 = i5 & 14;
                zq5 zq5VarT2 = n62.T(Boolean.valueOf(z2), b33Var);
                if (z2) {
                    obj = objB;
                    j2 = k76Var.h;
                } else {
                    obj = objB;
                    j2 = k76Var.k;
                }
                if (z2) {
                    vmVar = vmVarA;
                    j3 = k76Var.j;
                } else {
                    vmVar = vmVarA;
                    j3 = k76Var.n ? -10734656576028672L : -4294967296L;
                }
                Object obj3 = obj;
                long j4 = j3;
                il5 il5Var = il5.b;
                ll5 ll5VarN = l68.n(il5Var, 52.0f, 32.0f);
                boolean z8 = (i5 & 896) == 256;
                Object objP3 = b33Var.P();
                if (z8 || objP3 == obj2) {
                    objP3 = new x10((byte) 4, z7);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarB2 = rr5.B(yd5.C(ll5VarN, (h13) objP3), hk7.a(50));
                bf3 bf3Var = oz.z;
                ll5 ll5VarH = bi1.h(ll5VarB2, j2, bf3Var);
                if (z2) {
                    i6 = 50;
                    ll5VarJ = il5Var;
                } else {
                    i6 = 50;
                    ll5VarJ = bi1.j(il5Var, 1.0f, p81.c(k76Var.e, 0.5f), hk7.a(50));
                }
                ll5 ll5VarC = ll5VarH.c(ll5VarJ);
                boolean z9 = i8 == 4;
                Object objP4 = b33Var.P();
                if (z9 || objP4 == obj2) {
                    objP4 = new x10((byte) 5, z2);
                    b33Var.k0(objP4);
                }
                ll5 ll5VarB3 = nw7.b(ll5VarC, false, (h13) objP4);
                if (z7) {
                    b33Var.b0(-1443110454);
                    boolean zI = b33Var.i(z83Var) | b33Var.g(zq5VarT) | b33Var.g(zq5VarT2);
                    Object objP5 = b33Var.P();
                    if (zI || objP5 == obj2) {
                        objP5 = new eb((Object) z83Var, (Object) zq5VarT, (Object) zq5VarT2, (byte) 15);
                        b33Var.k0(objP5);
                    }
                    ll5 ll5VarA0 = eh9.a0(il5Var, aq5Var, null, false, null, null, null, (f13) objP5, 508);
                    boolean zG = b33Var.g(zq5VarT2) | b33Var.i(z83Var) | b33Var.g(zq5VarT);
                    Object objP6 = b33Var.P();
                    if (zG || objP6 == obj2) {
                        objP6 = new tk1(zq5Var, z83Var, zq5VarT2, zq5VarT);
                        b33Var.k0(objP6);
                    }
                    ll5VarB = xt8.b(ll5VarA0, dj9.a, (PointerInputEventHandler) objP6);
                    z6 = false;
                    b33Var.q(false);
                } else {
                    z6 = false;
                    b33Var.b0(-1441991137);
                    b33Var.q(false);
                    ll5VarB = il5Var;
                }
                ll5 ll5VarC2 = ll5VarB3.c(ll5VarB);
                b85 b85VarC = de0.c(t.j0, z6);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarC2);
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
                nl8.B(b33Var, t.M0, ll5VarB4);
                Object obj4 = (r02) b33Var.k(jg1.i);
                ll5 ll5VarF0 = rr5.f0(il5Var, 2.0f);
                vm vmVar2 = vmVar;
                boolean zG2 = b33Var.g(obj4) | b33Var.g(vmVar2) | b33Var.g(obj3);
                Object objP7 = b33Var.P();
                if (zG2 || objP7 == obj2) {
                    objP7 = new s4(obj4, (Object) vmVar2, obj3, (byte) 13);
                    b33Var.k0(objP7);
                }
                de0.a(bi1.h(rr5.B(t32.N(l68.n(sg0.a0(ll5VarF0, (h13) objP7), ((d72) vmVar2.getValue()).X, 28.0f), 2.0f, hk7.a(i6), 0L, 0L, 28), hk7.a(i6)), j4, bf3Var), b33Var, 0);
                b33Var.q(true);
                boolean z10 = z7;
                ll5Var2 = il5Var;
                z5 = z10;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: qk1
                    @Override // defpackage.v13
                    public final Object l(Object obj5, Object obj6) {
                        ((Integer) obj6).getClass();
                        rw.c(z2, h13Var, z5, ll5Var2, (lf1) obj5, o42.t0(i2 | 1), i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 384;
        z4 = z3;
        i5 = i4 | 3072;
        if (b33Var.S(i5 & 1, (i5 & 1171) == 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static void c0(short[] sArr, short[] sArr2, zr5 zr5Var, int i2) {
        short[] sArr3 = zr5Var.g;
        int i3 = (i2 * zr5Var.b) / 2;
        int i4 = 0;
        while (true) {
            byte b2 = zr5Var.b;
            if (i4 >= b2) {
                return;
            }
            short s2 = sArr3[i3];
            i3++;
            sArr[i4] = (short) (((short) ((s2 >> 1) & 7)) * 9);
            short[] sArr4 = zr5Var.f;
            int i5 = b2 - 1;
            sArr2[i4] = sArr4[((s2 & 1) * i5) + i4];
            int i6 = i4 + 1;
            sArr[i6] = (short) (((short) ((s2 >> 5) & 7)) * 9);
            sArr2[i6] = sArr4[fo0.e(i5, (s2 >> 4) & 1, i4, 1)];
            i4 += 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(f13 f13Var, f13 f13Var2, ll5 ll5Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        f13 f13Var3;
        int i5;
        ll5 ll5Var2;
        b33 b33Var;
        f13 f13Var4;
        ll5 ll5Var3;
        zb7 zb7VarU;
        f13 f13Var5;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-650558897);
        if ((i2 & 6) == 0) {
            i4 = (b33Var2.i(f13Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                f13Var3 = f13Var2;
                i4 |= b33Var2.i(f13Var3) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    ll5Var2 = ll5Var;
                    i4 |= b33Var2.g(ll5Var2) ? 256 : 128;
                }
                byte b2 = 1;
                if (b33Var2.S(i4 & 1, (i4 & 147) != 146)) {
                    if (i6 != 0) {
                        f13Var3 = null;
                    }
                    il5 il5Var = il5.b;
                    ll5 ll5Var4 = i5 != 0 ? il5Var : ll5Var2;
                    z83 z83Var = (z83) b33Var2.k(jg1.m);
                    Object objP = b33Var2.P();
                    Object obj = kf1.a;
                    if (objP == obj) {
                        objP = fo0.h(b33Var2);
                    }
                    aq5 aq5Var = (aq5) objP;
                    ll5 ll5VarN = k02.N(l68.m(ll5Var4, 46.0f), aq5Var, 0.0f, 0.8f, b33Var2, 3120, 2);
                    if (f13Var3 == null) {
                        b33Var2.b0(-1907225982);
                        b33Var2.q(false);
                        f13Var5 = null;
                    } else {
                        b33Var2.b0(-1907225981);
                        boolean zI = b33Var2.i(z83Var) | b33Var2.g(f13Var3);
                        Object objP2 = b33Var2.P();
                        if (zI || objP2 == obj) {
                            objP2 = new sc0(z83Var, f13Var3, b2);
                            b33Var2.k0(objP2);
                        }
                        f13Var5 = (f13) objP2;
                        b33Var2.q(false);
                    }
                    ll5 ll5VarD = D(ll5VarN, aq5Var, f13Var, f13Var5);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarD);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    hl3 hl3Var = tq1.c;
                    e86 e86Var = di3.a;
                    fi3.a(wl1.f(hl3Var, "back"), null, l68.m(il5Var, 24.0f), ((k76) b33Var2.k(i89.a)).e, b33Var2, 432, 0);
                    b33Var = b33Var2;
                    b33Var.q(true);
                    f13Var4 = f13Var3;
                    ll5Var3 = ll5Var4;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    f13Var4 = f13Var3;
                    ll5Var3 = ll5Var2;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new mm(f13Var, f13Var4, ll5Var3, i2, i3, (byte) 2);
                    return;
                }
                return;
            }
            i4 |= 384;
            ll5Var2 = ll5Var;
            byte b22 = 1;
            if (b33Var2.S(i4 & 1, (i4 & 147) != 146)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        f13Var3 = f13Var2;
        i5 = i3 & 4;
        if (i5 != 0) {
        }
        ll5Var2 = ll5Var;
        byte b222 = 1;
        if (b33Var2.S(i4 & 1, (i4 & 147) != 146)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static as3 d0(int i2, en2 en2Var, i86 i86Var) throws m86 {
        as3 as3VarA = as3.a(en2Var, i86Var);
        while (true) {
            int i3 = as3VarA.X;
            if (i3 == i2) {
                return as3VarA;
            }
            wl1.z("Ignoring unknown WAV chunk: ", i3, "WavHeaderReader");
            long j2 = as3VarA.Y;
            long j3 = 8 + j2;
            if (j2 % 2 != 0) {
                j3 = 9 + j2;
            }
            if (j3 > 2147483647L) {
                throw m86.b("Chunk is too large (~2GB+) to skip; id: " + i3);
            }
            en2Var.w((int) j3);
            as3VarA = as3.a(en2Var, i86Var);
        }
    }

    public static final void e(boolean z2, h13 h13Var, ll5 ll5Var, boolean z3, ux0 ux0Var, lf1 lf1Var, int i2) {
        int i3;
        ux0 ux0Var2;
        boolean z4;
        ll5 ll5Var2;
        boolean z5;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1406741137);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.h(z2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(h13Var) ? 32 : 16;
        }
        int i4 = i3 | 3456;
        if ((i2 & 24576) == 0) {
            i4 |= b33Var.g(ux0Var) ? 16384 : 8192;
        }
        int i5 = i4 | 196608;
        if (b33Var.S(i5 & 1, (74899 & i5) != 74898)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                ll5Var = il5.b;
                z5 = true;
            } else {
                b33Var.V();
                z5 = z3;
            }
            ll5 ll5Var3 = ll5Var;
            b33Var.r();
            int i6 = i5 >> 6;
            f((i6 & 112) | (i6 & 14) | 221184 | ((i5 >> 3) & 7168) | (29360128 & (i5 << 6)), ux0Var, b33Var, h13Var != null ? new z10(h13Var, z2, (byte) 1) : null, ll5Var3, qp8.b(z2), z5);
            ux0Var2 = ux0Var;
            ll5Var2 = ll5Var3;
            z4 = z5;
        } else {
            ux0Var2 = ux0Var;
            b33Var.V();
            z4 = z3;
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new vx0(z2, h13Var, ll5Var2, z4, ux0Var2, i2);
        }
    }

    public static y88 e0() {
        return new y88(0);
    }

    public static final void f(int i2, ux0 ux0Var, lf1 lf1Var, f13 f13Var, ll5 ll5Var, tb9 tb9Var, boolean z2) {
        int i3;
        int i4;
        long j2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(587995643);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.e(tb9Var.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(ux0Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? b33Var.g(null) : b33Var.i(null) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (262144 & i2) == 0 ? b33Var.g(null) : b33Var.i(null) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var.i(f13Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= b33Var.g(null) ? 8388608 : 4194304;
        }
        if (b33Var.S(i3 & 1, (4793491 & i3) != 4793490)) {
            long j3 = 0;
            long j4 = tb9Var == tb9.Y ? 0L : ux0Var.a;
            if (z2) {
                int iOrdinal = tb9Var.ordinal();
                if (iOrdinal == 0) {
                    j3 = ux0Var.b;
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        k91.d();
                        return;
                    }
                    j3 = ux0Var.b;
                }
            } else {
                int iOrdinal2 = tb9Var.ordinal();
                if (iOrdinal2 == 0) {
                    j3 = ux0Var.c;
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        k91.d();
                        return;
                    }
                    j3 = ux0Var.d;
                }
            }
            if (z2) {
                int iOrdinal3 = tb9Var.ordinal();
                if (iOrdinal3 == 0) {
                    i4 = i3;
                    j2 = ux0Var.e;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        k91.d();
                        return;
                    }
                    i4 = i3;
                    j2 = ux0Var.e;
                } else {
                    i4 = i3;
                    j2 = ux0Var.f;
                }
            } else {
                i4 = i3;
                int iOrdinal4 = tb9Var.ordinal();
                if (iOrdinal4 == 0) {
                    j2 = ux0Var.g;
                } else if (iOrdinal4 == 1) {
                    j2 = ux0Var.h;
                } else {
                    if (iOrdinal4 != 2) {
                        k91.d();
                        return;
                    }
                    j2 = ux0Var.i;
                }
            }
            int i5 = i4 << 9;
            g(z2, tb9Var, ll5Var, j4, j3, j2, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), f13Var, b33Var, ((i4 >> 3) & 126) | ((i4 << 6) & 896) | 16777216 | (29360128 & i5) | 134217728 | (i5 & 234881024), (i4 >> 12) & 8064);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tc0(i2, ux0Var, f13Var, ll5Var, tb9Var, z2);
        }
    }

    public static li8 f0(float f2, float f3, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 1500.0f;
        }
        if ((i2 & 4) != 0) {
            obj = null;
        }
        return new li8(f2, f3, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x026d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04f7  */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final boolean z2, tb9 tb9Var, final ll5 ll5Var, final long j2, final long j3, long j4, final long j5, final f13 f13Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        int i5;
        tb9 tb9Var2;
        long j6;
        ll5 ll5Var2;
        int i6;
        float f2;
        ll5 ll5VarY0;
        Object objM;
        float f3;
        byte b2;
        boolean zG;
        Object objP;
        int iOrdinal;
        float f4;
        boolean zG2;
        Object objP2;
        tb9 tb9Var3;
        hq2 hq2Var;
        Object objM2;
        int iOrdinal2;
        float f5;
        boolean zG3;
        byte b3;
        Object objB;
        int iOrdinal3;
        boolean z3;
        float f6;
        boolean zG4;
        Object objP3;
        byte b4;
        je9 je9Var;
        hq2 hq2Var2;
        y88 y88Var;
        le9 le9VarL;
        Object objP4;
        nx0 nx0Var;
        boolean z4;
        hq2 hq2VarG0;
        vm vmVarA;
        zh0 zh0Var;
        float f7;
        boolean z5;
        pj8 pj8VarT;
        ?? r4;
        pj8 pj8Var;
        pj8 pj8VarT2;
        float fFloor;
        boolean z6;
        Object objP5;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-844909794);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.h(z2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.e(tb9Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= b33Var.f(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= b33Var.f(j3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= b33Var.f(j4) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= b33Var.f(j5) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= (i2 & 16777216) == 0 ? b33Var.g(null) : b33Var.i(null) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= (i2 & 134217728) == 0 ? b33Var.g(null) : b33Var.i(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= b33Var.d(20.0f) ? 536870912 : 268435456;
        }
        int i7 = i4;
        if ((i3 & 6) == 0) {
            i5 = (b33Var.d(2.0f) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= b33Var.d(2.0f) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= b33Var.i(f13Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= b33Var.g(null) ? 2048 : 1024;
        }
        boolean z7 = false;
        if (b33Var.S(i7 & 1, ((i7 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            int i8 = by0.a;
            xi7 xi7VarA = li7.a(false, 20.0f, j5, hk7.a(25), 240);
            int i9 = i5;
            il5 il5Var = il5.b;
            if (f13Var != null) {
                we3 we3Var = zs3.a;
                ll5Var2 = ok5.b;
            } else {
                ll5Var2 = il5Var;
            }
            ll5 ll5VarC = ll5Var.c(ll5Var2);
            if (f13Var != null) {
                i6 = i9;
                f2 = 2.0f;
                tb9Var2 = tb9Var;
                ll5VarY0 = k75.y0(il5Var, tb9Var2, xi7VarA, z2, new zi7(1), f13Var);
            } else {
                tb9Var2 = tb9Var;
                i6 = i9;
                f2 = 2.0f;
                ll5VarY0 = il5Var;
            }
            ll5 ll5VarC2 = ll5VarC.c(ll5VarY0);
            ll5 ll5VarF0 = il5Var;
            if (!d72.b(f2, Float.NaN)) {
                ll5VarF0 = rr5.f0(il5Var, f2);
            }
            ll5 ll5VarK = l68.k(l68.s(ll5VarC2.c(ll5VarF0)), 20.0f);
            oe9 oe9VarA = kl8.A(tb9Var2, null, b33Var, (i7 >> 3) & 14, 2);
            hq2 hq2VarG02 = d6.g0(0, b33Var);
            bh9 bh9Var = mj7.n;
            boolean zH = oe9VarA.h();
            zh0 zh0Var2 = kf1.a;
            if (zH) {
                objM = fo0.m(b33Var, 1666827533, false, oe9VarA);
            } else {
                b33Var.b0(1666573488);
                boolean zG5 = b33Var.g(oe9VarA);
                objM = b33Var.P();
                if (zG5 || objM == zh0Var2) {
                    z88 z88VarC = ww6.c();
                    h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
                    z88 z88VarG = ww6.g(z88VarC);
                    try {
                        Object objC = oe9VarA.c();
                        ww6.v(z88VarC, z88VarG, h13VarE);
                        b33Var.k0(objC);
                        objM = objC;
                        z7 = false;
                    } finally {
                    }
                }
                b33Var.q(z7);
            }
            b33Var.b0(-519708456);
            int iOrdinal4 = ((tb9) objM).ordinal();
            if (iOrdinal4 == 0) {
                f3 = 1.0f;
                b2 = 0;
                b33Var.q(false);
                Float fValueOf = Float.valueOf(f3);
                zG = b33Var.g(oe9VarA);
                objP = b33Var.P();
                if (zG || objP == zh0Var2) {
                    objP = o98.b(new yx0(oe9VarA, b2));
                    b33Var.k0(objP);
                }
                tb9 tb9Var4 = (tb9) ((pj8) objP).getValue();
                b33Var.b0(-519708456);
                iOrdinal = tb9Var4.ordinal();
                if (iOrdinal == 0) {
                    f4 = 1.0f;
                    b33Var.q(false);
                    Float fValueOf2 = Float.valueOf(f4);
                    zG2 = b33Var.g(oe9VarA);
                    objP2 = b33Var.P();
                    if (zG2 || objP2 == zh0Var2) {
                        objP2 = o98.b(new yx0(oe9VarA, (byte) 1));
                        b33Var.k0(objP2);
                    }
                    je9 je9Var2 = (je9) ((pj8) objP2).getValue();
                    b33Var.b0(-300210216);
                    Object objB2 = je9Var2.b();
                    tb9Var3 = tb9.Y;
                    hq2 y88Var2 = (objB2 != tb9Var3 && je9Var2.d() == tb9Var3) ? new y88(100) : hq2VarG02;
                    b33Var.q(false);
                    le9 le9VarL2 = kl8.l(oe9VarA, fValueOf, fValueOf2, y88Var2, bh9Var, b33Var, 0);
                    if (oe9VarA.h()) {
                        b33Var.b0(1666573488);
                        boolean zG6 = b33Var.g(oe9VarA);
                        objM2 = b33Var.P();
                        if (zG6 || objM2 == zh0Var2) {
                            z88 z88VarC2 = ww6.c();
                            h13 h13VarE2 = z88VarC2 != null ? z88VarC2.e() : null;
                            hq2Var = hq2VarG02;
                            z88 z88VarG2 = ww6.g(z88VarC2);
                            try {
                                Object objC2 = oe9VarA.c();
                                ww6.v(z88VarC2, z88VarG2, h13VarE2);
                                b33Var.k0(objC2);
                                objM2 = objC2;
                            } finally {
                            }
                        } else {
                            hq2Var = hq2VarG02;
                        }
                        b33Var.q(false);
                    } else {
                        hq2Var = hq2VarG02;
                        objM2 = fo0.m(b33Var, 1666827533, false, oe9VarA);
                    }
                    b33Var.b0(244721199);
                    iOrdinal2 = ((tb9) objM2).ordinal();
                    if (iOrdinal2 != 0 || iOrdinal2 == 1) {
                        f5 = 0.0f;
                    } else {
                        if (iOrdinal2 != 2) {
                            k91.d();
                            return;
                        }
                        f5 = 1.0f;
                    }
                    b33Var.q(false);
                    Float fValueOf3 = Float.valueOf(f5);
                    zG3 = b33Var.g(oe9VarA);
                    Object objP6 = b33Var.P();
                    if (!zG3 || objP6 == zh0Var2) {
                        b3 = 2;
                        objB = o98.b(new yx0(oe9VarA, b3));
                        b33Var.k0(objB);
                    } else {
                        objB = objP6;
                        b3 = 2;
                    }
                    tb9 tb9Var5 = (tb9) ((pj8) objB).getValue();
                    b33Var.b0(244721199);
                    iOrdinal3 = tb9Var5.ordinal();
                    if (iOrdinal3 != 0 || iOrdinal3 == 1) {
                        z3 = false;
                        f6 = 0.0f;
                    } else if (iOrdinal3 != b3) {
                        k91.d();
                        return;
                    } else {
                        z3 = false;
                        f6 = 1.0f;
                    }
                    b33Var.q(z3);
                    Float fValueOf4 = Float.valueOf(f6);
                    zG4 = b33Var.g(oe9VarA);
                    objP3 = b33Var.P();
                    b4 = 3;
                    if (!zG4 || objP3 == zh0Var2) {
                        objP3 = o98.b(new yx0(oe9VarA, b4));
                        b33Var.k0(objP3);
                    }
                    je9Var = (je9) ((pj8) objP3).getValue();
                    b33Var.b0(562539823);
                    if (je9Var.b() != tb9Var3) {
                        y88Var = e0();
                    } else if (je9Var.d() == tb9Var3) {
                        y88Var = new y88(100);
                    } else {
                        hq2Var2 = hq2Var;
                        b33Var.q(false);
                        le9VarL = kl8.l(oe9VarA, fValueOf3, fValueOf4, hq2Var2, bh9Var, b33Var, 0);
                        objP4 = b33Var.P();
                        if (objP4 == zh0Var2) {
                            objP4 = new nx0();
                            b33Var.k0(objP4);
                        }
                        nx0Var = (nx0) objP4;
                        if (tb9Var2 == tb9Var3) {
                            b33Var.b0(-1251369636);
                            hq2VarG0 = d6.g0(4, b33Var);
                            z4 = false;
                            b33Var.q(false);
                        } else {
                            z4 = false;
                            b33Var.b0(-1251288230);
                            hq2VarG0 = d6.g0(3, b33Var);
                            b33Var.q(false);
                        }
                        hq2 hq2Var3 = hq2VarG0;
                        vmVarA = w58.a(j2, hq2Var3, null, b33Var, (i7 >> 9) & 14, 12);
                        if (z2) {
                            b33Var.b0(2098967323);
                            boolean z8 = z4;
                            zh0Var = zh0Var2;
                            z5 = true;
                            f7 = 2.0f;
                            pj8VarT = w58.a(j3, hq2Var3, null, b33Var, (i7 >> 12) & 14, 12);
                            b33Var.q(z8);
                            r4 = z8;
                        } else {
                            zh0Var = zh0Var2;
                            boolean z9 = z4;
                            f7 = 2.0f;
                            z5 = true;
                            b33Var.b0(2099049318);
                            pj8VarT = n62.T(new p81(j3), b33Var);
                            b33Var.q(z9);
                            r4 = z9;
                        }
                        pj8 pj8Var2 = pj8VarT;
                        if (z2) {
                            b33Var.b0(2099286840);
                            j6 = j4;
                            pj8Var = pj8Var2;
                            pj8VarT2 = w58.a(j6, hq2Var3, null, b33Var, (i7 >> 15) & 14, 12);
                            b33Var.q(r4);
                        } else {
                            j6 = j4;
                            pj8Var = pj8Var2;
                            b33Var.b0(2099371811);
                            pj8VarT2 = n62.T(new p81(j6), b33Var);
                            b33Var.q(r4);
                        }
                        b33Var.b0(2099646595);
                        fFloor = (float) Math.floor(((r02) b33Var.k(jg1.i)).D0(f7));
                        b33Var.q(r4);
                        boolean zG7 = b33Var.g(pj8Var) | b33Var.g(pj8VarT2) | ((i6 & 14) == 4 ? z5 : r4) | (((i7 & 234881024) == 67108864 || ((i7 & 134217728) != 0 && b33Var.i(null))) ? z5 : r4) | b33Var.d(fFloor) | b33Var.g(vmVarA) | b33Var.g(le9VarL2) | b33Var.g(le9VarL);
                        if ((i7 & 29360128) != 8388608 && ((i7 & 16777216) == 0 || !b33Var.i(null))) {
                            z5 = r4;
                        }
                        z6 = zG7 | z5;
                        objP5 = b33Var.P();
                        if (!z6 || objP5 == zh0Var) {
                            objP5 = new wx0(fFloor, le9VarL2, le9VarL, nx0Var, pj8Var, pj8VarT2, vmVarA);
                            b33Var.k0(objP5);
                        }
                        l80.a(ll5VarK, (h13) objP5, b33Var, r4);
                    }
                    hq2Var2 = y88Var;
                    b33Var.q(false);
                    le9VarL = kl8.l(oe9VarA, fValueOf3, fValueOf4, hq2Var2, bh9Var, b33Var, 0);
                    objP4 = b33Var.P();
                    if (objP4 == zh0Var2) {
                    }
                    nx0Var = (nx0) objP4;
                    if (tb9Var2 == tb9Var3) {
                    }
                    hq2 hq2Var32 = hq2VarG0;
                    vmVarA = w58.a(j2, hq2Var32, null, b33Var, (i7 >> 9) & 14, 12);
                    if (z2) {
                    }
                    pj8 pj8Var22 = pj8VarT;
                    if (z2) {
                    }
                    b33Var.b0(2099646595);
                    fFloor = (float) Math.floor(((r02) b33Var.k(jg1.i)).D0(f7));
                    b33Var.q(r4);
                    if ((i7 & 234881024) == 67108864) {
                        boolean zG72 = b33Var.g(pj8Var) | b33Var.g(pj8VarT2) | ((i6 & 14) == 4 ? z5 : r4) | (((i7 & 234881024) == 67108864 || ((i7 & 134217728) != 0 && b33Var.i(null))) ? z5 : r4) | b33Var.d(fFloor) | b33Var.g(vmVarA) | b33Var.g(le9VarL2) | b33Var.g(le9VarL);
                        if ((i7 & 29360128) != 8388608) {
                            z5 = r4;
                        }
                        z6 = zG72 | z5;
                        objP5 = b33Var.P();
                        if (!z6) {
                            objP5 = new wx0(fFloor, le9VarL2, le9VarL, nx0Var, pj8Var, pj8VarT2, vmVarA);
                            b33Var.k0(objP5);
                            l80.a(ll5VarK, (h13) objP5, b33Var, r4);
                        }
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        k91.d();
                        return;
                    }
                    f4 = 1.0f;
                    b33Var.q(false);
                    Float fValueOf22 = Float.valueOf(f4);
                    zG2 = b33Var.g(oe9VarA);
                    objP2 = b33Var.P();
                    if (zG2) {
                        objP2 = o98.b(new yx0(oe9VarA, (byte) 1));
                        b33Var.k0(objP2);
                        je9 je9Var22 = (je9) ((pj8) objP2).getValue();
                        b33Var.b0(-300210216);
                        Object objB22 = je9Var22.b();
                        tb9Var3 = tb9.Y;
                        if (objB22 != tb9Var3) {
                            b33Var.q(false);
                            le9 le9VarL22 = kl8.l(oe9VarA, fValueOf, fValueOf22, y88Var2, bh9Var, b33Var, 0);
                            if (oe9VarA.h()) {
                            }
                            b33Var.b0(244721199);
                            iOrdinal2 = ((tb9) objM2).ordinal();
                            if (iOrdinal2 != 0) {
                                f5 = 0.0f;
                                b33Var.q(false);
                                Float fValueOf32 = Float.valueOf(f5);
                                zG3 = b33Var.g(oe9VarA);
                                Object objP62 = b33Var.P();
                                if (zG3) {
                                    b3 = 2;
                                    objB = o98.b(new yx0(oe9VarA, b3));
                                    b33Var.k0(objB);
                                    tb9 tb9Var52 = (tb9) ((pj8) objB).getValue();
                                    b33Var.b0(244721199);
                                    iOrdinal3 = tb9Var52.ordinal();
                                    if (iOrdinal3 != 0) {
                                    }
                                    z3 = false;
                                    f6 = 0.0f;
                                    b33Var.q(z3);
                                    Float fValueOf42 = Float.valueOf(f6);
                                    zG4 = b33Var.g(oe9VarA);
                                    objP3 = b33Var.P();
                                    b4 = 3;
                                    if (!zG4) {
                                        objP3 = o98.b(new yx0(oe9VarA, b4));
                                        b33Var.k0(objP3);
                                        je9Var = (je9) ((pj8) objP3).getValue();
                                        b33Var.b0(562539823);
                                        if (je9Var.b() != tb9Var3) {
                                        }
                                        hq2Var2 = y88Var;
                                        b33Var.q(false);
                                        le9VarL = kl8.l(oe9VarA, fValueOf32, fValueOf42, hq2Var2, bh9Var, b33Var, 0);
                                        objP4 = b33Var.P();
                                        if (objP4 == zh0Var2) {
                                        }
                                        nx0Var = (nx0) objP4;
                                        if (tb9Var2 == tb9Var3) {
                                        }
                                        hq2 hq2Var322 = hq2VarG0;
                                        vmVarA = w58.a(j2, hq2Var322, null, b33Var, (i7 >> 9) & 14, 12);
                                        if (z2) {
                                        }
                                        pj8 pj8Var222 = pj8VarT;
                                        if (z2) {
                                        }
                                        b33Var.b0(2099646595);
                                        fFloor = (float) Math.floor(((r02) b33Var.k(jg1.i)).D0(f7));
                                        b33Var.q(r4);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    f4 = 0.0f;
                    b33Var.q(false);
                    Float fValueOf222 = Float.valueOf(f4);
                    zG2 = b33Var.g(oe9VarA);
                    objP2 = b33Var.P();
                    if (zG2) {
                    }
                }
            } else if (iOrdinal4 != 1) {
                if (iOrdinal4 != 2) {
                    k91.d();
                    return;
                }
                f3 = 1.0f;
                b2 = 0;
                b33Var.q(false);
                Float fValueOf5 = Float.valueOf(f3);
                zG = b33Var.g(oe9VarA);
                objP = b33Var.P();
                if (zG) {
                    objP = o98.b(new yx0(oe9VarA, b2));
                    b33Var.k0(objP);
                    tb9 tb9Var42 = (tb9) ((pj8) objP).getValue();
                    b33Var.b0(-519708456);
                    iOrdinal = tb9Var42.ordinal();
                    if (iOrdinal == 0) {
                    }
                }
            } else {
                f3 = 0.0f;
                b2 = 0;
                b33Var.q(false);
                Float fValueOf52 = Float.valueOf(f3);
                zG = b33Var.g(oe9VarA);
                objP = b33Var.P();
                if (zG) {
                }
            }
        } else {
            tb9Var2 = tb9Var;
            j6 = j4;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final tb9 tb9Var6 = tb9Var2;
            final long j7 = j6;
            zb7VarU.d = new v13() { // from class: xx0
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    int iT02 = o42.t0(i3);
                    rw.g(z2, tb9Var6, ll5Var, j2, j3, j7, j5, f13Var, (lf1) obj, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    public static kg7 g0(kg7 kg7Var) {
        if ((kg7Var != null ? kg7Var.k0 : null) == null) {
            return kg7Var;
        }
        jg7 jg7VarL = kg7Var.l();
        jg7VarL.g = null;
        return jg7VarL.a();
    }

    public static final void h(final float f2, final h13 h13Var, final x31 x31Var, final int i2, final boolean z2, final f13 f13Var, final long j2, final long j3, final ll5 ll5Var, lf1 lf1Var, final int i3) {
        int i4;
        x31 x31Var2;
        b33 b33Var;
        float f3;
        boolean z3;
        final zq5 zq5Var;
        z83 z83Var;
        int i5;
        final float f4;
        zq5 zq5Var2;
        zq5 zq5Var3;
        zq5 zq5Var4;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-760294566);
        if ((i3 & 6) == 0) {
            i4 = (b33Var2.d(f2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= b33Var2.i(h13Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= b33Var2.g(x31Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= b33Var2.e(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= b33Var2.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= b33Var2.i(f13Var) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= b33Var2.f(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= b33Var2.f(j3) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= b33Var2.g(ll5Var) ? 67108864 : 33554432;
        }
        if (b33Var2.S(i4 & 1, (i4 & 38347923) != 38347922)) {
            z83 z83Var2 = (z83) b33Var2.k(jg1.m);
            final zq5 zq5VarT = n62.T(h13Var, b33Var2);
            final zq5 zq5VarT2 = n62.T(f13Var, b33Var2);
            float f5 = x31Var.b;
            float f6 = x31Var.a;
            float f7 = f5 - f6;
            zq5 zq5VarT3 = n62.T(Float.valueOf(f7 > 0.0f ? um2.a(f2, f6, f7, 0.0f, 1.0f) : 0.0f), b33Var2);
            int i6 = i4 & 14;
            final zq5 zq5VarT4 = n62.T(Float.valueOf(f2), b33Var2);
            ll5 ll5VarH = l68.h(l68.f(ll5Var, 1.0f), 36.0f);
            int i7 = 57344 & i4;
            if (i7 == 16384) {
                f3 = f7;
                z3 = true;
            } else {
                f3 = f7;
                z3 = false;
            }
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (z3 || objP == zh0Var) {
                objP = new x10((byte) 6, z2);
                b33Var2.k0(objP);
            }
            ll5 ll5VarC = yd5.C(ll5VarH, (h13) objP);
            int i8 = i4 & 896;
            int i9 = i4 & 7168;
            boolean zD = (i6 == 4) | (i8 == 256) | (i9 == 2048) | (i7 == 16384) | b33Var2.d(f3) | b33Var2.g(zq5VarT4) | b33Var2.g(zq5VarT) | b33Var2.g(zq5VarT2);
            Object objP2 = b33Var2.P();
            if (zD || objP2 == zh0Var) {
                zq5Var = zq5VarT3;
                z83Var = z83Var2;
                i5 = i9;
                f4 = f3;
                h13 h13Var2 = new h13() { // from class: lk1
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        ww7 ww7Var = (ww7) obj;
                        ww7Var.getClass();
                        final x31 x31Var3 = x31Var;
                        float fA = v62.A(f2, x31Var3.a, x31Var3.b);
                        final int i10 = i2;
                        uw7.k(ww7Var, new ty6(fA, x31Var3, i10));
                        if (z2) {
                            final float f8 = f4;
                            final zq5 zq5Var5 = zq5VarT4;
                            final zq5 zq5Var6 = zq5VarT;
                            final zq5 zq5Var7 = zq5VarT2;
                            ww7Var.a(kw7.i, new u3(null, new h13() { // from class: ok1
                                @Override // defpackage.h13
                                public final Object b(Object obj2) {
                                    float fI = rw.i(x31Var3, i10, f8, ((Float) obj2).floatValue());
                                    if (fI != ((Number) zq5Var5.getValue()).floatValue()) {
                                        ((h13) zq5Var6.getValue()).b(Float.valueOf(fI));
                                    }
                                    f13 f13Var2 = (f13) zq5Var7.getValue();
                                    if (f13Var2 != null) {
                                        f13Var2.a();
                                    }
                                    return Boolean.TRUE;
                                }
                            }));
                        }
                        return dj9.a;
                    }
                };
                zq5Var2 = zq5VarT4;
                zq5Var3 = zq5VarT;
                zq5Var4 = zq5VarT2;
                b33Var2.k0(h13Var2);
                objP2 = h13Var2;
            } else {
                zq5Var = zq5VarT3;
                z83Var = z83Var2;
                i5 = i9;
                zq5Var2 = zq5VarT4;
                f4 = f3;
                zq5Var3 = zq5VarT;
                zq5Var4 = zq5VarT2;
            }
            ll5 ll5VarB = nw7.b(ll5VarC, false, (h13) objP2);
            ll5 ll5VarC2 = il5.b;
            if (z2) {
                b33Var2.b0(1723887946);
                Integer numValueOf = Integer.valueOf(i2);
                boolean zD2 = (i8 == 256) | (i5 == 2048) | b33Var2.d(f4) | b33Var2.g(zq5Var2) | b33Var2.i(z83Var) | b33Var2.g(zq5Var3) | b33Var2.g(zq5Var4);
                Object objP3 = b33Var2.P();
                if (zD2 || objP3 == zh0Var) {
                    wk1 wk1Var = new wk1(zq5Var2, i2, z83Var, x31Var, f4, zq5Var3, zq5Var4);
                    x31Var2 = x31Var;
                    b33Var2.k0(wk1Var);
                    objP3 = wk1Var;
                } else {
                    x31Var2 = x31Var;
                }
                ll5VarC2 = xt8.c(ll5VarC2, x31Var2, numValueOf, (PointerInputEventHandler) objP3);
                b33Var2.q(false);
            } else {
                b33Var2.b0(1723771448);
                b33Var2.q(false);
                x31Var2 = x31Var;
            }
            b33Var = b33Var2;
            st3.c(ll5VarB.c(ll5VarC2), t.m0, Y(788424516, new x13() { // from class: mk1
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    qe0 qe0Var = (qe0) obj;
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    qe0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                    }
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                        il5 il5Var = il5.b;
                        ll5 ll5VarH2 = l68.h(l68.f(il5Var, 1.0f), 4.0f);
                        long j4 = j3;
                        boolean zF = b33Var3.f(j4);
                        zq5 zq5Var5 = zq5Var;
                        boolean zG = zF | b33Var3.g(zq5Var5);
                        long j5 = j2;
                        boolean zF2 = b33Var3.f(j5) | zG;
                        Object objP4 = b33Var3.P();
                        zh0 zh0Var2 = kf1.a;
                        if (zF2 || objP4 == zh0Var2) {
                            objP4 = new pk1(j4, j5, zq5Var5);
                            b33Var3.k0(objP4);
                        }
                        de0.a(y06.K(ll5VarH2, (h13) objP4), b33Var3, 0);
                        boolean zG2 = b33Var3.g(zq5Var5) | ((iIntValue & 14) == 4);
                        Object objP5 = b33Var3.P();
                        if (zG2 || objP5 == zh0Var2) {
                            objP5 = new p70((Object) qe0Var, (Object) zq5Var5, (byte) 15);
                            b33Var3.k0(objP5);
                        }
                        ll5 ll5VarM = l68.m(sg0.a0(il5Var, (h13) objP5), 28.0f);
                        fk7 fk7Var = hk7.a;
                        de0.a(bi1.g(rr5.B(t32.N(ll5VarM, 3.0f, fk7Var, p81.c(-72057594037927936L, 0.3f), p81.c(-72057594037927936L, 0.3f), 4), fk7Var), n69.F(r55.Z(new p81(-4294967296L), new p81(-5085301408006144L)), 0.0f, 0.0f, 14)).c(new qd0(0.5f, n69.F(r55.Z(new p81(-4294967296L), new p81(p81.c(-72057594037927936L, 0.08f))), 0.0f, 0.0f, 14), fk7Var)), b33Var3, 0);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            }, b33Var2), b33Var, 3120, 4);
        } else {
            x31Var2 = x31Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final x31 x31Var3 = x31Var2;
            zb7VarU.d = new v13() { // from class: nk1
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    rw.h(f2, h13Var, x31Var3, i2, z2, f13Var, j2, j3, ll5Var, (lf1) obj, o42.t0(i3 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static zg9 h0(int i2, int i3, dc2 dc2Var, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 300;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            dc2Var = ec2.a;
        }
        return new zg9(i2, i3, dc2Var);
    }

    public static final float i(x31 x31Var, int i2, float f2, float f3) {
        float f4 = x31Var.a;
        float f5 = x31Var.a;
        float fA = v62.A(f3, Float.valueOf(f4).floatValue(), Float.valueOf(x31Var.b).floatValue());
        if (i2 <= 0 || f2 <= 0.0f) {
            return fA;
        }
        return (k75.m0((fA - Float.valueOf(f5).floatValue()) / r4) * (f2 / (i2 + 1))) + Float.valueOf(f5).floatValue();
    }

    public static double[] i0(int i2) {
        return o42.e0(new double[]{P((i2 >> 16) & 255), P((i2 >> 8) & 255), P(i2 & 255)}, j);
    }

    public static final void j(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1458252659);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.g0(l68.f(il5.b, 1.0f), 32.0f, 24.0f), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).d, b33Var, (i3 & 14) | 48, 0, 130040);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 23, i2, str);
        }
    }

    public static double j0(double d2) {
        return N((d2 + 16.0d) / 116.0d) * 100.0d;
    }

    public static final void k(final fc5 fc5Var, final ll5 ll5Var, p08 p08Var, f13 f13Var, f13 f13Var2, boolean z2, final long j2, lf1 lf1Var, final int i2) {
        int i3;
        final p08 p08Var2;
        final f13 f13Var3;
        final f13 f13Var4;
        final boolean z3;
        p08 p08Var3;
        f13 f13Var5;
        f13 f13Var6;
        int i4;
        boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1125574136);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(fc5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 16;
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        int i5 = i3 | 224256;
        if ((1572864 & i2) == 0) {
            i5 |= b33Var.f(j2) ? 1048576 : 524288;
        }
        if (b33Var.S(i5 & 1, (599187 & i5) != 599186)) {
            b33Var.X();
            int i6 = i2 & 1;
            Object obj = kf1.a;
            if (i6 == 0 || b33Var.B()) {
                p08Var3 = hk7.a;
                int i7 = i5 & (-897);
                Object objP = b33Var.P();
                if (objP == obj) {
                    objP = new e87(b2);
                    b33Var.k0(objP);
                }
                f13Var5 = (f13) objP;
                Object objP2 = b33Var.P();
                if (objP2 == obj) {
                    objP2 = new e87((byte) 17);
                    b33Var.k0(objP2);
                }
                f13Var6 = (f13) objP2;
                i4 = i7;
                z4 = true;
            } else {
                b33Var.V();
                p08Var3 = p08Var;
                f13Var5 = f13Var;
                f13Var6 = f13Var2;
                i4 = i5 & (-897);
                z4 = z2;
            }
            b33Var.r();
            k76 k76Var = (k76) b33Var.k(i89.a);
            long j3 = j2 != 16 ? j2 : k76Var.d;
            Context context = (Context) b33Var.k(ch.b);
            wc5 wc5Var = fc5Var.d;
            Object obj2 = wc5Var != null ? wc5Var.n : null;
            boolean zG = b33Var.g(obj2);
            Object objP3 = b33Var.P();
            if (zG || objP3 == obj) {
                vk3 vk3Var = new vk3(context);
                vk3Var.c = obj2;
                vk3Var.c(132);
                objP3 = vk3Var.a();
                b33Var.k0(objP3);
            }
            yk3 yk3Var = (yk3) objP3;
            ll5 ll5VarH = bi1.h(rr5.B(ll5Var, p08Var3), k76Var.c, oz.z);
            boolean zF = ((458752 & i4) == 131072) | b33Var.f(j3);
            Object objP4 = b33Var.P();
            if (zF || objP4 == obj) {
                objP4 = new v56(z4, j3, (byte) 1);
                b33Var.k0(objP4);
            }
            ll5 ll5VarM = y06.M(ll5VarH, (h13) objP4);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            boolean z5 = z4;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
            ff1.l.getClass();
            b33Var.e0();
            boolean z6 = b33Var.T;
            f13 f13Var7 = p74.W0;
            if (z6) {
                b33Var.l(f13Var7);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            mp2 mp2Var = l68.c;
            p08 p08Var4 = p08Var3;
            boolean z7 = (i4 & 57344) == 16384;
            Object objP5 = b33Var.P();
            if (z7 || objP5 == obj) {
                objP5 = new m60(f13Var6, (byte) 23);
                b33Var.k0(objP5);
            }
            ll5 ll5VarC = yd5.C(mp2Var, (h13) objP5);
            boolean z8 = (i4 & 7168) == 2048;
            Object objP6 = b33Var.P();
            if (z8 || objP6 == obj) {
                objP6 = new m60(f13Var5, (byte) 24);
                b33Var.k0(objP6);
            }
            ll5 ll5VarM2 = y06.M(ll5VarC, (h13) objP6);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarM2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(f13Var7);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            k02.a(yk3Var, mp2Var, kj1.a, b33Var, 1573296);
            b33Var.q(true);
            b33Var.q(true);
            p08Var2 = p08Var4;
            f13Var3 = f13Var5;
            z3 = z5;
            f13Var4 = f13Var6;
        } else {
            b33Var.V();
            p08Var2 = p08Var;
            f13Var3 = f13Var;
            f13Var4 = f13Var2;
            z3 = z2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: hc7
                @Override // defpackage.v13
                public final Object l(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    rw.k(fc5Var, ll5Var, p08Var2, f13Var3, f13Var4, z3, j2, (lf1) obj3, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void l(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(609174726);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            if (tt3.o0(sg0.m0(wp7Var.f, b33Var), Boolean.TRUE)) {
                b33Var.b0(1301365596);
                m(wp7Var, b33Var, (i3 & 14) | 8);
            } else {
                b33Var.b0(1301366523);
                oz.m(wp7Var, un9.i(R.string.temu_title, b33Var), b33Var, (i3 & 14) | 8);
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var, i2, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x063f  */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r7v1, types: [b33, lf1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        b33 b33Var;
        byte b2;
        s09 s09Var;
        s09 next;
        v19 v19Var;
        Object ht6Var;
        int i3;
        wb4 wb4Var;
        float f2;
        im1 im1Var;
        zq5 zq5Var;
        v19 v19Var2;
        Object obj;
        ek1 ek1Var;
        e86 e86Var;
        ?? r17;
        String str;
        zq5 zq5Var2;
        ge2 ge2Var;
        Object obj2;
        List list;
        boolean z2;
        o29 o29Var;
        Object obj3;
        String str2;
        final boolean z3;
        Context context;
        im1 im1Var2;
        v19 v19Var3;
        zq5 zq5Var3;
        Object obj4;
        boolean z4;
        bq bqVar;
        b33 b33Var2;
        List list2;
        List list3;
        ?? r7 = (b33) lf1Var;
        r7.c0(-1801499975);
        int i4 = (r7.i(wp7Var) ? 4 : 2) | i2;
        byte b3 = 0;
        if (r7.S(i4 & 1, (i4 & 3) != 2)) {
            Map map = wp7Var.d;
            zf2 zf2Var = wp7Var.g;
            String str3 = (String) map.get("id");
            if (str3 == null) {
                zb7 zb7VarU = r7.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new o19(wp7Var, i2, b3);
                    return;
                }
                return;
            }
            final bq bqVar2 = wp7Var.a;
            Context context2 = (Context) r7.k(ch.b);
            final k76 k76Var = (k76) r7.k(i89.a);
            Object objP = r7.P();
            Object obj5 = kf1.a;
            if (objP == obj5) {
                objP = mj7.s0(r7);
                r7.k0(objP);
            }
            im1 im1Var3 = (im1) objP;
            boolean zI = r7.i(bqVar2) | r7.g(str3);
            Object objP2 = r7.P();
            if (zI || objP2 == obj5) {
                objP2 = new hc(bqVar2, str3, (byte) 12);
                r7.k0(objP2);
            }
            v19 v19Var4 = (v19) zf2Var.a((h13) objP2, "temu.page");
            e86 e86Var2 = v19Var4.c;
            zq5 zq5VarN = m52.n(n29.c, r7);
            p09 p09Var = (p09) e86Var2.getValue();
            if (p09Var != null) {
                s09Var = p09Var.a;
            } else {
                List list4 = ((x19) zq5VarN.getValue()).a;
                if (list4 != null) {
                    Iterator it = list4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (tt3.o0(((s09) next).a, str3)) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    s09Var = next;
                } else {
                    s09Var = null;
                }
            }
            o29 o29Var2 = (o29) v19Var4.d.getValue();
            wb4 wb4VarA = yb4.a(0, 3, r7);
            float fA = ((r02) r7.k(jg1.i)).a();
            Object objP3 = r7.P();
            if (objP3 == obj5) {
                objP3 = n62.N(Boolean.FALSE);
                r7.k0(objP3);
            }
            zq5 zq5Var4 = (zq5) objP3;
            Object objP4 = r7.P();
            if (objP4 == obj5) {
                objP4 = n62.N(Boolean.FALSE);
                r7.k0(objP4);
            }
            final zq5 zq5Var5 = (zq5) objP4;
            Object objP5 = r7.P();
            if (objP5 == obj5) {
                objP5 = n62.N(Boolean.FALSE);
                r7.k0(objP5);
            }
            final zq5 zq5Var6 = (zq5) objP5;
            Object objP6 = r7.P();
            if (objP6 == obj5) {
                objP6 = n62.N(Boolean.FALSE);
                r7.k0(objP6);
            }
            final zq5 zq5Var7 = (zq5) objP6;
            Object objP7 = r7.P();
            if (objP7 == obj5) {
                objP7 = n62.N(Boolean.FALSE);
                r7.k0(objP7);
            }
            zq5 zq5Var8 = (zq5) objP7;
            Object objP8 = r7.P();
            if (objP8 == obj5) {
                v19Var = v19Var4;
                objP8 = new mu8((byte) 19);
                r7.k0(objP8);
            } else {
                v19Var = v19Var4;
            }
            g06 g06Var = (g06) zf2Var.a((h13) objP8, "temu.inviteOnce");
            int i5 = i4 & 14;
            boolean zI2 = (i5 == 4 || r7.i(wp7Var)) | r7.i(g06Var);
            Object objP9 = r7.P();
            if (zI2 || objP9 == obj5) {
                i3 = i5;
                wb4Var = wb4VarA;
                f2 = fA;
                im1Var = im1Var3;
                zq5Var = zq5Var4;
                v19Var2 = v19Var;
                obj = obj5;
                ek1Var = null;
                e86Var = e86Var2;
                ht6Var = new ht6(wp7Var, g06Var, zq5Var, ek1Var, (byte) 18);
                r7.k0(ht6Var);
            } else {
                i3 = i5;
                ht6Var = objP9;
                wb4Var = wb4VarA;
                f2 = fA;
                im1Var = im1Var3;
                zq5Var = zq5Var4;
                v19Var2 = v19Var;
                obj = obj5;
                e86Var = e86Var2;
                ek1Var = null;
            }
            mj7.W(r7, (v13) ht6Var, dj9.a);
            if (s09Var == null) {
                r7.b0(1426716051);
                r7.q(false);
                r17 = ek1Var;
            } else {
                r7.b0(1426716052);
                r09 r09Var = s09.Companion;
                String strU0 = oz.u0(s09Var, r7);
                r7.q(false);
                r17 = strU0;
            }
            if (r17 == 0) {
                r17 = "";
            }
            final String str4 = r17;
            String strJ = un9.j(R.string.temu_playlist_name, new Object[]{str4}, r7);
            boolean z5 = ((s09Var == null || (list3 = s09Var.e) == null) ? 0 : list3.size()) >= 2;
            boolean zG = r7.g(o29Var2) | r7.h(z5);
            Object objP10 = r7.P();
            ge2 ge2Var2 = ge2.X;
            if (zG || objP10 == obj) {
                if (z5 && o29Var2 != null && o29Var2.d) {
                    List list5 = o29Var2.a;
                    HashSet hashSet = new HashSet();
                    ?? arrayList = new ArrayList();
                    for (Object obj6 : list5) {
                        String str5 = strJ;
                        zq5 zq5Var9 = zq5Var;
                        if (hashSet.add(((v29) obj6).a.a)) {
                            arrayList.add(obj6);
                        }
                        strJ = str5;
                        zq5Var = zq5Var9;
                    }
                    str = strJ;
                    zq5Var2 = zq5Var;
                    ge2Var = arrayList;
                } else {
                    str = strJ;
                    zq5Var2 = zq5Var;
                    ge2Var = ge2Var2;
                }
                r7.k0(ge2Var);
                obj2 = ge2Var;
            } else {
                str = strJ;
                zq5Var2 = zq5Var;
                obj2 = objP10;
            }
            List list6 = (List) obj2;
            boolean zG2 = r7.g(list6);
            Object objP11 = r7.P();
            if (zG2 || objP11 == obj) {
                ArrayList arrayList2 = new ArrayList(j81.r0(list6, 10));
                Iterator it2 = list6.iterator();
                while (it2.hasNext()) {
                    qz8 qz8Var = ((v29) it2.next()).a;
                    qz8Var.getClass();
                    List list7 = list6;
                    String str6 = qz8Var.a;
                    String str7 = qz8Var.b;
                    List list8 = qz8Var.c;
                    boolean z6 = z5;
                    Iterator it3 = it2;
                    o29 o29Var3 = o29Var2;
                    ArrayList arrayList3 = new ArrayList(j81.r0(list8, 10));
                    for (Iterator it4 = list8.iterator(); it4.hasNext(); it4 = it4) {
                        arrayList3.add(new fv((String) it4.next(), null));
                    }
                    Integer num = qz8Var.d;
                    String str8 = qz8Var.e;
                    ge2 ge2VarY = str8 != null ? r55.Y(new e99(str8, 544, 544)) : null;
                    arrayList2.add(new oc9(str6, str7, arrayList3, null, num, ge2VarY == null ? ge2Var2 : ge2VarY, false, false, null, null, false, null, null, 131016));
                    it2 = it3;
                    list6 = list7;
                    z5 = z6;
                    o29Var2 = o29Var3;
                }
                list = list6;
                z2 = z5;
                o29Var = o29Var2;
                r7.k0(arrayList2);
                obj3 = arrayList2;
            } else {
                list = list6;
                z2 = z5;
                o29Var = o29Var2;
                obj3 = objP11;
            }
            final List list9 = (List) obj3;
            boolean zG3 = r7.g(list9);
            Object objP12 = r7.P();
            Object obj7 = objP12;
            if (zG3 || objP12 == obj) {
                HashSet hashSet2 = new HashSet();
                Iterator it5 = list9.iterator();
                while (it5.hasNext()) {
                    hashSet2.add(((oc9) it5.next()).a);
                }
                r7.k0(hashSet2);
                obj7 = hashSet2;
            }
            HashSet hashSet3 = (HashSet) obj7;
            boolean zG4 = r7.g(s09Var);
            Object objP13 = r7.P();
            if (zG4 || objP13 == obj) {
                Map mapB = s09Var != null ? a19.b(s09Var) : null;
                objP13 = mapB == null ? he2.X : mapB;
                r7.k0(objP13);
            }
            final Map map2 = (Map) objP13;
            fc5 fc5VarC = wp7Var.b.c();
            String str9 = fc5VarC != null ? fc5VarC.a : null;
            if (str9 == null || !hashSet3.contains(str9)) {
                str2 = str3;
                z3 = false;
            } else {
                str2 = str3;
                z3 = true;
            }
            final boolean z7 = !list9.isEmpty();
            mp2 mp2Var = l68.c;
            final String str10 = str9;
            String str11 = str2;
            ll5 ll5VarH = bi1.h(mp2Var, k76Var.a, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(r7.U);
            sb6 sb6VarM = r7.m();
            ll5 ll5VarB = bi1.B(r7, ll5VarH);
            ff1.l.getClass();
            r7.e0();
            if (r7.T) {
                r7.l(p74.W0);
            } else {
                r7.n0();
            }
            nl8.B(r7, t.O0, b85VarC);
            nl8.B(r7, t.N0, sb6VarM);
            nl8.B(r7, t.P0, Integer.valueOf(iHashCode));
            nl8.y(r7);
            nl8.B(r7, t.M0, ll5VarB);
            b17 b17VarQ = k02.Q(r7);
            final float fY = sp8.y(r7);
            boolean zBooleanValue = ((Boolean) zq5Var8.getValue()).booleanValue();
            boolean zI3 = r7.i(im1Var) | r7.i(v19Var2) | r7.i(context2);
            Object objP14 = r7.P();
            if (zI3 || objP14 == obj) {
                context = context2;
                im1Var2 = im1Var;
                v19Var3 = v19Var2;
                ii6 ii6Var = new ii6((Object) im1Var2, (Object) zq5Var8, (Object) v19Var3, context, (byte) 15);
                zq5Var3 = zq5Var8;
                r7.k0(ii6Var);
                objP14 = ii6Var;
            } else {
                im1Var2 = im1Var;
                v19Var3 = v19Var2;
                context = context2;
                zq5Var3 = zq5Var8;
            }
            f13 f13Var = (f13) objP14;
            ce1 ce1VarY = Y(-1749923270, new cc8(b17VarQ, fY, zq5Var3, (byte) 1), r7);
            Object obj8 = obj;
            im1 im1Var4 = im1Var2;
            final v19 v19Var5 = v19Var3;
            final Context context3 = context;
            float f3 = f2;
            final String str12 = str;
            final zq5 zq5Var10 = zq5Var2;
            final List list10 = list;
            final s09 s09Var2 = s09Var;
            final wb4 wb4Var2 = wb4Var;
            final o29 o29Var4 = o29Var;
            final boolean z8 = z2;
            k02.g(zBooleanValue, f13Var, mp2Var, b17VarQ, null, ce1VarY, false, 0.0f, Y(1399684375, new x13() { // from class: q19
                @Override // defpackage.x13
                public final Object d(Object obj9, Object obj10, Object obj11) {
                    lf1 lf1Var2 = (lf1) obj10;
                    int iIntValue = ((Integer) obj11).intValue();
                    ((oe0) obj9).getClass();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        float f4 = fY + 8.0f + 0.0f;
                        wp7 wp7Var3 = wp7Var;
                        z46 z46VarJ = rr5.j(0.0f, f4, 0.0f, wp7Var3.h.a() + 24.0f + 0.0f, 5);
                        mp2 mp2Var2 = l68.c;
                        s09 s09Var3 = s09Var2;
                        boolean zI4 = b33Var3.i(s09Var3);
                        k76 k76Var2 = k76Var;
                        boolean zG5 = zI4 | b33Var3.g(k76Var2);
                        String str13 = str4;
                        boolean zG6 = zG5 | b33Var3.g(str13);
                        v19 v19Var6 = v19Var5;
                        boolean zI5 = zG6 | b33Var3.i(v19Var6);
                        boolean z9 = z8;
                        boolean zH = zI5 | b33Var3.h(z9);
                        o29 o29Var5 = o29Var4;
                        boolean zI6 = zH | b33Var3.i(o29Var5);
                        List list11 = list9;
                        boolean zI7 = zI6 | b33Var3.i(list11) | b33Var3.i(wp7Var3);
                        String str14 = str12;
                        boolean zG7 = zI7 | b33Var3.g(str14);
                        boolean z10 = z3;
                        boolean zH2 = zG7 | b33Var3.h(z10);
                        boolean z11 = z7;
                        boolean zH3 = zH2 | b33Var3.h(z11);
                        bq bqVar3 = bqVar2;
                        boolean zI8 = zH3 | b33Var3.i(bqVar3);
                        Context context4 = context3;
                        boolean zI9 = zI8 | b33Var3.i(context4);
                        List list12 = list10;
                        boolean zI10 = zI9 | b33Var3.i(list12);
                        String str15 = str10;
                        boolean zG8 = zI10 | b33Var3.g(str15);
                        Map map3 = map2;
                        boolean zI11 = zG8 | b33Var3.i(map3);
                        Object objP15 = b33Var3.P();
                        if (zI11 || objP15 == kf1.a) {
                            zu zuVar = new zu(v19Var6, s09Var3, z9, o29Var5, list12, k76Var2, str13, list11, wp7Var3, str14, z10, z11, zq5Var7, bqVar3, context4, zq5Var10, zq5Var5, zq5Var6, str15, map3);
                            b33Var3.k0(zuVar);
                            objP15 = zuVar;
                        }
                        e32.b(mp2Var2, wb4Var2, z46VarJ, false, null, null, null, false, null, (h13) objP15, b33Var3, 6, 504);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            }, r7), r7, 100860288, 208);
            boolean zG5 = r7.g(wb4Var2) | r7.d(f3);
            Object objP15 = r7.P();
            if (zG5) {
                obj4 = obj8;
            } else {
                obj4 = obj8;
                if (objP15 == obj4) {
                }
                f13 f13Var2 = (f13) objP15;
                Object obj9 = obj4;
                sp8.e(un9.i(R.string.temu_title, r7), wp7Var.f, f13Var2, null, null, f13Var2, false, false, null, null, r7, 6, 0, 984);
                b2 = 1;
                r7.q(true);
                if (((Boolean) zq5Var2.getValue()).booleanValue() || s09Var2 == null) {
                    z4 = false;
                    r7.b0(1438722569);
                } else {
                    r7.b0(-369232769);
                    Object objP16 = r7.P();
                    if (objP16 == obj9) {
                        objP16 = new xm8(zq5Var2, (byte) 8);
                        r7.k0(objP16);
                    }
                    r09 r09Var2 = s09.Companion;
                    l80.f(s09Var2, (f13) objP16, r7, 56);
                    z4 = false;
                }
                r7.q(z4);
                p09 p09Var2 = (p09) e86Var.getValue();
                if (((Boolean) zq5Var5.getValue()).booleanValue() || p09Var2 == null) {
                    bqVar = bqVar2;
                    b33Var2 = r7;
                    b33Var2.b0(1438829705);
                } else {
                    r7.b0(-369229809);
                    String str13 = (String) v19Var5.h.getValue();
                    Object objP17 = r7.P();
                    if (objP17 == obj9) {
                        objP17 = new xm8(zq5Var5, (byte) 9);
                        r7.k0(objP17);
                    }
                    f13 f13Var3 = (f13) objP17;
                    bqVar = bqVar2;
                    l80.h(bqVar, p09Var2, str13, f13Var3, r7, 3080);
                    b33Var2 = r7;
                }
                b33Var2.q(z4);
                if (((Boolean) zq5Var6.getValue()).booleanValue()) {
                    wp7Var2 = wp7Var;
                    b33Var = b33Var2;
                    b33Var.b0(1439636201);
                    b33Var.q(z4);
                } else {
                    b33Var2.b0(1438872206);
                    boolean z9 = ((s09Var2 == null || (list2 = s09Var2.e) == null) ? z4 : list2.size()) <= 1 ? true : z4;
                    String strI = un9.i(R.string.temu_leave_question, b33Var2);
                    String strI2 = un9.i(z9 ? R.string.temu_leave_last : R.string.temu_leave_message, b33Var2);
                    String strI3 = un9.i(R.string.temu_leave, b33Var2);
                    wp7Var2 = wp7Var;
                    boolean zI4 = b33Var2.i(bqVar) | b33Var2.g(str11) | b33Var2.i(im1Var4) | ((i3 == 4 || b33Var2.i(wp7Var2)) ? true : z4) | b33Var2.i(context3);
                    Object objP18 = b33Var2.P();
                    if (zI4 || objP18 == obj9) {
                        qh qhVar = new qh((Object) bqVar, (Object) str11, (Object) im1Var4, (Object) context3, (Object) wp7Var2, (byte) 28);
                        b33Var2.k0(qhVar);
                        objP18 = qhVar;
                    }
                    f13 f13Var4 = (f13) objP18;
                    Object objP19 = b33Var2.P();
                    if (objP19 == obj9) {
                        objP19 = new xm8(zq5Var6, (byte) 13);
                        b33Var2.k0(objP19);
                    }
                    s22.d(strI, strI2, f13Var4, (f13) objP19, strI3, null, true, b33Var2, 1575936, 160);
                    b33Var = b33Var2;
                    b33Var.q(z4);
                }
            }
            objP15 = new lb3(wb4Var2, f3, (byte) 6);
            r7.k0(objP15);
            f13 f13Var22 = (f13) objP15;
            Object obj92 = obj4;
            sp8.e(un9.i(R.string.temu_title, r7), wp7Var.f, f13Var22, null, null, f13Var22, false, false, null, null, r7, 6, 0, 984);
            b2 = 1;
            r7.q(true);
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                z4 = false;
                r7.b0(1438722569);
                r7.q(z4);
                p09 p09Var22 = (p09) e86Var.getValue();
                if (((Boolean) zq5Var5.getValue()).booleanValue()) {
                    bqVar = bqVar2;
                    b33Var2 = r7;
                    b33Var2.b0(1438829705);
                    b33Var2.q(z4);
                    if (((Boolean) zq5Var6.getValue()).booleanValue()) {
                    }
                }
            }
        } else {
            wp7Var2 = wp7Var;
            b33Var = r7;
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new o19(wp7Var2, i2, b2);
        }
    }

    public static final void n(zq5 zq5Var, boolean z2) {
        zq5Var.setValue(Boolean.valueOf(z2));
    }

    public static final void o(List list, wp7 wp7Var, String str, int i2, Boolean bool) {
        if (list.isEmpty()) {
            return;
        }
        th6 th6Var = wp7Var.b;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(n72.b0((oc9) it.next()));
        }
        th6.h(th6Var, arrayList, i2, str, bool);
    }

    public static final void p(int i2, ux0 ux0Var, lf1 lf1Var, f13 f13Var, ll5 ll5Var, tb9 tb9Var, boolean z2) {
        ux0 ux0Var2;
        boolean z3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1608358065);
        int i3 = (b33Var.e(tb9Var.ordinal()) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16) | 3456 | (b33Var.g(ux0Var) ? 16384 : 8192) | 196608;
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                ll5Var = il5.b;
                z3 = true;
            } else {
                b33Var.V();
                z3 = z2;
            }
            ll5 ll5Var2 = ll5Var;
            b33Var.r();
            f(((i3 << 15) & 3670016) | ((i3 << 6) & 896) | 221238 | ((i3 >> 3) & 7168) | 12582912, ux0Var, b33Var, f13Var, ll5Var2, tb9Var, z3);
            ux0Var2 = ux0Var;
            ll5Var = ll5Var2;
            z2 = z3;
        } else {
            ux0Var2 = ux0Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60(i2, ux0Var2, f13Var, ll5Var, tb9Var, z2);
        }
    }

    public static final void q(p4 p4Var, qw7 qw7Var) {
        if (l80.H(qw7Var)) {
            Object objG = qw7Var.d.X.g(kw7.i);
            if (objG == null) {
                objG = null;
            }
            u3 u3Var = (u3) objG;
            if (u3Var != null) {
                p4Var.a(new j4(null, android.R.id.accessibilityActionSetProgress, u3Var.a, null));
            }
        }
    }

    public static int r(int i2, int i3, int i4) {
        return ((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255);
    }

    public static int s(double d2, double d3, double d4) {
        double[][] dArr = k;
        double[] dArr2 = dArr[0];
        double d5 = (dArr2[2] * d4) + (dArr2[1] * d3) + (dArr2[0] * d2);
        double[] dArr3 = dArr[1];
        double d6 = (dArr3[2] * d4) + (dArr3[1] * d3) + (dArr3[0] * d2);
        double[] dArr4 = dArr[2];
        return r(E(d5), E(d6), E((dArr4[2] * d4) + (dArr4[1] * d3) + (dArr4[0] * d2)));
    }

    public static final ky t(boolean z2) {
        ky kyVar = new ky();
        kyVar.a = z2 ? 1 : 0;
        return kyVar;
    }

    public static final my u(int i2) {
        my myVar = new my();
        myVar.a = i2;
        return myVar;
    }

    public static final oy v() {
        oy oyVar = new oy();
        oyVar.a = 0L;
        return oyVar;
    }

    public static final py w(Object obj) {
        py pyVar = new py();
        pyVar.a = obj;
        return pyVar;
    }

    public static final int x(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public boolean A(f3 f3Var, e3 e3Var, e3 e3Var2) {
        synchronized (f3Var) {
            try {
                if (f3Var.Z != e3Var) {
                    return false;
                }
                f3Var.Z = e3Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void W(e3 e3Var, e3 e3Var2) {
        e3Var.b = e3Var2;
    }

    public void X(e3 e3Var, Thread thread) {
        e3Var.a = thread;
    }

    public boolean y(f3 f3Var, b3 b3Var, b3 b3Var2) {
        synchronized (f3Var) {
            try {
                if (f3Var.Y != b3Var) {
                    return false;
                }
                f3Var.Y = b3Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean z(f3 f3Var, Object obj, Object obj2) {
        synchronized (f3Var) {
            try {
                if (f3Var.X != obj) {
                    return false;
                }
                f3Var.X = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
