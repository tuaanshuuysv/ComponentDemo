package com.example.viewcomponentsdemo;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import com.example.viewcomponentsdemo.databinding.ActivityTabFragmentBinding;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;

public class TabFragmentActivity extends AppCompatActivity {

    private ActivityTabFragmentBinding binding;
    private ViewPagerAdapter viewPagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTabFragmentBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        // Add tabs
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("New"));
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Packaging"));
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Shipped"));

        FragmentManager fragmentManager = getSupportFragmentManager();
        viewPagerAdapter = new ViewPagerAdapter(fragmentManager, getLifecycle());
        binding.viewPager2.setAdapter(viewPagerAdapter);

        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                binding.viewPager2.setCurrentItem(tab.getPosition());
            }

            @Override public void onTabUnselected(TabLayout.Tab tab) { }

            @Override public void onTabReselected(TabLayout.Tab tab) { }
        });

        binding.viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if (position < binding.tabLayout.getTabCount()) {
                    binding.tabLayout.selectTab(binding.tabLayout.getTabAt(position));
                }
            }
        });

        binding.fab.setOnClickListener(v -> {
            int index = binding.viewPager2.getCurrentItem();
            Snackbar.make(v, "Click FAB ở tab " + index, Snackbar.LENGTH_SHORT).show();
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menuNewSearch:
                Toast.makeText(this, "Bạn đang chọn Search", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.menuNewGroup:
                Toast.makeText(this, "Bạn đang chọn New group", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.menuNewBroadcast:
                Toast.makeText(this, "Bạn đang chọn New broadcast", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.menuStarred:
                Toast.makeText(this, "Bạn đang chọn Starred", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.menuSetting:
                Toast.makeText(this, "Bạn đang chọn Settings", Toast.LENGTH_SHORT).show();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
