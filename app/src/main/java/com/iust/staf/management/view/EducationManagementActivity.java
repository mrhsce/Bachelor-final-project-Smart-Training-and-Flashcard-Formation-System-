package com.iust.staf.management.view;

import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.view.ViewPager;

import com.iust.staf.R;
import com.iust.staf.helper.UI.GUI;
import com.iust.staf.helper.UI.pages.SimplePage;
import com.iust.staf.helper.UI.widgets.MyTabLayout;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.management.controller.ManagementPageAdapter;

public class EducationManagementActivity extends SimplePage {

    // ***************************************** variables *****************************************

    MyTabLayout tabLayout;
    ViewPager viewPager;
    ManagementPageAdapter adapter;


    // ****************************************** Override *****************************************

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_edu_managment);
        super.onCreate(savedInstanceState);
        setToolbarTitle(R.string.edu_managment);

        initGui();

    }

    // ************************************* Gui functions *****************************************

    private void initGui() {
        tabLayout = (MyTabLayout) findViewById(R.id.tab_layout);
        viewPager = (ViewPager) findViewById(R.id.pager);

        setupTabLayout();
        setupViewPager();
    }

    private void setupViewPager() {
        adapter = new ManagementPageAdapter
                (getSupportFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(adapter);
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
//        if (LanguageHelper.isRTL())
//            viewPager.setCurrentItem(fields.size() - 1);
//        else
        viewPager.setCurrentItem(0);

    }

    private void setupTabLayout() {
        tabLayout.initFonts(GUI.iranSharp);
        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

        for (String fieldName : DbQueryHelper.getAllFieldsNames()) {
            tabLayout.addTab(tabLayout.newTab().setText(fieldName));
        }

    }

    // ******************************************** End ********************************************
}