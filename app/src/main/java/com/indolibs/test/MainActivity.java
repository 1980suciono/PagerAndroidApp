package com.indolibs.test;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import android.view.View;
import android.widget.*;
import com.indolibs.test.R;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import com.indolibs.test.ui.account.AccountFragment;
import com.indolibs.test.ui.card.MemberCardFragment;
import com.indolibs.test.ui.feed.FeedListFragment;

public class MainActivity extends AppCompatActivity {
	private static final String[] TAB_TITLES = {"Feed", "Member Card", "Akun"};
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
		
		TabLayout tabLayout  = findViewById(R.id.tabLayout);
        ViewPager2 viewPager = findViewById(R.id.viewPager);
        viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                switch (position) {
                    case 0:
                        return new FeedListFragment();
                    case 1:
                        return new MemberCardFragment();
                    case 2:
                    default:
                        return new AccountFragment();
                }
            }

            @Override
            public int getItemCount() {
                return 3;
            }
        });
		
		new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(TAB_TITLES[position])).attach();
				
    }
	
	 @Override
    protected void onDestroy() {
        super.onDestroy();
       //clear caches or other
    }
}