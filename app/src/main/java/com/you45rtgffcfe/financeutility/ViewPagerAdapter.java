package com.you45rtgffcfe.financeutility;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new SavingsGoalFragment();
            case 1:
                return new ProfitMarginFragment();
            case 2:
                return new SimpleInterestFragment();
            case 3:
                return new CompoundInterestFragment();
            case 4:
                return new BudgetSplitterFragment();
            case 5:
                return new CurrencyNotesCounterFragment();
            default:
                return new SavingsGoalFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 6;
    }
}
