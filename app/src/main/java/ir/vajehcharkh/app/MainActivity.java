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
        levelText.setText("مرحله "+(level+1));progressText.setText("پیشرفت: "+Math.min(level,puzzles.length)+" از "+puzzles.length);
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