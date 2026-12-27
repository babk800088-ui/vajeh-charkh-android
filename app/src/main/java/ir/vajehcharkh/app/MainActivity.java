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
    private final int navy=Color.rgb(26,39,68), purple=Color.rgb(105,78,190), pale=Color.rgb(244,242,252);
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
        new Puzzle("باران","آبی که از ابرها می‌بارد"), new Puzzle("پنجره","برای دیدن بیرون و ورود نور"),
        new Puzzle("کتاب","چیزی که می‌خوانیم"), new Puzzle("مدرسه","محل درس خواندن دانش‌آموزان"),
        new Puzzle("پرنده","جانوری که معمولاً پرواز می‌کند"), new Puzzle("درخت","گیاهی با تنه و شاخه"),
        new Puzzle("دریا","پهنه بزرگ آب شور"), new Puzzle("آسمان","بالای سر ما در روز و شب"),
        new Puzzle("دوچرخه","وسیله نقلیه دوچرخ با رکاب"), new Puzzle("آینه","تصویر ما را نشان می‌دهد"),
        new Puzzle("خورشید","ستاره روشن منظومه شمسی"), new Puzzle("بهار","فصل شکوفه‌ها"),
        new Puzzle("زمستان","فصل سرد سال"), new Puzzle("کوهستان","سرزمین بلند و سنگی"),
        new Puzzle("چراغ","برای روشنایی استفاده می‌شود"), new Puzzle("دستکش","برای گرم نگه داشتن دست"),
        new Puzzle("فرش","روی زمین پهن می‌شود"), new Puzzle("گلدان","جای نگهداری گل"),
        new Puzzle("قایق","وسیله‌ای برای حرکت روی آب"), new Puzzle("ستاره","در آسمان شب می‌درخشد"),
        new Puzzle("یخچال","خوراکی‌ها را سرد نگه می‌دارد"), new Puzzle("مداد","با آن می‌نویسیم"),
        new Puzzle("باغچه","جایی برای کاشت گل و گیاه"), new Puzzle("مسافر","کسی که به سفر می‌رود"),
        new Puzzle("آشپز","غذا آماده می‌کند"), new Puzzle("کتابخانه","محل نگهداری و امانت کتاب"),
        new Puzzle("دماسنج","برای اندازه‌گیری دما"), new Puzzle("کفش","برای پوشیدن در پا"),
        new Puzzle("مهربانی","رفتار همراه با محبت")
    };

    @Override public void onCreate(Bundle b){super.onCreate(b);
        level=getPreferences(0).getInt("level",0); coins=getPreferences(0).getInt("coins",25);
        try { showGame(); } catch (Throwable e) {
            android.util.Log.e("VajehCharkh", "Startup failed", e);
            TextView error=text("بازی نتوانست صفحه اصلی را باز کند. برنامه را ببند و دوباره اجرا کن.",16,Color.BLACK,true);
            error.setBackgroundColor(Color.WHITE); setContentView(error);
        }
    }
    private GradientDrawable shape(int color,int radius){
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private TextView text(String s,int size,int color,boolean bold){
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER); t.setIncludeFontPadding(true); t.setLineSpacing(3,1.0f); if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        t.setPadding(8,8,8,8); return t;
    }
    private LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);return l;}
    private LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.HORIZONTAL);l.setGravity(Gravity.CENTER);return l;}
    private Button button(String s,int bg,int fg){
        Button b=new Button(this);b.setText(s);b.setTextColor(fg);b.setTextSize(17);b.setAllCaps(false);
        b.setTypeface(Typeface.DEFAULT,Typeface.BOLD);b.setGravity(Gravity.CENTER);b.setIncludeFontPadding(true);b.setPadding(4,2,4,2);b.setMinHeight(0);b.setMinimumHeight(0);b.setBackground(shape(bg,22));return b;
    }
    private void showGame(){
        ScrollView scroll=new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.rgb(241,239,250));
        root=column(); root.setPadding(18,12,18,16); root.setGravity(Gravity.CENTER_HORIZONTAL);
        scroll.addView(root,new ScrollView.LayoutParams(-1,-1)); setContentView(scroll);

        LinearLayout top=row(); top.setGravity(Gravity.CENTER_VERTICAL);
        TextView title=text("واژه‌چرخ",30,navy,true); title.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        top.addView(title,new LinearLayout.LayoutParams(0,68,1));
        coinText=text("◆  "+coins+" سکه",17,Color.WHITE,true); coinText.setBackground(shape(purple,24)); coinText.setPadding(18,10,18,10);
        top.addView(coinText); root.addView(top,new LinearLayout.LayoutParams(-1,72));
        root.addView(text("بچرخون، پیدا کن، برنده شو!",16,Color.rgb(91,83,125),true),new LinearLayout.LayoutParams(-1,42));

        View upperSpace=new View(this); root.addView(upperSpace,new LinearLayout.LayoutParams(1,0,1));
        LinearLayout card=column(); card.setPadding(18,20,18,20); card.setBackground(shape(Color.WHITE,30)); card.setElevation(8);
        levelText=text("مرحله  "+(level+1),21,purple,true); card.addView(levelText,new LinearLayout.LayoutParams(-1,48));
        progressText=text("پیشرفت  "+Math.min(level,puzzles.length)+" از "+puzzles.length,14,Color.GRAY,false); card.addView(progressText,new LinearLayout.LayoutParams(-1,34));
        clueText=text("",22,navy,true); clueText.setPadding(12,20,12,20); clueText.setBackground(shape(Color.rgb(247,245,253),22));
        card.addView(clueText,new LinearLayout.LayoutParams(-1,126));
        LinearLayout.LayoutParams alp=new LinearLayout.LayoutParams(-1,42); alp.topMargin=12;
        card.addView(text("پاسخ را با انتخاب حروف کامل کن",15,Color.rgb(105,96,132),true),alp);
        answerRow=row(); answerRow.setPadding(0,8,0,12); card.addView(answerRow,new LinearLayout.LayoutParams(-1,78));
        LinearLayout.LayoutParams llp=new LinearLayout.LayoutParams(-1,42); llp.topMargin=4;
        card.addView(text("حروف درهم‌ریخته",15,Color.rgb(105,96,132),true),llp);
        lettersGrid=column(); lettersGrid.setPadding(0,4,0,0); card.addView(lettersGrid,new LinearLayout.LayoutParams(-1,-2));
        root.addView(card,new LinearLayout.LayoutParams(-1,-2));
        View lowerSpace=new View(this); root.addView(lowerSpace,new LinearLayout.LayoutParams(1,0,1));

        LinearLayout actions=row(); actions.setPadding(0,12,0,0);
        Button hint=button("راهنمایی  ·  ۵ سکه",purple,Color.WHITE); actions.addView(hint,new LinearLayout.LayoutParams(0,64,1)); hint.setOnClickListener(v->useHint());
        Button clear=button("پاک کردن",Color.rgb(226,221,243),navy); LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(0,64,1); cp.setMargins(10,0,0,0);
        actions.addView(clear,cp); clear.setOnClickListener(v->{selected.clear();renderAnswer();renderLetters();});
        root.addView(actions,new LinearLayout.LayoutParams(-1,76));
        root.addView(text("ذخیره خودکار  •  قابل بازی بدون اینترنت",12,Color.GRAY,false),new LinearLayout.LayoutParams(-1,34));
        loadPuzzle();
    }
    private String target(){return puzzles[level%puzzles.length].word;}
    private void loadPuzzle(){
        selected.clear();letters.clear();Puzzle p=puzzles[level%puzzles.length];clueText.setText(p.clue);
        levelText.setText("مرحله "+(level+1));progressText.setText("پیشرفت: "+Math.min(level,puzzles.length)+" از "+puzzles.length);
        for(int i=0;i<p.word.length();i++)letters.add(String.valueOf(p.word.charAt(i)));
        String[] extras={"ا","ر","ن","س","م","ت","ل","ب"};Random random=new Random(level*7919L+17);
        for(int i=0;i<2;i++)letters.add(extras[random.nextInt(extras.length)]);
        Collections.shuffle(letters,random);renderAnswer();renderLetters();
    }
    private void renderAnswer(){
        answerRow.removeAllViews();int count=target().length();
        for(int i=0;i<count;i++){
            TextView slot=text(i<selected.size()?letters.get(selected.get(i)):"·",22,navy,true);
            slot.setBackground(shape(i<selected.size()?Color.rgb(235,231,250):pale,13));
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,62,1);lp.setMargins(3,0,3,0);answerRow.addView(slot,lp);
        }
    }
    private void renderLetters(){
        lettersGrid.removeAllViews(); LinearLayout line=null;
        for(int i=0;i<letters.size();i++){
            final int index=i;
            if(i%3==0){line=row();lettersGrid.addView(line,new LinearLayout.LayoutParams(-1,82));}
            Button b=button(letters.get(i),selected.contains(i)?Color.rgb(215,211,228):Color.rgb(235,231,250),navy);
            b.setTextSize(25); b.setEnabled(!selected.contains(i)); b.setElevation(3);
            b.setOnClickListener(v->{if(selected.size()<target().length()){selected.add(index);renderAnswer();renderLetters();checkAnswer();}});
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,72,1); lp.setMargins(6,4,6,4); line.addView(b,lp);
        }
    }
    private void checkAnswer(){
        if(selected.size()!=target().length())return;
        StringBuilder s=new StringBuilder();for(int i:selected)s.append(letters.get(i));
        if(s.toString().equals(target())){
            coins+=3;getPreferences(0).edit().putInt("coins",coins).apply();
            Toast.makeText(this,"آفرین! ۳ سکه جایزه گرفتی",Toast.LENGTH_SHORT).show();
            if(level<puzzles.length-1)level++;else level=0;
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