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
        scroll.setFillViewport(false);
        scroll.setVerticalScrollBarEnabled(false);
        GradientDrawable backdrop=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{Color.rgb(35,28,83),Color.rgb(91,64,160),Color.rgb(238,232,255)});
        scroll.setBackground(backdrop);

        root=column();
        root.setPadding(12,10,12,14);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setClipChildren(false);
        root.setClipToPadding(false);
        scroll.addView(root,new ScrollView.LayoutParams(-1,-2));
        setContentView(scroll);

        LinearLayout top=row();
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView title=text("واژه‌چرخ",29,Color.WHITE,true);
        title.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        title.setPadding(8,4,8,4);
        top.addView(title,new LinearLayout.LayoutParams(0,58,1));
        coinText=text("✦  "+coins+" سکه",16,Color.WHITE,true);
        coinText.setBackground(shape(Color.rgb(255,166,55),26));
        coinText.setPadding(14,8,14,8);
        top.addView(coinText);
        root.addView(top,new LinearLayout.LayoutParams(-1,60));

        TextView subtitle=text("بچرخون، پیدا کن، برنده شو!",15,Color.WHITE,true);
        subtitle.setPadding(4,2,4,8);
        root.addView(subtitle,new LinearLayout.LayoutParams(-1,42));

        LinearLayout card=column();
        card.setPadding(12,14,12,14);
        card.setClipChildren(false);
        card.setClipToPadding(false);
        GradientDrawable cardBg=shape(Color.WHITE,28);
        cardBg.setStroke(2,Color.rgb(225,216,255));
        card.setBackground(cardBg);
        card.setElevation(10);

        levelText=text("✦  مرحله  "+(level+1)+"  ✦",21,purple,true);
        card.addView(levelText,new LinearLayout.LayoutParams(-1,52));
        progressText=text("پیشرفت  "+Math.min(level,puzzles.length)+" از "+puzzles.length,13,Color.GRAY,false);
        card.addView(progressText,new LinearLayout.LayoutParams(-1,34));

        clueText=text("",21,navy,true);
        clueText.setPadding(12,12,12,12);
        clueText.setMinHeight((int)(76*getResources().getDisplayMetrics().density));
        clueText.setBackground(shape(Color.rgb(246,242,255),20));
        GradientDrawable clueBg=shape(Color.rgb(246,242,255),20);
        clueBg.setStroke(1,Color.rgb(231,222,255));
        clueText.setBackground(clueBg);
        LinearLayout.LayoutParams clueParams=new LinearLayout.LayoutParams(-1,-2);
        clueParams.setMargins(0,6,0,8);
        card.addView(clueText,clueParams);

        TextView answerLabel=text("پاسخ را با انتخاب حروف کامل کن",14,Color.rgb(105,96,132),true);
        card.addView(answerLabel,new LinearLayout.LayoutParams(-1,38));
        answerRow=column();
        answerRow.setGravity(Gravity.CENTER);
        answerRow.setClipChildren(false);
        answerRow.setClipToPadding(false);
        card.addView(answerRow,new LinearLayout.LayoutParams(-1,-2));

        TextView lettersLabel=text("حروف درهم‌ریخته",14,Color.rgb(105,96,132),true);
        LinearLayout.LayoutParams labelParams=new LinearLayout.LayoutParams(-1,40);
        labelParams.topMargin=4;
        card.addView(lettersLabel,labelParams);

        lettersGrid=column();
        lettersGrid.setPadding(0,4,0,4);
        lettersGrid.setClipChildren(false);
        lettersGrid.setClipToPadding(false);
        card.addView(lettersGrid,new LinearLayout.LayoutParams(-1,-2));

        LinearLayout.LayoutParams cardParams=new LinearLayout.LayoutParams(-1,-2);
        cardParams.topMargin=8;
        root.addView(card,cardParams);

        LinearLayout actions=row();
        actions.setPadding(0,12,0,0);
        Button hint=button("✦  راهنمایی  ·  ۵ سکه",Color.rgb(255,166,55),Color.rgb(55,39,89));
        actions.addView(hint,new LinearLayout.LayoutParams(0,58,1));
        hint.setOnClickListener(v->useHint());
        Button clear=button("↺  پاک کردن",Color.WHITE,navy);
        LinearLayout.LayoutParams clearParams=new LinearLayout.LayoutParams(0,58,1);
        clearParams.setMargins(8,0,0,0);
        actions.addView(clear,clearParams);
        clear.setOnClickListener(v->{selected.clear();renderAnswer();renderLetters();});
        root.addView(actions,new LinearLayout.LayoutParams(-1,72));

        TextView footer=text("● ذخیره خودکار   |   بازی آفلاین",12,Color.WHITE,false);
        footer.setPadding(4,6,4,6);
        root.addView(footer,new LinearLayout.LayoutParams(-1,36));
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
        answerRow.setPadding(2,10,2,10);
        answerRow.setClipChildren(false);
        answerRow.setClipToPadding(false);

        int count=target().length();
        int perRow=6;
        int tileWidth=(int)(44*getResources().getDisplayMetrics().density);
        int tileHeight=(int)(58*getResources().getDisplayMetrics().density);
        int gap=(int)(4*getResources().getDisplayMetrics().density);

        for(int base=0;base<count;base+=perRow){
            LinearLayout answerLine=row();
            answerLine.setGravity(Gravity.CENTER);
            answerLine.setClipChildren(false);
            answerLine.setClipToPadding(false);
            LinearLayout.LayoutParams rowParams=new LinearLayout.LayoutParams(-1,tileHeight+gap*2);
            answerRow.addView(answerLine,rowParams);

            int last=Math.min(count,base+perRow);
            for(int i=base;i<last;i++){
                TextView slot=text(i<selected.size()?letters.get(selected.get(i)):"",22,navy,true);
                slot.setIncludeFontPadding(false);
                slot.setMaxLines(1);
                slot.setSingleLine(true);
                slot.setGravity(Gravity.CENTER);
                slot.setPadding(0,0,0,0);
                GradientDrawable slotBg=shape(i<selected.size()?Color.rgb(224,215,255):Color.rgb(248,246,255),10);
                slotBg.setStroke((int)(2*getResources().getDisplayMetrics().density),
                    i<selected.size()?purple:Color.rgb(190,178,220));
                slot.setBackground(slotBg);
                LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(tileWidth,tileHeight);
                lp.setMargins(gap/2,gap/2,gap/2,gap/2);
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
                line.setClipChildren(false);
                line.setClipToPadding(false);
                lettersGrid.addView(line,new LinearLayout.LayoutParams(-1,94));
            }
            Button b=button(letters.get(i),selected.contains(i)?Color.rgb(213,205,232):Color.WHITE,navy);
            b.setTextSize(29);
            b.setIncludeFontPadding(true);
            b.setMinWidth(0);
            b.setMinimumWidth(0);
            b.setPadding(2,2,2,2);
            b.setEnabled(!selected.contains(i));
            b.setElevation(4);
            b.setOnClickListener(v->{
                if(selected.size()<target().length()){
                    selected.add(index);
                    renderAnswer();
                    renderLetters();
                    checkAnswer();
                }
            });
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,80,1);
            lp.setMargins(6,5,6,5);
            line.addView(b,lp);
            inRow++;
            if(inRow==3) inRow=0;
        }
        // Keep the last row's tiles the same width as all other rows.
        if(line!=null && inRow>0){
            while(inRow<3){
                View empty=new View(this);
                LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,80,1);
                lp.setMargins(6,5,6,5);
                line.addView(empty,lp);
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