package com.you45rtgffcfe.financeutility;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private BottomNavigationView bottomNavigationView;
    private ViewPagerAdapter viewPagerAdapter;

    private final String[] titles = new String[]{"Savings", "Profit", "Simple Interest", "Compound Interest", "Budget Splitter", "Currency Counter"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.view_pager);
        tabLayout = findViewById(R.id.tab_layout);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        viewPagerAdapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(viewPagerAdapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> tab.setText(titles[position])).attach();

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_savings) {
                viewPager.setCurrentItem(0);
            } else if (itemId == R.id.nav_profit) {
                viewPager.setCurrentItem(1);
            } else if (itemId == R.id.nav_simple_interest) {
                viewPager.setCurrentItem(2);
            } else if (itemId == R.id.nav_compound_interest) {
                viewPager.setCurrentItem(3);
            } else if (itemId == R.id.nav_budget_splitter) {
                viewPager.setCurrentItem(4);
            } else if (itemId == R.id.nav_currency_counter) {
                viewPager.setCurrentItem(5);
            }
            return true;
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                bottomNavigationView.getMenu().getItem(position).setChecked(true);
                animateBottomNavigationIcon(position);
            }
        });

        // Set a PageTransformer
        viewPager.setPageTransformer(new ZoomOutPageTransformer());
    }

    private void animateBottomNavigationIcon(int position) {
        View iconView = bottomNavigationView.findViewById(bottomNavigationView.getMenu().getItem(position).getItemId());
        if (iconView != null) {
            iconView.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100).withEndAction(() -> {
                iconView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100);
            }).start();
        }
    }

    public class ZoomOutPageTransformer implements ViewPager2.PageTransformer {
        private static final float MIN_SCALE = 0.85f;
        private static final float MIN_ALPHA = 0.5f;

        public void transformPage(View view, float position) {
            int pageWidth = view.getWidth();
            int pageHeight = view.getHeight();

            if (position < -1) { // [-Infinity,-1)
                // This page is way off-screen to the left.
                view.setAlpha(0f);

            } else if (position <= 1) { // [-1,1]
                // Modify the default slide transition to shrink the page as well
                float scaleFactor = Math.max(MIN_SCALE, 1 - Math.abs(position));
                float vertMargin = pageHeight * (1 - scaleFactor) / 2;
                float horzMargin = pageWidth * (1 - scaleFactor) / 2;
                if (position < 0) {
                    view.setTranslationX(horzMargin - vertMargin / 2);
                } else {
                    view.setTranslationX(-horzMargin + vertMargin / 2);
                }

                // Scale the page down (between MIN_SCALE and 1)
                view.setScaleX(scaleFactor);
                view.setScaleY(scaleFactor);

                // Fade the page relative to its size.
                view.setAlpha(MIN_ALPHA +
                        (scaleFactor - MIN_SCALE) /
                                (1 - MIN_SCALE) * (1 - MIN_ALPHA));

            } else { // (1,+Infinity]
                // This page is way off-screen to the right.
                view.setAlpha(0f);
            }
        }
    }
}
