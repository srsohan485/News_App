package com.sr_sohan.my;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ListView myListView;
    ArrayList<HashMap<String,String>> arrayList=new ArrayList<>();
    HashMap<String,String>hashMap=new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        myListView=findViewById(R.id.myListView);
        creatTable();
        Myadapter myAdapter=new Myadapter();
        myListView.setAdapter(myAdapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private class Myadapter extends BaseAdapter {

        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup ViewGroup) {
            LayoutInflater layoutInflater= (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View myView =layoutInflater.inflate(R.layout.item,ViewGroup,false);

            ImageView ItemCover=myView.findViewById(R.id.ItemCover);
            TextView tvCat=myView.findViewById(R.id.tvCat);
            TextView ItemTitle=myView.findViewById(R.id.ItemTitle);
            TextView ItemDes=myView.findViewById(R.id.ItemDes);
            LinearLayout LayItem=myView.findViewById(R.id.LayItem);

            HashMap<String,String>hashMap=arrayList.get(position);
            String Cat=hashMap.get("Cat");
            String Image=hashMap.get("Image");
            String Title=hashMap.get("ItemTitle");
            String Des=hashMap.get("ItemDes");

            Picasso.get().load(Image)
                    .placeholder(R.drawable.sohan_image)
                    .resize(200, 200)   // এখানে positive width & height
                    .centerCrop()
                    .into(ItemCover);

            tvCat.setText(Cat);
            ItemTitle.setText(Title);
            ItemDes.setText(Des);

            Random rnd = new Random();
            int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
            tvCat.setBackgroundColor(color);

            LayItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    NewsDetailes.TITLE=Title;
                    NewsDetailes.DESCRIPTION=Des;
                    Bitmap bitmap=((BitmapDrawable)ItemCover.getDrawable()).getBitmap();
                    NewsDetailes.MY_BITMAP=bitmap;

                    Intent intent=new Intent(MainActivity.this,NewsDetailes.class);
                    startActivity(intent);

                }
            });

            return myView;
        }
    }



































    private void creatTable(){

        hashMap=new HashMap<>();
        hashMap.put("Cat","Tach");
        hashMap.put("Image","https://www.reuters.com/resizer/v2/GB4WBQFPL5L6NIRZKAIKRRJ5R4.jpg?auth=94c1e6472384126d13519782a5019e58b7de8880dce745f522cb18fcddccc6b5&width=720&quality=80");
        hashMap.put("ItemTitle","Foxconn and SoftBank to make data centre equipment in Ohio for Stargate project");
        hashMap.put("ItemDes","Foxconn said earlier this month it had struck a deal to sell the factory and its machinery for $375 million, without naming the buyer.\n" +
                "Stargate is a joint venture between SoftBank, ChatGPT's creator OpenAI and Oracle (ORCL.N)\n" +
                ", opens new tab. The project was announced by U.S. President Donald Trump in January, who said that the companies would invest up to $500 billion.\n" +
                "SoftBank did not immediately respond to a request for comment.\n" +
                "SoftBank and Foxconn started preparatory work for the project more than half a year ago, Young added.\n" +
                "\"We understand that for this project, the first priorities are power, venue, and timing — it cannot be delayed for too long. Taking all these factors into account, we believe Ohio is a very suitable location, and SoftBank shares this view,\" he said.");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("Cat","Game");
        hashMap.put("Image","https://ichef.bbci.co.uk/ace/standard/976/cpsprodpb/310f/live/e38c08e0-7c3d-11f0-82b7-b3be03606fb7.jpg.webp");
        hashMap.put("ItemTitle","'Individuals must sacrifice ego' - Real Madrid's new era");
        hashMap.put("ItemDes","For Real Madrid, the real start of this new era came with a painful defeat.\n" +
                "\n" +
                "The 4–0 thrashing by Paris St-Germain in the Club World Cup semi-finals has reset the counter to zero. Manager Xabi Alonso insisted that was the end of last season. From here, everything is judged on how quickly the team improves, and how urgently it adapts to its new coach's ideas.\n" +
                "\n" +
                "Seven years after he began coaching pre-teens, Alonso takes charge at the Santiago Bernabeu. The Basque, who played under managers as different as Javier Clemente, Pep Guardiola, Jose Mourinho and Carlo Ancelotti, has absorbed lessons from every school of thought.\n" +
                "\n" +
                "His career plan was carefully drawn. If things went wrong at Bayer Leverkusen, he would return to Real Sociedad's first team. If not, then Bayern Munich, Liverpool - a job he still dreams of - or Real Madrid. Now he arrives at the Bernabeu with the chance of a lifetime.\n" +
                "\n" +
                "Those who worked with him say that when Alonso speaks, you listen: \"He makes you see the game more clearly, as if it slows down.\"\n" +
                "\n" +
                "Tactically, the Club World Cup offered a preview. Last week's 4-0 friendly win against Tirol in Austria confirmed it: Madrid will play a more positional game, in line with modern trends, where individuals must sacrifice ego for the collective.\n" +
                "\n" +
                "The high press is designed not only to win the ball back but also to shield Vinicius Jr and Mbappe from constant defensive duties. But here lies the big question: for a club that has always glorified individual talent," +
                " will the stars accept that the team comes first? And if they don't, will Alonso dare to bench them?");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("Cat","cricket");
        hashMap.put("Image","https://www.cricbuzz.com/a/img/v1/595x396/i1/c739789/jaker-emphasized-that-wood-isn.jpg");
        hashMap.put("ItemTitle","Julian Wood focused on individual skills rather than overhaul, says Jaker Ali ");
        hashMap.put("ItemDes","\n" +
                "\n" +
                "Bangladesh batter Jaker Ali said on Monday that newly appointed power-hitting coach Julian Wood is focusing on individual batting patterns rather than pushing anyone to make drastic changes.\n" +
                "\n" +
                "Wood has become the talk of the town since introducing new equipment - the Pro Velocity Bat - for his power-hitting drills. While the approach has been unique, many felt it might not suit Bangladeshi batters, considering the drill follows baseball-style hitting rather than the golf-swing method traditionally used by local players.\n" +
                "\n" +
                "\"Everyone's swing is different. Some people swing like baseball players, others like golfers. It depends on who chooses what,\" Jaker told reporters on Monday. \"After coming here, he said, 'I want to bring changes within your basics. I don't want to add anything drastically different.' So he's been working according to individual patterns.\"\n" +
                "\n" +
                "Jaker emphasized that Wood isn't trying to transform all players into power hitters overnight. \"He hasn't told anyone to become power hitters. He works with players so they can clear an additional four, five, or six meters to hit sixes instead of getting dismissed. You get nothing when you're out, but you get another chance to score big if you hit a six,\" he explained.\n" +
                "\n" +
                "The wicket-keeper batter noted that Wood is essentially working on enhancing existing skills. \"Julian has been working on improving our power-hitting abilities-helping those who are genetically gifted to do better, and enabling others to clear an extra two or three meters.\"\n" +
                "\n" +
                "While acknowledging it's premature to assess concrete improvements, Jaker expressed optimism about the new methods. \"The changes can't be measured easily without actual matches. Since training has only been going on for two or three days, we've mostly worked on skills. There will be something different in the Sylhet nets as well, so it wouldn't be right to comment on improvements this early. It will take more time, but we're trying to execute our assigned work properly. The swings and different drills will eventually show results,\" he said, adding that the team is genuinely enjoying the new training regimen.\n" +
                "\n" +
                "\"There's a satisfying feeling when you hear the sound from the bat, but it requires significant force and effort. If we work continuously, it will eventually pay off,\" Jaker noted.\n" +
                "\n" +
                "As a multi-format player, Jaker identified fitness as his primary challenge. \"I think fitness is the biggest challenge for playing in all three formats currently. While skill is more mental, it's very difficult to compete in all formats without proper physical fitness. I focus primarily on physical fitness because if I remain physically fit, I'll be able to perform in all formats,\" he said.\n" +
                "\n" +
                "Regarding his batting position, Jaker demonstrated flexibility that has made him valuable to the team. \"I'll bat wherever the team prefers. I have no problems with that,\" he stated.\n" +
                "\n" +
                "Rather than setting personal statistical targets, Jaker prefers adapting his approach based on match situations. \"I normally don't set personal goals. In T20Is, my batting role changes frequently-sometimes I have to go in earlier, sometimes later. Setting fixed goals is very difficult for me. My objectives are determined by match situations. If I'm batting at number five, I need to score big. If I'm at six or seven, I need to score quickly. It's not possible to set goals beyond that framework,\" he explained.\n" +
                "\n" +
                "However, Jaker made clear his collective ambition for the upcoming Asia Cup T20 tournament in the UAE this September. \"Inshallah, this time we're heading into the Asia Cup aiming to become champions. Speaking personally, I'm going there to win the title,\" Jaker declared at the Sher-e-Bangla National Cricket Stadium in Mirpur.\n" +
                "\n" +
                "He emphasized that this championship mindset permeates the entire squad. \"Everyone in the dressing room shares that mentality. Given the positive environment in the team right now and the hard work everyone is putting in, we truly believe we can win the championship.\"\n" +
                "\n" +
                "Bangladesh will travel to Sylhet on August 20 to complete a week-long skills training" +
                " camp ahead of their three-match T20I series against the Netherlands.\n");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("Cat","Music");
        hashMap.put("Image","https://assets.teenvogue.com/photos/68a4528dd264c3708e3e1c5c/16:9/w_1600,c_limit/GettyImages-2170708491.jpg");
        hashMap.put("ItemTitle","2025 VMAs Performers: Sabrina Carpenter, sombr, Alex Warren, and More");
        hashMap.put("ItemDes","This year's MTV Video Music Awards are just around the corner, which means it's time to get to know the 2025 VMAs performers officially. Each year, celebs from all around the world congregate at the celebration to give us not only some of the most memorable red carpet looks of all time (Lady Gaga's meat dress, anyone?) but also some of the most unforgettable performances, and this year would be no different.\n" +
                "\n" +
                "Last year, we saw Chappell Roan dressed as Joan of Arc setting a castle on fire, Sabrina Carpenter making out with an alien, and Video Vanguard Award recipient Katy Perry flying across the stage while belting hits like “Dark Horse,\" “ET,” “I Kissed A Girl,” and more. This year, another slew of performers is hoping to leave a lasting impression, taking to the 2025 VMAs stage on September 7.\n" +
                "Related: MTV VMAs 2025 Nominations: See Every Category and Nominee Here\n" +
                "\n" +
                "MTV announced the first round of 2025 VMAs performers on August 18, and plenty of familiar faces will be gracing the stage, including nominees Sabrina Carpenter, Alex Warren, sombr, and more. This year's ceremony will also feature Latin superstar aplenty, with legend Ricky Martin and reggaeton staple J Balvin also tapped as performers. Hip-hop icon Busta Rhymes will also take to the stage as a" +
                " recipient of the MTV VMA Rock the Bells Visionary Award.");
        arrayList.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("Cat","Movies");
        hashMap.put("Image","https://www.koimoi.com/wp-content/new-galleries/2025/08/superman-worldwide-box-office-just-2m-away-from-surpassing-mission-impossible-8-edging-closer-to-2025s-top-5-grossers.jpg");
        hashMap.put("ItemTitle","Superman Worldwide Box Office: Inches Away From Surpassing Mission: Impossible – The Final Reckoning, Edging Closer To 2025’s Top 5 Grossers");
        hashMap.put("ItemDes","Superman will be crossing a major milestone this week or at the beginning of its 7th weekend. However, it will undoubtedly surpass the worldwide haul of Mission: Impossible – The Final Reckoning, aka Mission Impossible 8. It is inches away from surpassing the Tom Cruise-starrer and moves closer" +
                " to entering this year’s top 5 grossers. Keep scrolling for the deets.");
        arrayList.add(hashMap);





    }
}