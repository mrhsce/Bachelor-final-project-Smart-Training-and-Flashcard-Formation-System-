package com.iust.staf.helper.UI.pages;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import com.iust.staf.R;
import com.iust.staf.helper.simple.Helper;
import com.iust.staf.helper.simple.LanguageHelper;
import com.iust.staf.main.view.activitys.AboutActivity;
import com.iust.staf.main.view.activitys.HelpActivity;
import com.iust.staf.main.view.activitys.SettingActivity;
import com.iust.staf.main.controler.adapters.NavDrawerListAdapter;
import com.iust.staf.main.model.items.NavDrawerItem;

import java.util.ArrayList;

public class HomePage extends Page {

    private DrawerLayout mDrawerLayout;
    private ListView mDrawerList;
    private ActionBarDrawerToggle mDrawerToggle;
    private ArrayList<NavDrawerItem> navDrawerItems;
    private NavDrawerListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        mDrawerList = (ListView) findViewById(R.id.list_slidermenu);

        navDrawerItems = new ArrayList<>();
        navDrawerItems.add(new NavDrawerItem(R.string.slide_setting, R.drawable.ic_settings_black_36dp));
        navDrawerItems.add(new NavDrawerItem(R.string.slide_help, R.drawable.ic_help_outline_black_36dp));
        navDrawerItems.add(new NavDrawerItem(R.string.slide_about_us, R.drawable.ic_person_outline_black_36dp));
        navDrawerItems.add(new NavDrawerItem(R.string.slide_share, R.drawable.ic_share_black_36dp));

        adapter = new NavDrawerListAdapter(getApplicationContext(), navDrawerItems);
        mDrawerList.setAdapter(adapter);


        mDrawerToggle = new ActionBarDrawerToggle(this, mDrawerLayout,
                null,
                R.string.app_name,
                R.string.app_name) {
            public void onDrawerClosed(View view) {
                // calling onPrepareOptionsMenu() to show action bar icons
                supportInvalidateOptionsMenu();
            }

            public void onDrawerOpened(View drawerView) {
                // calling onPrepareOptionsMenu() to hide action bar icons
                supportInvalidateOptionsMenu();
            }
        };

        mDrawerLayout.setDrawerListener(mDrawerToggle);
        mDrawerToggle.syncState();

        findViewById(R.id.navigation).setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (mDrawerLayout.isDrawerOpen(LanguageHelper.mGravity)) {
                    mDrawerLayout.closeDrawer(LanguageHelper.mGravity);
                } else {
                    mDrawerLayout.openDrawer(LanguageHelper.mGravity);
                }
            }
        });

        mDrawerList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                switch (navDrawerItems.get(position).icon) {
                    case R.drawable.ic_person_outline_black_36dp:
                        ActionStartAboutUs();
                        break;

                    case R.drawable.ic_share_black_36dp:
                        ActionShareApk();
                        break;

                    case R.drawable.ic_help_outline_black_36dp:
                        ActionStartHelp();
                        break;

                    case R.drawable.ic_settings_black_36dp:
                        ActionStartSetting();
                        break;
                }
            }
        });


    }

    private void ActionShareApk() {
        Helper.ActionShareApk();
    }

    private void ActionStartHelp() {
        Helper.StartIntentActivity(HelpActivity.class);
    }

    private void ActionStartAboutUs() {
        Helper.StartIntentActivity(AboutActivity.class);
    }

    private void ActionStartSetting() {
        Helper.StartIntentActivity(SettingActivity.class);
    }


    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        mDrawerToggle.syncState();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        mDrawerToggle.onConfigurationChanged(newConfig);
    }

}
