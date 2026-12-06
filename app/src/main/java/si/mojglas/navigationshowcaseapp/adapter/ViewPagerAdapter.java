package si.mojglas.navigationshowcaseapp.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import si.mojglas.navigationshowcaseapp.fragments.ComponentsFragment;
import si.mojglas.navigationshowcaseapp.fragments.LanguagesFragment;
import si.mojglas.navigationshowcaseapp.fragments.SystemsFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        switch (position) {

            case 0:
                return new ComponentsFragment();

            case 1:
                return new LanguagesFragment();

            case 2:
                return new SystemsFragment();

            default:
                return new ComponentsFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
