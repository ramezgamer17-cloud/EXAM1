package com.example.par_exam_1;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class ModeActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private Button btnSetMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mode);

        // تفعيل زر السهم العلوي للرجوع (Ancestral / Up Navigation)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        btnSetMode = findViewById(R.id.btnSetMode);

        setupViewPagerAndTabs();
        setupPopupMenu();
        setupCustomBackStackBehavior();
    }

    // ربط الـ ViewPager2 مع التبويبات الثلاثة وسماحية السحب (Swipeable)
    private void setupViewPagerAndTabs() {
        viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                // نمرر اسم التبويب للفراغمنت ليعرضه بالداخل
                switch (position) {
                    case 0: return new Fragment1();
                    case 1: return new Fragment2();
                    default: return new Fragment3();
                }
            }

            @Override
            public int getItemCount() {
                return 3; // 3 تبويبات مطلوبة
            }
        });

        // ربط الـ TabLayout مع الـ ViewPager2 وتسمية التبويبات
        new TabLayoutMediator(tabLayout, viewPager, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                switch (position) {
                    case 0: tab.setText("First"); break;
                    case 1: tab.setText("Second"); break;
                    case 2: tab.setText("Third"); break;
                }
            }
        }).attach();
    }

    // إعداد الـ PopupMenu لتغيير المود (Light, Night, System)
    private void setupPopupMenu() {
        btnSetMode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popup = new PopupMenu(ModeActivity.this, v);
                popup.getMenu().add("Light");
                popup.getMenu().add("Night");
                popup.getMenu().add("System mode");

                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch (item.getTitle().toString()) {
                            case "Light":
                                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                                break;
                            case "Night":
                                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                                break;
                            case "System mode":
                                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                                break;
                        }
                        return true;
                    }
                });
                popup.show();
            }
        });
    }

    // إدارة سلوك زر الرجوع المخصص للـ Tabs حسب شروط السؤال
    private void setupCustomBackStackBehavior() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // إذا كان المستخدم في التبويب الثاني (1) أو الثالث (2)
                if (viewPager.getCurrentItem() > 0) {
                    viewPager.setCurrentItem(0); // يرجع للتبويب الأول
                } else {
                    // إذا كان في التبويب الأول، نغلق الكولباك الحالي ليعود بشكل طبيعي للـ MainActivity
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    // التعامل مع ضغطة زر السهم العلوي (Up Button) ليعود مباشرة إلى MainActivity
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // ينهي النشاط الحالي ليعود تلقائياً للنشاط الأب (MainActivity)
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}