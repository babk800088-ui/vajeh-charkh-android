package ir.vajehcharkh.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MainActivity extends Activity {
    private final int navy=Color.rgb(35,31,76), purple=Color.rgb(111,75,220), pale=Color.rgb(244,241,255);
    private LinearLayout root, answerRow, lettersGrid;
    private TextView levelText, clueText, coinText, progressText;
    private int level, coins;
    private final ArrayList<Integer> selected=new ArrayList<>();
    private final ArrayList<String> letters=new ArrayList<>();

    private static class Puzzle {
        String word, clue;
        Puzzle(String w,String c){word=w;clue=c;}
    }
    private final Puzzle[] puzzles={
        new Puzzle("باران","آبی که از ابرها می‌بارد"),
        new Puzzle("پنجره","راه ورود نور و دیدن فضای بیرون"),
        new Puzzle("کتاب","مجموعه‌ای از نوشته‌ها برای خواندن"),
        new Puzzle("مدرسه","محل آموزش و یادگیری"),
        new Puzzle("پرنده","جانوری دارای پر و بال"),
        new Puzzle("درخت","گیاهی چوبی با تنه و شاخه"),
        new Puzzle("دریا","پهنه گسترده آب شور"),
        new Puzzle("آسمان","فضای بالای زمین"),
        new Puzzle("دوچرخه","وسیله نقلیه دوچرخ با رکاب"),
        new Puzzle("آینه","سطحی که تصویر را بازتاب می‌دهد"),
        new Puzzle("خورشید","ستاره منظومه شمسی"),
        new Puzzle("بهار","فصل شکوفایی طبیعت"),
        new Puzzle("زمستان","سردترین فصل سال"),
        new Puzzle("کوهستان","ناحیه‌ای پوشیده از کوه"),
        new Puzzle("چراغ","وسیله تولید روشنایی"),
        new Puzzle("دستکش","پوششی برای محافظت از دست"),
        new Puzzle("فرش","پوشش بافته‌شده کف اتاق"),
        new Puzzle("گلدان","ظرف نگهداری گل"),
        new Puzzle("قایق","وسیله حرکت روی آب"),
        new Puzzle("ستاره","جرم نورانی آسمان شب"),
        new Puzzle("یخچال","دستگاه سردکننده مواد غذایی"),
        new Puzzle("مداد","ابزار نوشتن با مغز گرافیتی"),
        new Puzzle("باغچه","زمین کوچک کاشت گل و گیاه"),
        new Puzzle("مسافر","کسی که از جایی به جای دیگر می‌رود"),
        new Puzzle("آشپز","کسی که غذا آماده می‌کند"),
        new Puzzle("کتابخانه","محل نگهداری و امانت کتاب"),
        new Puzzle("دماسنج","ابزار اندازه‌گیری درجه گرما"),
        new Puzzle("کفش","پوشش محافظ پا"),
        new Puzzle("مهربانی","رفتار همراه با محبت"),
        new Puzzle("آبشار","ریزش آب از بلندی"),
        new Puzzle("آتش‌فشان","کوهی که مواد مذاب بیرون می‌دهد"),
        new Puzzle("اقیانوس","بزرگ‌ترین پهنه آب شور"),
        new Puzzle("جزیره","خشکی میان آب"),
        new Puzzle("بیابان","سرزمین خشک و کم‌باران"),
        new Puzzle("جنگل","ناحیه‌ای پوشیده از درختان"),
        new Puzzle("رودخانه","جریان طبیعی و پیوسته آب"),
        new Puzzle("چشمه","محل جوشش آب از زمین"),
        new Puzzle("تالاب","زیستگاه آبی کم‌عمق"),
        new Puzzle("ساحل","مرز خشکی و دریا"),
        new Puzzle("صخره","توده بزرگ و سخت سنگ"),
        new Puzzle("غار","فضای خالی طبیعی در دل سنگ"),
        new Puzzle("دره","زمین پست میان بلندی‌ها"),
        new Puzzle("دشت","زمین هموار و گسترده"),
        new Puzzle("قله","بلندترین نقطه کوه"),
        new Puzzle("نسیم","باد ملایم"),
        new Puzzle("توفان","باد بسیار شدید"),
        new Puzzle("رعد","صدای ناشی از آذرخش"),
        new Puzzle("رنگین‌کمان","قوس رنگی پس از باران"),
        new Puzzle("شبنم","قطره‌های ریز آب روی گیاه"),
        new Puzzle("مهتاب","نور ماه در شب"),
        new Puzzle("فرمان","وسیله کنترل جهت خودرو"),
        new Puzzle("ترمز","وسیله کم‌کردن سرعت و توقف"),
        new Puzzle("موتور","بخش مولد نیروی حرکت"),
        new Puzzle("قطار","وسیله نقلیه روی ریل"),
        new Puzzle("هواپیما","وسیله پرواز در آسمان"),
        new Puzzle("بالگرد","وسیله پرنده با ملخ گردان"),
        new Puzzle("کشتی","شناور بزرگ دریایی"),
        new Puzzle("اتوبوس","وسیله حمل‌ونقل گروهی"),
        new Puzzle("تونل","گذرگاه زیرزمینی یا در دل کوه"),
        new Puzzle("پلکان","ردیف پله برای بالا و پایین رفتن"),
        new Puzzle("آسانسور","وسیله جابه‌جایی عمودی"),
        new Puzzle("ایستگاه","محل توقف وسیله نقلیه"),
        new Puzzle("چراغ‌راهنما","ابزار کنترل عبور و مرور"),
        new Puzzle("چمدان","کیف بزرگ مخصوص سفر"),
        new Puzzle("نقشه","نمای ترسیمی مکان‌ها"),
        new Puzzle("قطب‌نما","ابزار نشان‌دادن جهت‌ها"),
        new Puzzle("دانشگاه","مرکز آموزش عالی"),
        new Puzzle("آزمایشگاه","محل انجام آزمایش علمی"),
        new Puzzle("کتابدار","مسئول سامان‌دهی کتاب‌ها"),
        new Puzzle("دانشمند","پژوهشگر و تولیدکننده دانش"),
        new Puzzle("مهندس","متخصص طراحی و ساخت"),
        new Puzzle("معمار","طراح ساختمان و فضا"),
        new Puzzle("پزشک","درمانگر بیماری‌ها"),
        new Puzzle("پرستار","مراقب و یاری‌رسان بیمار"),
        new Puzzle("داروساز","متخصص تهیه و شناخت دارو"),
        new Puzzle("نویسنده","آفریننده متن و کتاب"),
        new Puzzle("هنرمند","آفریننده اثر هنری"),
        new Puzzle("بازیگر","اجراکننده نقش نمایشی"),
        new Puzzle("موسیقی","هنر ترکیب صداها"),
        new Puzzle("نقاشی","هنر تصویرسازی با رنگ"),
        new Puzzle("مجسمه","اثر هنری سه‌بعدی"),
        new Puzzle("نمایشگاه","محل ارائه آثار و کالاها"),
        new Puzzle("کارگاه","محل انجام کار یا ساخت"),
        new Puzzle("کارخانه","مرکز تولید صنعتی"),
        new Puzzle("رایانه","دستگاه پردازش اطلاعات"),
        new Puzzle("صفحه‌کلید","ابزار ورود نوشته به رایانه"),
        new Puzzle("عدالت","رعایت حق و انصاف"),
        new Puzzle("شجاعت","توان روبه‌روشدن با ترس"),
        new Puzzle("صداقت","راستگویی و درستی"),
        new Puzzle("دانایی","داشتن دانش و آگاهی"),
        new Puzzle("تجربه","دانشی که از عمل به دست می‌آید"),
        new Puzzle("امیدوار","دارای انتظار مثبت از آینده"),
        new Puzzle("پشتکار","ادامه تلاش با وجود دشواری"),
        new Puzzle("همکاری","کارکردن همراه دیگران"),
        new Puzzle("مسئولیت","وظیفه‌ای که بر عهده فرد است"),
        new Puzzle("آزادی","رهایی از اجبار و محدودیت"),
        new Puzzle("آرامش","نبود تنش و نگرانی"),
        new Puzzle("دوستی","رابطه صمیمانه میان افراد"),
        new Puzzle("اعتماد","باور به درستی دیگری"),
        new Puzzle("احترام","ارزش‌گذاری به دیگران"),
        new Puzzle("گذشت","چشم‌پوشی از خطای دیگران"),
        new Puzzle("بخشش","دادن یا عفو کردن"),
        new Puzzle("خلاقیت","توان ساختن ایده تازه"),
        new Puzzle("پایداری","ماندن و دوام آوردن"),
        new Puzzle("پیشرفت","حرکت به سوی وضعیت بهتر"),
        new Puzzle("موفقیت","رسیدن به هدف"),
        new Puzzle("دانش","آگاهی و شناخت"),
        new Puzzle("پژوهش","جست‌وجوی روشمند برای شناخت"),
        new Puzzle("اندیشه","فرایند فکرکردن"),
        new Puzzle("تصمیم","انتخاب پس از بررسی"),
        new Puzzle("تمرکز","توجه کامل به یک موضوع"),
        new Puzzle("حافظه","توان نگهداری و یادآوری اطلاعات"),
        new Puzzle("کهکشان","مجموعه عظیم ستارگان و گاز"),
        new Puzzle("سیاره","جرمی که به دور ستاره می‌گردد"),
        new Puzzle("مدار","مسیر گردش یک جرم آسمانی"),
        new Puzzle("شهاب","جرم آسمانی نورانی هنگام ورود"),
        new Puzzle("فضانورد","کسی که به فضا سفر می‌کند"),
        new Puzzle("تلسکوپ","ابزار دیدن اجرام دوردست"),
        new Puzzle("جاذبه","نیروی کشش میان جرم‌ها"),
        new Puzzle("اتم","واحد بنیادی سازنده ماده"),
        new Puzzle("مولکول","گروهی از اتم‌های پیوندخورده"),
        new Puzzle("انرژی","توانایی انجام کار"),
        new Puzzle("الکتریسیته","پدیده مرتبط با بارهای الکتریکی"),
        new Puzzle("مغناطیس","خاصیت جذب آهن و برخی فلزات"),
        new Puzzle("سلول","واحد بنیادی ساختار جانداران"),
        new Puzzle("باکتری","جاندار ریز تک‌سلولی"),
        new Puzzle("اکسیژن","گاز ضروری برای تنفس"),
        new Puzzle("اکوسیستم","مجموعه جانداران و محیطشان"),
        new Puzzle("فسیل","باقی‌مانده جاندار باستانی"),
        new Puzzle("آتشفشان","دهانه خروج مواد مذاب زمین"),
        new Puzzle("زلزله","لرزش ناگهانی پوسته زمین"),
        new Puzzle("اقلیم","الگوی بلندمدت آب‌وهوای منطقه"),
        new Puzzle("ارغوان","نام درختی با گل‌های زیبا"),
        new Puzzle("آلاله","گلی بهاری با گلبرگ‌های رنگی"),
        new Puzzle("یاسمن","گل خوشبوی سفید یا زرد"),
        new Puzzle("نرگس","گل پیازی معطر"),
        new Puzzle("سنبل","گل خوشه‌ای معطر بهاری"),
        new Puzzle("لاله","گل جام‌مانند بهاری"),
        new Puzzle("بنفشه","گل کوچک و معطر"),
        new Puzzle("شقایق","گل وحشی سرخ‌رنگ"),
        new Puzzle("نیلوفر","گل آبزی زیبا"),
        new Puzzle("اقاقیا","درختی با گل‌های خوشه‌ای"),
        new Puzzle("سرو","درخت همیشه‌سبز و بلند"),
        new Puzzle("چنار","درختی بزرگ با برگ‌های پنجه‌ای"),
        new Puzzle("بلوط","درختی با میوه فندقی"),
        new Puzzle("کاج","درخت مخروطی همیشه‌سبز"),
        new Puzzle("بید","درختی با شاخه‌های آویزان"),
        new Puzzle("گردو","درخت و میوه مغزدار"),
        new Puzzle("پسته","مغز خوراکی سبزرنگ"),
        new Puzzle("بادام","مغز خوراکی در پوسته سخت"),
        new Puzzle("فندق","مغز خوراکی گرد"),
        new Puzzle("زعفران","ادویه سرخ و گران‌بها"),
        new Puzzle("دارچین","ادویه معطر پوست درخت"),
        new Puzzle("هل","دانه معطر در آشپزی"),
        new Puzzle("زنجبیل","ریشه تند و معطر"),
        new Puzzle("وانیل","ماده معطر شیرینی‌پزی"),
        new Puzzle("معما","پرسشی نیازمند فکر برای حل"),
        new Puzzle("چیستان","پرسش پوشیده با پاسخ پنهان"),
        new Puzzle("جدول","شبکه‌ای از خانه‌های منظم"),
        new Puzzle("واژه","یک واحد معنادار زبان"),
        new Puzzle("حروف","نشانه‌های نوشتاری زبان"),
        new Puzzle("فرهنگ","مجموعه باورها و شیوه زندگی"),
        new Puzzle("ادبیات","آثار نوشتاری هنری"),
        new Puzzle("داستان","روایت رویدادها و شخصیت‌ها"),
        new Puzzle("شعر","سخن آهنگین و خیال‌انگیز"),
        new Puzzle("افسانه","داستان کهن و شگفت‌انگیز"),
        new Puzzle("ضرب‌المثل","گفته کوتاه و پندآموز"),
        new Puzzle("ترجمه","برگردان متن به زبان دیگر"),
        new Puzzle("دستور","قواعد ساخت زبان"),
        new Puzzle("املاء","درست‌نویسی واژه‌ها"),
        new Puzzle("مترادف","واژه هم‌معنی"),
        new Puzzle("متضاد","واژه با معنی مخالف"),
        new Puzzle("گویش","گونه محلی یک زبان"),
        new Puzzle("فرهنگستان","نهاد سامان‌دهی واژه‌ها"),
        new Puzzle("کتابت","نوشتن و نسخه‌برداری"),
        new Puzzle("خوشنویسی","هنر زیبانوشتن")
,
        new Puzzle("آبگوشت","غذای سنتی ایرانی با گوشت و حبوبات"),
        new Puzzle("آشپزخانه","فضای آماده‌کردن غذا"),
        new Puzzle("املت","غذایی از تخم‌مرغ و گوجه"),
        new Puzzle("کباب","گوشت بریان‌شده روی آتش"),
        new Puzzle("خورشت","غذای ایرانی همراه برنج"),
        new Puzzle("زرشک","میوه سرخ و ترش"),
        new Puzzle("کشک","فرآورده لبنی غلیظ و شور"),
        new Puzzle("دوغ","نوشیدنی لبنی و خنک"),
        new Puzzle("ماست","فرآورده ترش و سفید شیر"),
        new Puzzle("خامه","چربی غلیظ شیر"),
        new Puzzle("پنیر","فرآورده لبنی جامد"),
        new Puzzle("کره","چربی گرفته‌شده از شیر"),
        new Puzzle("عسل","شیرینی طبیعی تولید زنبور"),
        new Puzzle("سرکه","مایع ترش حاصل از تخمیر"),
        new Puzzle("عدس","حبوبات ریز و قهوه‌ای"),
        new Puzzle("نخود","حبوبات گرد و زرد"),
        new Puzzle("لوبیا","حبوبات پرکاربرد در غذا"),
        new Puzzle("ماش","حبوبات کوچک سبزرنگ"),
        new Puzzle("برنج","دانه اصلی بسیاری از غذاها"),
        new Puzzle("گندم","غله مورد استفاده برای آرد"),
        new Puzzle("ذرت","غله دانه‌درشت زرد"),
        new Puzzle("ارزن","غله‌ای ریزدانه"),
        new Puzzle("بلغور","دانه خردشده گندم"),
        new Puzzle("ماکارونی","غذای تهیه‌شده از خمیر آرد"),
        new Puzzle("لازانیا","غذای لایه‌ای ایتالیایی"),
        new Puzzle("پیتزا","غذای خمیری با پنیر و مخلفات"),
        new Puzzle("ساندویچ","غذا میان دو تکه نان"),
        new Puzzle("سالاد","ترکیب سبزی و مواد خوراکی"),
        new Puzzle("سوپ","غذای آبکی و گرم"),
        new Puzzle("شربت","نوشیدنی شیرین"),
        new Puzzle("لیموناد","نوشیدنی خنک لیمویی"),
        new Puzzle("قهوه","نوشیدنی دم‌کرده دانه برشته"),
        new Puzzle("کاکائو","ماده تلخ و معطر شکلات"),
        new Puzzle("شکلات","خوراکی تهیه‌شده از کاکائو"),
        new Puzzle("بیسکویت","شیرینی خشک و ترد"),
        new Puzzle("کلوچه","شیرینی گرد و مغزدار"),
        new Puzzle("باقلوا","شیرینی لایه‌ای و شربتی"),
        new Puzzle("نبات","بلور شیرین شکر"),
        new Puzzle("آچار","ابزار باز و بسته‌کردن پیچ و مهره"),
        new Puzzle("پیچگوشتی","ابزار چرخاندن پیچ"),
        new Puzzle("چکش","ابزار کوبیدن میخ"),
        new Puzzle("اره","ابزار بریدن چوب"),
        new Puzzle("مته","ابزار سوراخ‌کاری"),
        new Puzzle("انبردست","ابزار گرفتن و خم‌کردن"),
        new Puzzle("گیره","وسیله نگهدارنده قطعه"),
        new Puzzle("تراز","ابزار سنجش افقی و عمودی"),
        new Puzzle("خطکش","ابزار رسم خط و اندازه‌گیری"),
        new Puzzle("گونیا","ابزار رسم زاویه قائمه"),
        new Puzzle("پرگار","ابزار رسم دایره"),
        new Puzzle("قیچی","ابزار بریدن کاغذ و پارچه"),
        new Puzzle("کاتر","ابزار برش با تیغه کشویی"),
        new Puzzle("سوهان","ابزار صاف‌کردن سطح"),
        new Puzzle("قلممو","ابزار رنگ‌آمیزی"),
        new Puzzle("غلتک","ابزار پخش رنگ روی سطح"),
        new Puzzle("فرغون","وسیله حمل بار با یک چرخ"),
        new Puzzle("بیل","ابزار کندن و جابه‌جایی خاک"),
        new Puzzle("کلنگ","ابزار کندن زمین سخت"),
        new Puzzle("نردبان","وسیله بالا رفتن از ارتفاع"),
        new Puzzle("داربست","سازه موقت کار در ارتفاع"),
        new Puzzle("آجر","قطعه ساختمانی پخته از خاک"),
        new Puzzle("سیمان","ماده چسباننده در بتن"),
        new Puzzle("بتن","ترکیب سیمان و سنگدانه و آب"),
        new Puzzle("میلگرد","میله فولادی تقویت بتن"),
        new Puzzle("کاشی","پوشش لعاب‌دار دیوار و کف"),
        new Puzzle("سرامیک","پوشش سخت پخته‌شده"),
        new Puzzle("سنگفرش","پوشش سنگی مسیر"),
        new Puzzle("ستون","عضو عمودی باربر ساختمان"),
        new Puzzle("تیرآهن","مقطع فولادی سازه‌ای"),
        new Puzzle("فونداسیون","بخش زیرین انتقال بار ساختمان"),
        new Puzzle("سقف","پوشش بالایی فضای ساختمان"),
        new Puzzle("دیوار","جداکننده یا باربر فضا"),
        new Puzzle("ناودان","مسیر هدایت آب باران"),
        new Puzzle("عایق","لایه جلوگیری از انتقال گرما یا رطوبت"),
        new Puzzle("ابریشم","الیاف طبیعی و براق"),
        new Puzzle("پنبه","الیاف نرم گیاهی"),
        new Puzzle("پشم","پوشش گرم بدن گوسفند"),
        new Puzzle("کتان","الیاف گیاهی پارچه‌بافی"),
        new Puzzle("مخمل","پارچه پرزدار و نرم"),
        new Puzzle("ساتن","پارچه صاف و براق"),
        new Puzzle("چرم","پوست دباغی‌شده"),
        new Puzzle("نمد","پارچه فشرده از الیاف"),
        new Puzzle("قالی","فرش دست‌بافت پرنقش"),
        new Puzzle("گلیم","بافته تخت بدون پرز"),
        new Puzzle("جوراب","پوشش پارچه‌ای پا"),
        new Puzzle("پیراهن","لباس بالاتنه"),
        new Puzzle("شلوار","لباس پوشاننده پاها"),
        new Puzzle("مانتو","لباس رویی"),
        new Puzzle("روسری","پوشش پارچه‌ای سر"),
        new Puzzle("کلاه","پوشش سر"),
        new Puzzle("پالتو","لباس گرم بلند"),
        new Puzzle("بارانی","لباس محافظ در برابر باران"),
        new Puzzle("کمربند","بند نگهدارنده شلوار"),
        new Puzzle("دکمه","بست کوچک لباس"),
        new Puzzle("زیپ","بست دندانه‌دار لباس"),
        new Puzzle("سنجاق","میله باریک برای اتصال"),
        new Puzzle("چتر","وسیله محافظت از باران"),
        new Puzzle("کوله","کیف حمل‌شونده روی پشت"),
        new Puzzle("چکمه","کفش بلند"),
        new Puzzle("صندل","پاپوش سبک و باز"),
        new Puzzle("دمپایی","پاپوش راحت خانگی"),
        new Puzzle("گردنبند","زیورآلات دور گردن"),
        new Puzzle("دستبند","زیورآلات دور مچ"),
        new Puzzle("انگشتر","حلقه زینتی انگشت"),
        new Puzzle("گوشواره","زیورآلات گوش"),
        new Puzzle("النگو","حلقه زینتی مچ دست"),
        new Puzzle("دفترچه","کتابچه کوچک یادداشت"),
        new Puzzle("خودکار","ابزار نوشتن با جوهر"),
        new Puzzle("خودنویس","قلم جوهری با نوک"),
        new Puzzle("پاککن","وسیله پاک‌کردن نوشته مدادی"),
        new Puzzle("تراش","ابزار تیزکردن مداد"),
        new Puzzle("ماژیک","قلم نوشتاری با جوهر رنگی"),
        new Puzzle("مدادرنگی","مداد دارای مغز رنگی"),
        new Puzzle("آبرنگ","رنگ محلول در آب"),
        new Puzzle("گواش","رنگ پوشاننده و مات"),
        new Puzzle("سهپایه","پایه نگهدارنده تابلو"),
        new Puzzle("کاغذ","ورق نازک برای نوشتن"),
        new Puzzle("مقوا","کاغذ ضخیم و محکم"),
        new Puzzle("پاکت","پوشش کاغذی نامه"),
        new Puzzle("تمبر","برچسب بهای ارسال نامه"),
        new Puzzle("نامه","پیام نوشته‌شده برای دیگری"),
        new Puzzle("نشانی","اطلاعات محل سکونت"),
        new Puzzle("امضا","نشان اختصاصی پای نوشته"),
        new Puzzle("پرونده","مجموعه اسناد مرتبط"),
        new Puzzle("بایگانی","محل نگهداری اسناد"),
        new Puzzle("تقویم","جدول روزها و ماه‌ها"),
        new Puzzle("سررسید","دفتر برنامه و یادداشت روزانه"),
        new Puzzle("ماشینحساب","ابزار انجام محاسبات"),
        new Puzzle("چاپگر","دستگاه چاپ متن و تصویر"),
        new Puzzle("اسکنر","دستگاه تبدیل کاغذ به تصویر دیجیتال"),
        new Puzzle("بلندگو","وسیله پخش صدای تقویت‌شده"),
        new Puzzle("میکروفن","وسیله دریافت صدا"),
        new Puzzle("هدفون","وسیله شنیدن خصوصی صدا"),
        new Puzzle("دوربین","دستگاه ثبت تصویر"),
        new Puzzle("لنز","عدسی تشکیل‌دهنده تصویر"),
        new Puzzle("باتری","منبع ذخیره انرژی الکتریکی"),
        new Puzzle("شارژر","وسیله شارژ باتری"),
        new Puzzle("پردازنده","بخش اجرای دستورهای رایانه"),
        new Puzzle("نمایشگر","صفحه نمایش تصویر"),
        new Puzzle("شبکه","سامانه اتصال چند دستگاه"),
        new Puzzle("اینترنت","شبکه جهانی ارتباط رایانه‌ها"),
        new Puzzle("خرس","پستاندار بزرگ و نیرومند"),
        new Puzzle("روباه","جانوری زیرک با دم پشمالو"),
        new Puzzle("گرگ","شکارچی گروهی از خانواده سگ‌سانان"),
        new Puzzle("پلنگ","گربه‌سان درنده و خالدار"),
        new Puzzle("یوزپلنگ","جانوری بسیار تندرو"),
        new Puzzle("گورخر","جانوری راه‌راه آفریقایی"),
        new Puzzle("زرافه","جانوری بلندگردن"),
        new Puzzle("فیل","پستاندار بزرگ با خرطوم"),
        new Puzzle("کرگدن","جانوری بزرگ با شاخ بینی"),
        new Puzzle("گوزن","جانوری شاخ‌دار و تندرو"),
        new Puzzle("آهو","جانوری ظریف و تیزپا"),
        new Puzzle("بزکوهی","جانوری چابک در کوهستان"),
        new Puzzle("شتر","جانور سازگار با بیابان"),
        new Puzzle("اسب","جانور اهلی برای سواری"),
        new Puzzle("الاغ","جانور باربر گوش‌بلند"),
        new Puzzle("گاو","دام اهلی شیرده"),
        new Puzzle("گوسفند","دام پشمالو و اهلی"),
        new Puzzle("سنجاب","جانور کوچک درخت‌زی"),
        new Puzzle("خرگوش","جانوری گوش‌بلند و تندپا"),
        new Puzzle("لاکپشت","خزنده دارای لاک سخت"),
        new Puzzle("تمساح","خزنده بزرگ آبزی"),
        new Puzzle("مارمولک","خزنده کوچک با دم بلند"),
        new Puzzle("آفتابپرست","خزنده تغییررنگ‌دهنده"),
        new Puzzle("قورباغه","دوزیست جهنده"),
        new Puzzle("سمندر","دوزیست دم‌دار"),
        new Puzzle("پنگوئن","پرنده شناگر قطبی"),
        new Puzzle("شترمرغ","بزرگ‌ترین پرنده زنده"),
        new Puzzle("طاووس","پرنده با دم رنگین"),
        new Puzzle("عقاب","پرنده شکاری نیرومند"),
        new Puzzle("شاهین","پرنده شکاری تیزپرواز"),
        new Puzzle("جغد","پرنده شب‌زی با چشم درشت"),
        new Puzzle("دارکوب","پرنده نوک‌زن تنه درخت"),
        new Puzzle("فلامینگو","پرنده آبزی صورتی‌رنگ"),
        new Puzzle("پلیکان","پرنده آبزی با کیسه زیر نوک"),
        new Puzzle("قناری","پرنده آوازخوان زرد"),
        new Puzzle("طوطی","پرنده سخنگو و رنگارنگ"),
        new Puzzle("کبوتر","پرنده شهری دانه‌خوار"),
        new Puzzle("کلاغ","پرنده سیاه و باهوش"),
        new Puzzle("گنجشک","پرنده کوچک شهری"),
        new Puzzle("زنبور","حشره تولیدکننده عسل"),
        new Puzzle("پروانه","حشره بال‌رنگین"),
        new Puzzle("سنجاقک","حشره بال‌بلند کنار آب"),
        new Puzzle("مورچه","حشره اجتماعی و پرتلاش"),
        new Puzzle("عنکبوت","بندپای تار‌تن"),
        new Puzzle("عقرب","بندپای دارای نیش"),
        new Puzzle("ملخ","حشره جهنده گیاه‌خوار"),
        new Puzzle("سوسک","حشره دارای بالپوش سخت"),
        new Puzzle("کفشدوزک","سوسک کوچک خالدار"),
        new Puzzle("سیب","میوه گرد و آبدار"),
        new Puzzle("گلابی","میوه زنگوله‌ای و شیرین"),
        new Puzzle("هلو","میوه نرم و هسته‌دار"),
        new Puzzle("شلیل","میوه صاف و هسته‌دار"),
        new Puzzle("زردآلو","میوه نارنجی تابستانی"),
        new Puzzle("آلبالو","میوه کوچک و ترش"),
        new Puzzle("گیلاس","میوه قرمز و هسته‌دار"),
        new Puzzle("آلو","میوه هسته‌دار گوشتی"),
        new Puzzle("انجیر","میوه شیرین با دانه‌های ریز"),
        new Puzzle("خرما","میوه شیرین نخل"),
        new Puzzle("تمشک","میوه خوشه‌ای و دانه‌دار"),
        new Puzzle("شاهتوت","میوه تیره و آبدار"),
        new Puzzle("هندوانه","میوه بزرگ و آبدار تابستانی"),
        new Puzzle("طالبی","میوه خوشبو با گوشت نارنجی"),
        new Puzzle("خربزه","میوه شیرین و معطر"),
        new Puzzle("خیار","میوه سبز و پرآب"),
        new Puzzle("گوجه","میوه پرکاربرد در سالاد"),
        new Puzzle("بادمجان","سبزی بنفش و کشیده"),
        new Puzzle("کدو","سبزی با پوست سبز یا زرد"),
        new Puzzle("هویج","ریشه خوراکی نارنجی"),
        new Puzzle("شلغم","ریشه خوراکی زمستانی"),
        new Puzzle("تربچه","ریشه کوچک و تند"),
        new Puzzle("چغندر","ریشه خوراکی سرخ"),
        new Puzzle("سیبزمینی","غده خوراکی زیرزمینی"),
        new Puzzle("پیاز","سبزی لایه‌لایه و تند"),
        new Puzzle("سیر","غده معطر و پرخاصیت"),
        new Puzzle("فلفل","چاشنی تند یا شیرین"),
        new Puzzle("کاهو","سبزی برگ‌دار سالاد"),
        new Puzzle("اسفناج","سبزی برگ‌دار خوراکی"),
        new Puzzle("جعفری","سبزی معطر آشپزی"),
        new Puzzle("گشنیز","سبزی معطر با برگ ظریف"),
        new Puzzle("ریحان","سبزی خوشبوی بنفش یا سبز"),
        new Puzzle("نعناع","سبزی معطر خنک"),
        new Puzzle("ترخون","سبزی معطر با برگ باریک"),
        new Puzzle("شوید","سبزی معطر پرکاربرد"),
        new Puzzle("تره","سبزی برگ‌باریک"),
        new Puzzle("کرفس","سبزی ساقه‌دار"),
        new Puzzle("کلم","سبزی برگ‌لایه‌ای"),
        new Puzzle("گلکلم","سبزی سفید و خوشه‌ای"),
        new Puzzle("بروکلی","سبزی سبز گل‌مانند"),
        new Puzzle("قارچ","خوراکی گوشتی بدون کلروفیل"),
        new Puzzle("زیتون","میوه کوچک روغنی"),
        new Puzzle("لیمو","میوه ترش و معطر"),
        new Puzzle("پرتقال","مرکبات شیرین و آبدار"),
        new Puzzle("نارنگی","مرکبات کوچک و خوشبو"),
        new Puzzle("گریپفروت","مرکبات درشت با مزه تلخ"),
        new Puzzle("موز","میوه کشیده و زرد"),
        new Puzzle("آناناس","میوه گرمسیری خاردار"),
        new Puzzle("مکعب","جسمی با شش وجه مربع"),
        new Puzzle("مخروط","جسمی با قاعده دایره و رأس"),
        new Puzzle("استوانه","جسمی با دو قاعده دایره‌ای"),
        new Puzzle("مثلث","شکل هندسی سه‌ضلعی"),
        new Puzzle("مستطیل","چهارضلعی با زاویه قائمه"),
        new Puzzle("لوزی","چهارضلعی با ضلع‌های برابر"),
        new Puzzle("ذوزنقه","چهارضلعی با یک جفت ضلع موازی"),
        new Puzzle("قطر","پاره‌خط میان دو رأس روبه‌رو"),
        new Puzzle("شعاع","فاصله مرکز دایره تا محیط"),
        new Puzzle("محیط","اندازه دور یک شکل"),
        new Puzzle("مساحت","اندازه سطح یک شکل"),
        new Puzzle("زاویه","فضای میان دو نیم‌خط"),
        new Puzzle("موازی","خط‌هایی با فاصله ثابت"),
        new Puzzle("عمود","خط‌های دارای زاویه قائمه"),
        new Puzzle("کسر","نمایش بخشی از یک کل"),
        new Puzzle("اعشار","روش نوشتن عدد با ممیز"),
        new Puzzle("درصد","مقدار از هر صد"),
        new Puzzle("میانگین","حاصل تقسیم مجموع بر تعداد"),
        new Puzzle("مجموع","حاصل جمع چند مقدار"),
        new Puzzle("تفاضل","حاصل کم‌کردن دو مقدار"),
        new Puzzle("تقسیم","پخش‌کردن به سهم‌های برابر"),
        new Puzzle("مجهول","مقدار ناشناخته در مسئله"),
        new Puzzle("معادله","برابری دارای مجهول"),
        new Puzzle("الگو","روند تکرارشونده یا قانونمند"),
        new Puzzle("تقارن","همسانی دو سوی یک شکل"),
        new Puzzle("مختصات","نشانی عددی یک نقطه"),
        new Puzzle("محور","خط مرجع در نمودار"),
        new Puzzle("پادشاه","حاکم یک پادشاهی"),
        new Puzzle("سرباز","عضو نیروی نظامی"),
        new Puzzle("سپاه","نیروی سازمان‌یافته نظامی"),
        new Puzzle("قلعه","دژ مستحکم دفاعی"),
        new Puzzle("بارو","دیوار بلند دفاعی شهر"),
        new Puzzle("خندق","گودال دفاعی پیرامون دژ"),
        new Puzzle("تاج","نشان زرین پادشاهی"),
        new Puzzle("گنجینه","محل نگهداری اشیای ارزشمند"),
        new Puzzle("سکه","پول فلزی"),
        new Puzzle("کاروان","گروه مسافران و بازرگانان"),
        new Puzzle("بازار","محل خریدوفروش کالا"),
        new Puzzle("کاروانسرا","اقامتگاه میان‌راهی کاروان"),
        new Puzzle("مسجد","بنای عبادت مسلمانان"),
        new Puzzle("محراب","جایگاه امام جماعت در مسجد"),
        new Puzzle("مناره","برج بلند کنار مسجد"),
        new Puzzle("گنبد","پوشش خمیده سقف بنا"),
        new Puzzle("ایوان","فضای سرپوشیده و باز از یک سو"),
        new Puzzle("کتیبه","نوشته حک‌شده بر بنا"),
        new Puzzle("باغستان","زمین گسترده دارای باغ"),
        new Puzzle("آبانبار","مخزن ذخیره آب"),
        new Puzzle("قنات","راه زیرزمینی انتقال آب"),
        new Puzzle("یخدان","سازه سنتی نگهداری یخ"),
        new Puzzle("بادگیر","سازه هدایت باد به ساختمان"),
        new Puzzle("چهارسوق","تقاطع اصلی بازار سنتی"),
        new Puzzle("میدان","فضای باز شهری"),
        new Puzzle("سنگنگاره","تصویر کنده‌شده روی سنگ"),
        new Puzzle("آذرخش","تخلیه الکتریکی در جو"),
        new Puzzle("تگرگ","بارش گلوله‌های یخ"),
        new Puzzle("بوران","باد شدید همراه برف"),
        new Puzzle("کولاک","باد تند همراه برف"),
        new Puzzle("یخبندان","پوشیده‌شدن سطح از یخ"),
        new Puzzle("خشکسالی","کمبود طولانی بارش"),
        new Puzzle("سیلاب","جریان و طغیان آب"),
        new Puzzle("گردباد","باد چرخان شدید"),
        new Puzzle("سونامی","موج عظیم ناشی از جابه‌جایی آب"),
        new Puzzle("گسل","شکستگی جابه‌جاشده سنگ‌ها"),
        new Puzzle("گدازه","مواد مذاب بیرون‌ریخته"),
        new Puzzle("ماگما","سنگ مذاب درون زمین"),
        new Puzzle("رسوب","مواد ته‌نشین‌شده"),
        new Puzzle("فرسایش","ساییدگی و جابه‌جایی خاک و سنگ"),
        new Puzzle("زمینلغزه","حرکت توده خاک و سنگ در شیب"),
        new Puzzle("قطب","یکی از دو انتهای محور زمین"),
        new Puzzle("استوا","دایره فرضی میانه زمین"),
        new Puzzle("نیمکره","نیمی از کره"),
        new Puzzle("قاره","خشکی بسیار بزرگ زمین"),
        new Puzzle("فلات","سرزمین بلند و نسبتاً هموار"),
        new Puzzle("جلگه","زمین هموار و کم‌ارتفاع"),
        new Puzzle("تنگه","گذرگاه باریک میان دو خشکی"),
        new Puzzle("خلیج","پیش‌رفتگی آب در خشکی"),
        new Puzzle("دماغه","پیش‌آمدگی خشکی در آب"),
        new Puzzle("آبراه","مسیر عبور آب یا کشتی"),
        new Puzzle("بندر","محل پهلوگیری کشتی‌ها"),
        new Puzzle("لنگرگاه","محل توقف و لنگراندازی کشتی"),
        new Puzzle("سازمان","گروه دارای ساختار و هدف"),
        new Puzzle("مدیریت","فرایند هدایت و هماهنگی کار"),
        new Puzzle("اقتصاد","دانش تولید و توزیع منابع"),
        new Puzzle("سرمایه","دارایی به‌کارگرفته‌شده برای تولید"),
        new Puzzle("درآمد","پولی که به دست می‌آید"),
        new Puzzle("هزینه","مقدار پول مصرف‌شده"),
        new Puzzle("بودجه","برنامه درآمد و هزینه"),
        new Puzzle("پسانداز","بخشی از درآمد که نگه داشته می‌شود"),
        new Puzzle("وام","پول قرض‌گرفته‌شده"),
        new Puzzle("بهره","مبلغ افزوده بر اصل وام"),
        new Puzzle("تورم","افزایش پیوسته سطح عمومی قیمت‌ها"),
        new Puzzle("بازرگان","فرد فعال در خریدوفروش کالا"),
        new Puzzle("صادرات","فروش کالا به خارج کشور"),
        new Puzzle("واردات","خرید کالا از خارج کشور"),
        new Puzzle("تولید","ساخت کالا یا ارائه خدمت"),
        new Puzzle("مصرف","استفاده از کالا یا خدمت"),
        new Puzzle("تقاضا","میزان خواست خریداران"),
        new Puzzle("عرضه","مقدار ارائه‌شده به بازار"),
        new Puzzle("رقابت","کوشش برای پیشی‌گرفتن"),
        new Puzzle("قرارداد","توافق الزام‌آور میان طرف‌ها"),
        new Puzzle("فاکتور","سند خریدوفروش کالا"),
        new Puzzle("رسید","مدرک دریافت وجه یا کالا"),
        new Puzzle("مالیات","وجه پرداختی به دولت"),
        new Puzzle("بیمه","سازوکار جبران زیان احتمالی"),
        new Puzzle("حقوق","دستمزد دوره‌ای کار"),
        new Puzzle("دستمزد","پاداش مالی انجام کار"),
        new Puzzle("کارآفرین","فرد ایجادکننده کسب‌وکار"),
        new Puzzle("نوآوری","ارائه روش یا محصول تازه"),
        new Puzzle("بهرهوری","نسبت نتیجه به منابع مصرفی"),
        new Puzzle("کیفیت","میزان خوبی و مرغوبیت"),
        new Puzzle("استاندارد","معیار پذیرفته‌شده سنجش"),
        new Puzzle("ستارهشناس","پژوهشگر اجرام آسمانی"),
        new Puzzle("اخترشناس","دانشمند بررسی ستارگان"),
        new Puzzle("زیستشناس","پژوهشگر جانداران"),
        new Puzzle("زمینشناس","پژوهشگر ساختار زمین"),
        new Puzzle("فیزیکدان","پژوهشگر ماده و انرژی"),
        new Puzzle("شیمیدان","پژوهشگر مواد و واکنش‌ها"),
        new Puzzle("ریاضیدان","پژوهشگر دانش ریاضی"),
        new Puzzle("باستانشناس","پژوهشگر آثار تمدن‌های گذشته"),
        new Puzzle("جامعهشناس","پژوهشگر جامعه انسانی"),
        new Puzzle("روانشناس","پژوهشگر ذهن و رفتار"),
        new Puzzle("زبانشناس","پژوهشگر زبان"),
        new Puzzle("مترجم","برگرداننده متن یا گفتار"),
        new Puzzle("روزنامهنگار","تهیه‌کننده خبر و گزارش"),
        new Puzzle("خبرنگار","گزارشگر رویدادها"),
        new Puzzle("ویراستار","اصلاح‌کننده متن"),
        new Puzzle("کارگردان","هدایت‌کننده اجرای اثر نمایشی"),
        new Puzzle("تهیهکننده","مدیر فراهم‌کردن امکانات تولید"),
        new Puzzle("عکاس","ثبت‌کننده تصویر با دوربین"),
        new Puzzle("مجری","گرداننده برنامه"),
        new Puzzle("داور","قضاوت‌کننده مسابقه یا اختلاف"),
        new Puzzle("داستاننویس","آفریننده روایت داستانی"),
        new Puzzle("شاعر","سراینده شعر"),
        new Puzzle("نوازنده","اجراکننده موسیقی با ساز"),
        new Puzzle("خواننده","اجراکننده آواز"),
        new Puzzle("رهبر","هدایت‌کننده گروه یا ارکستر"),
        new Puzzle("طراح","آفریننده طرح و نقشه"),
        new Puzzle("برنامهنویس","نویسنده دستورهای رایانه"),
        new Puzzle("تعمیرکار","فرد رفع‌کننده خرابی دستگاه"),
        new Puzzle("نجار","سازنده وسایل چوبی"),
        new Puzzle("آهنگر","سازنده ابزار و قطعات فلزی"),
        new Puzzle("بنا","سازنده دیوار و ساختمان"),
        new Puzzle("لولهکش","نصاب و تعمیرکار لوله"),
        new Puzzle("برقکار","متخصص سیم‌کشی و برق"),
        new Puzzle("جوشکار","متصل‌کننده قطعات با جوش"),
        new Puzzle("راننده","هدایت‌کننده وسیله نقلیه"),
        new Puzzle("دریانورد","فعال در سفرهای دریایی"),
        new Puzzle("خلبان","هدایت‌کننده هواپیما"),
        new Puzzle("کشاورز","پرورش‌دهنده محصولات زراعی"),
        new Puzzle("باغبان","نگهدارنده و پرورش‌دهنده گیاهان"),
        new Puzzle("دامدار","پرورش‌دهنده دام"),
        new Puzzle("زنبوردار","پرورش‌دهنده زنبور عسل"),
        new Puzzle("ماهیگیر","صیدکننده ماهی"),
        new Puzzle("آتشنشان","نجات‌دهنده در آتش‌سوزی"),
        new Puzzle("نجاتگر","فرد کمک‌کننده در شرایط خطر"),
        new Puzzle("پستچی","رساننده نامه و مرسوله"),
        new Puzzle("قاضی","داوری‌کننده بر پایه قانون"),
        new Puzzle("وکیل","نماینده حقوقی موکل"),
        new Puzzle("حسابدار","ثبت‌کننده امور مالی"),
        new Puzzle("صندوقدار","مسئول دریافت و پرداخت وجه")
    };

    @Override public void onCreate(Bundle b){super.onCreate(b);
        level=getPreferences(0).getInt("level",0); coins=getPreferences(0).getInt("coins",25);
        try { showGame(); } catch (Throwable e) {
            android.util.Log.e("VajehCharkh", "Startup failed", e);
            TextView error=text("بازی نتوانست صفحه اصلی را باز کند. برنامه را ببند و دوباره اجرا کن.",16,Color.BLACK,true);
            error.setBackgroundColor(Color.WHITE); setContentView(error);
        }
    }
    private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
    private GradientDrawable shape(int color,int radius){
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private TextView text(String s,int size,int color,boolean bold){
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER); t.setIncludeFontPadding(false); t.setLineSpacing(0,1.0f); if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        t.setPadding(dp(8),dp(6),dp(8),dp(6)); return t;
    }
    private LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);return l;}
    private LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.HORIZONTAL);l.setGravity(Gravity.CENTER);return l;}
    private Button button(String s,int bg,int fg){
        Button b=new Button(this);b.setText(s);b.setTextColor(fg);b.setTextSize(17);b.setAllCaps(false);
        b.setTypeface(Typeface.DEFAULT,Typeface.BOLD);b.setGravity(Gravity.CENTER);b.setIncludeFontPadding(false);b.setPadding(dp(4),dp(3),dp(4),dp(3));b.setMinHeight(0);b.setMinimumHeight(0);b.setBackground(shape(bg,dp(18)));return b;
    }
    private void showGame(){
        ScrollView scroll=new ScrollView(this);
        scroll.setFillViewport(false);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(35,28,83),Color.rgb(91,64,160),Color.rgb(238,232,255)}));
        root=column();
        root.setPadding(dp(12),dp(8),dp(12),dp(12));
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setClipChildren(false);
        root.setClipToPadding(false);
        scroll.addView(root,new ScrollView.LayoutParams(-1,-2));
        setContentView(scroll);

        LinearLayout top=row();
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView title=text("واژه‌چرخ",28,Color.WHITE,true);
        title.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        top.addView(title,new LinearLayout.LayoutParams(0,dp(54),1));
        coinText=text("✦  "+coins+" سکه",16,Color.WHITE,true);
        coinText.setBackground(shape(Color.rgb(255,166,55),dp(24)));
        coinText.setPadding(dp(14),dp(8),dp(14),dp(8));
        top.addView(coinText);
        root.addView(top,new LinearLayout.LayoutParams(-1,dp(56)));
        root.addView(text("بچرخون، پیدا کن، برنده شو!",15,Color.WHITE,true),
            new LinearLayout.LayoutParams(-1,dp(40)));

        LinearLayout card=column();
        card.setPadding(dp(12),dp(12),dp(12),dp(12));
        card.setClipChildren(false);
        card.setClipToPadding(false);
        GradientDrawable cardBg=shape(Color.WHITE,dp(26));
        cardBg.setStroke(dp(1),Color.rgb(225,216,255));
        card.setBackground(cardBg);
        card.setElevation(dp(6));

        levelText=text("✦  مرحله  "+(level+1)+"  ✦",20,purple,true);
        card.addView(levelText,new LinearLayout.LayoutParams(-1,dp(44)));
        progressText=text("پیشرفت  "+Math.min(level,puzzles.length)+" از "+puzzles.length,13,Color.GRAY,false);
        card.addView(progressText,new LinearLayout.LayoutParams(-1,dp(30)));

        clueText=text("",20,navy,true);
        clueText.setPadding(dp(12),dp(12),dp(12),dp(12));
        clueText.setMinHeight(dp(72));
        GradientDrawable clueBg=shape(Color.rgb(246,242,255),dp(18));
        clueBg.setStroke(dp(1),Color.rgb(231,222,255));
        clueText.setBackground(clueBg);
        card.addView(clueText,new LinearLayout.LayoutParams(-1,-2));

        TextView answerLabel=text("پاسخ را با انتخاب حروف کامل کن",14,Color.rgb(105,96,132),true);
        card.addView(answerLabel,new LinearLayout.LayoutParams(-1,dp(38)));
        answerRow=column();
        answerRow.setGravity(Gravity.CENTER);
        answerRow.setClipChildren(false);
        answerRow.setClipToPadding(false);
        card.addView(answerRow,new LinearLayout.LayoutParams(-1,-2));

        TextView lettersLabel=text("حروف درهم‌ریخته",14,Color.rgb(105,96,132),true);
        card.addView(lettersLabel,new LinearLayout.LayoutParams(-1,dp(38)));
        lettersGrid=column();
        lettersGrid.setClipChildren(false);
        lettersGrid.setClipToPadding(false);
        card.addView(lettersGrid,new LinearLayout.LayoutParams(-1,-2));

        LinearLayout.LayoutParams cardParams=new LinearLayout.LayoutParams(-1,-2);
        cardParams.topMargin=dp(8);
        root.addView(card,cardParams);

        LinearLayout actions=row();
        actions.setPadding(0,dp(10),0,0);
        Button hint=button("✦  راهنمایی  ·  ۵ سکه",Color.rgb(255,166,55),Color.rgb(55,39,89));
        actions.addView(hint,new LinearLayout.LayoutParams(0,dp(54),1));
        hint.setOnClickListener(v->useHint());
        Button clear=button("↺  پاک کردن",Color.WHITE,navy);
        LinearLayout.LayoutParams clearParams=new LinearLayout.LayoutParams(0,dp(54),1);
        clearParams.setMargins(dp(8),0,0,0);
        actions.addView(clear,clearParams);
        clear.setOnClickListener(v->{selected.clear();renderAnswer();renderLetters();});
        root.addView(actions,new LinearLayout.LayoutParams(-1,dp(66)));
        root.addView(text("● ذخیره خودکار   |   بازی آفلاین",12,Color.WHITE,false),
            new LinearLayout.LayoutParams(-1,dp(34)));
        loadPuzzle();
    }
    private String target(){return puzzles[level%puzzles.length].word;}
    private void loadPuzzle(){
        selected.clear();letters.clear();Puzzle p=puzzles[level%puzzles.length];clueText.setText(p.clue);
        levelText.setText("مرحله "+(level+1));progressText.setText("پیشرفت: "+(level+1)+" از "+puzzles.length);
        for(int i=0;i<p.word.length();i++)letters.add(String.valueOf(p.word.charAt(i)));
        String[] extras={"ا","ر","ن","س","م","ت","ل","ب"};Random random=new Random(level*7919L+17);
        for(int i=0;i<2;i++)letters.add(extras[random.nextInt(extras.length)]);
        Collections.shuffle(letters,random);renderAnswer();renderLetters();
    }
    private void renderAnswer(){
        answerRow.removeAllViews();
        answerRow.setOrientation(LinearLayout.VERTICAL);
        answerRow.setGravity(Gravity.CENTER);
        answerRow.setPadding(0,dp(6),0,dp(6));
        int count=target().length();
        int perRow=6;
        int tileWidth=dp(46), tileHeight=dp(58), gap=dp(5);
        for(int base=0;base<count;base+=perRow){
            LinearLayout answerLine=row();
            answerLine.setGravity(Gravity.CENTER);
            answerRow.addView(answerLine,new LinearLayout.LayoutParams(-1,tileHeight+gap));
            int last=Math.min(count,base+perRow);
            for(int i=base;i<last;i++){
                TextView slot=text(i<selected.size()?letters.get(selected.get(i)):"",23,navy,true);
                slot.setIncludeFontPadding(false);
                slot.setSingleLine(true);
                slot.setGravity(Gravity.CENTER);
                slot.setPadding(0,0,0,0);
                GradientDrawable bg=shape(i<selected.size()?Color.rgb(224,215,255):Color.rgb(248,246,255),dp(9));
                bg.setStroke(dp(2),i<selected.size()?purple:Color.rgb(190,178,220));
                slot.setBackground(bg);
                LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(tileWidth,tileHeight);
                lp.setMargins(gap/2,0,gap/2,0);
                answerLine.addView(slot,lp);
            }
        }
    }
    private void renderLetters(){
        lettersGrid.removeAllViews();
        LinearLayout line=null;
        int inRow=0;
        for(int i=0;i<letters.size();i++){
            final int index=i;
            if(inRow==0){
                line=row();
                lettersGrid.addView(line,new LinearLayout.LayoutParams(-1,dp(72)));
            }
            Button tile=button(letters.get(i),selected.contains(i)?Color.rgb(213,205,232):Color.WHITE,navy);
            tile.setTextSize(27);
            tile.setIncludeFontPadding(false);
            tile.setMinWidth(0);
            tile.setMinimumWidth(0);
            tile.setPadding(dp(2),dp(2),dp(2),dp(2));
            tile.setEnabled(!selected.contains(i));
            tile.setElevation(dp(2));
            tile.setOnClickListener(v->{
                if(selected.size()<target().length()){
                    selected.add(index);
                    renderAnswer();
                    renderLetters();
                    checkAnswer();
                }
            });
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(62),1);
            lp.setMargins(dp(4),dp(4),dp(4),dp(4));
            line.addView(tile,lp);
            inRow++;
            if(inRow==3)inRow=0;
        }
        if(line!=null&&inRow>0){
            while(inRow<3){
                View blank=new View(this);
                LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(62),1);
                lp.setMargins(dp(4),dp(4),dp(4),dp(4));
                line.addView(blank,lp);
                inRow++;
            }
        }
    }
    private void checkAnswer(){
        if(selected.size()!=target().length())return;
        StringBuilder s=new StringBuilder();for(int i:selected)s.append(letters.get(i));
        if(s.toString().equals(target())){
            coins+=3;getPreferences(0).edit().putInt("coins",coins).apply();
            Toast.makeText(this,"آفرین! ۳ سکه جایزه گرفتی",Toast.LENGTH_SHORT).show();
            if(level<puzzles.length-1)level++;else level=puzzles.length-1;
            getPreferences(0).edit().putInt("level",level).apply();showGame();
        }else{
            Toast.makeText(this,"این واژه درست نیست؛ دوباره امتحان کن",Toast.LENGTH_SHORT).show();
            selected.clear();renderAnswer();renderLetters();
        }
    }
    private void useHint(){
        if(coins<5){Toast.makeText(this,"برای راهنمایی حداقل ۵ سکه لازم داری",Toast.LENGTH_SHORT).show();return;}
        int n=target().length();if(selected.size()>=n)return;
        String needed=String.valueOf(target().charAt(selected.size()));
        for(int i=0;i<letters.size();i++)if(!selected.contains(i)&&letters.get(i).equals(needed)){
            selected.add(i);coins-=5;getPreferences(0).edit().putInt("coins",coins).apply();
            coinText.setText("◆ "+coins+" سکه");renderAnswer();renderLetters();checkAnswer();return;
        }
    }
}