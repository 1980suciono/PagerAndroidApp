package com.indolibs.test.ui.card;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.indolibs.test.R;
import com.indolibs.test.model.MemberCard;
import com.indolibs.test.viewmodel.AccountViewModel;

public class MemberCardFragment extends Fragment {
    private AccountViewModel accountViewModel;

    private View layoutEmptyCardState;
    private View cardContainer;
    private View cardFrontLayout;
    private View cardBackLayout;

    private TextView tvFrontTier;
    private TextView tvFrontName;
    private TextView tvFrontMemberId;
    private TextView tvBackQrCode;
    private TextView tvBackMemberInfo;

    @Nullable
    private Boolean renderedSide = null;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_member_card, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        renderedSide = null;

        layoutEmptyCardState = view.findViewById(R.id.layoutEmptyCardState);
        cardContainer = view.findViewById(R.id.cardContainer);
        cardFrontLayout = view.findViewById(R.id.cardFrontLayout);
        cardBackLayout = view.findViewById(R.id.cardBackLayout);

        tvFrontTier = view.findViewById(R.id.tvFrontTier);
        tvFrontName = view.findViewById(R.id.tvFrontName);
        tvFrontMemberId = view.findViewById(R.id.tvFrontMemberId);
        tvBackQrCode = view.findViewById(R.id.tvBackQrCode);
        tvBackMemberInfo = view.findViewById(R.id.tvBackMemberInfo);

        accountViewModel = new ViewModelProvider(requireActivity()).get(AccountViewModel.class);

        GestureDetector detector = new GestureDetector(requireContext(),
                new GestureDetector.SimpleOnGestureListener() {
                    private static final int SWIPE_THRESHOLD = 80;
                    private static final int SWIPE_VELOCITY = 80;

                    @Override
                    public boolean onFling(MotionEvent e1, MotionEvent e2, float vx, float vy) {
                        if (e1 == null || e2 == null || accountViewModel.getMemberCard().getValue() == null) {
                            return false;
                        }
                        float diffX = e2.getX() - e1.getX();
                        float diffY = e2.getY() - e1.getY();
                        if (Math.abs(diffX) > Math.abs(diffY)
                                && Math.abs(diffX) > SWIPE_THRESHOLD
                                && Math.abs(vx) > SWIPE_VELOCITY) {
                            if (diffX < 0) {
                                accountViewModel.flipToBack();
                            } else {
                                accountViewModel.flipToFront();
                            }
                            return true;
                        }
                        return false;
                    }
                });

        cardContainer.setOnTouchListener((v, event) -> {
            ViewPager2 parentPager = requireActivity().findViewById(R.id.viewPager);
            int action = event.getActionMasked();
            if (action == MotionEvent.ACTION_DOWN && parentPager != null) {
                parentPager.setUserInputEnabled(false);
            } else if ((action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL)
                    && parentPager != null) {
                parentPager.setUserInputEnabled(true);
            }

            detector.onTouchEvent(event);
            if (action == MotionEvent.ACTION_UP) {
                v.performClick();
            }
            return true;
        });

        accountViewModel.getMemberCard().observe(getViewLifecycleOwner(), card -> {
            boolean isBack = Boolean.TRUE.equals(accountViewModel.isBackSide().getValue());
            bindCardData(card);
            syncSideVisibility(card, isBack, false);
        });

        accountViewModel.isBackSide().observe(getViewLifecycleOwner(), isBack -> {
            MemberCard card = accountViewModel.getMemberCard().getValue();
            boolean back = Boolean.TRUE.equals(isBack);
            boolean shouldAnimate = renderedSide != null && !renderedSide.equals(back);
            bindCardData(card);
            syncSideVisibility(card, back, shouldAnimate);
        });
    }

    private void bindCardData(@Nullable MemberCard card) {
        if (card == null) {
            renderedSide = null;
            layoutEmptyCardState.setVisibility(View.VISIBLE);
            cardContainer.setVisibility(View.GONE);
            cardContainer.animate().cancel();
            cardContainer.setRotationY(0f);
            return;
        }

        layoutEmptyCardState.setVisibility(View.GONE);
        cardContainer.setVisibility(View.VISIBLE);

        tvFrontTier.setText(card.tier);
        tvFrontName.setText(card.name);
        tvFrontMemberId.setText("Member ID: " + card.memberId);

        tvBackQrCode.setText("Kode: " + card.qrCode);
        tvBackMemberInfo.setText(card.name + " • ID: " + card.memberId + " (" + card.tier + ")");
    }

    private void syncSideVisibility(@Nullable MemberCard card, boolean isBack, boolean animate) {
        if (card == null) {
            return;
        }

        renderedSide = isBack;

        float scale = requireContext().getResources().getDisplayMetrics().density;
        cardContainer.setCameraDistance(8000 * scale);

        if (!animate) {
            cardContainer.animate().cancel();
            cardContainer.setRotationY(0f);
            cardFrontLayout.setVisibility(isBack ? View.GONE : View.VISIBLE);
            cardBackLayout.setVisibility(isBack ? View.VISIBLE : View.GONE);
            return;
        }

        cardContainer.animate().cancel();
        cardContainer.setRotationY(0f);
        cardContainer.animate()
                .rotationY(90f)
                .setDuration(125)
                .withEndAction(() -> {
                    if (cardFrontLayout != null && cardBackLayout != null && cardContainer != null) {
                        cardFrontLayout.setVisibility(isBack ? View.GONE : View.VISIBLE);
                        cardBackLayout.setVisibility(isBack ? View.VISIBLE : View.GONE);
                        cardContainer.setRotationY(-90f);
                        cardContainer.animate()
                                .rotationY(0f)
                                .setDuration(125)
                                .start();
                    }
                })
                .start();
    }

    @Override
    public void onDestroyView() {
        ViewPager2 parentPager = getActivity() != null ? getActivity().findViewById(R.id.viewPager) : null;
        if (parentPager != null) {
            parentPager.setUserInputEnabled(true);
        }
        renderedSide = null;
        super.onDestroyView();
        layoutEmptyCardState = null;
        cardContainer = null;
        cardFrontLayout = null;
        cardBackLayout = null;
        tvFrontTier = null;
        tvFrontName = null;
        tvFrontMemberId = null;
        tvBackQrCode = null;
        tvBackMemberInfo = null;
    }
}