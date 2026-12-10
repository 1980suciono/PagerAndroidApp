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

import com.indolibs.test.R;
import com.indolibs.test.model.MemberCard;
import com.indolibs.test.viewmodel.AccountViewModel;

public class MemberCardFragment extends Fragment {
    private AccountViewModel accountViewModel;
    private View layoutEmptyState;
    private View cardContainer;
    private TextView tvCardTitle;
    private TextView tvCardDetail;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_member_card, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        layoutEmptyState = view.findViewById(R.id.layoutEmptyCardState);
        cardContainer = view.findViewById(R.id.cardContainer);
        tvCardTitle = view.findViewById(R.id.tvCardTitle);
        tvCardDetail = view.findViewById(R.id.tvCardDetail);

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
            detector.onTouchEvent(event);
            if (event.getAction() == MotionEvent.ACTION_UP) {
                v.performClick();
            }
            return true;
        });

        accountViewModel.getMemberCard().observe(getViewLifecycleOwner(), card -> {
            Boolean isBack = accountViewModel.isBackSide().getValue();
            bindCardState(card, Boolean.TRUE.equals(isBack));
        });

        accountViewModel.isBackSide().observe(getViewLifecycleOwner(), isBack -> {
            MemberCard card = accountViewModel.getMemberCard().getValue();
            boolean back = Boolean.TRUE.equals(isBack);
            bindCardState(card, back);
            if (card != null) {
                animateFlip(back);
            }
        });
    }

    private void bindCardState(@Nullable MemberCard card, boolean isBack) {
        if (card == null) {
            layoutEmptyState.setVisibility(View.VISIBLE);
            cardContainer.setVisibility(View.GONE);
            cardContainer.setRotationY(0f);
            return;
        }

        layoutEmptyState.setVisibility(View.GONE);
        cardContainer.setVisibility(View.VISIBLE);

        if (isBack) {
            tvCardTitle.setText("Tampak Belakang • " + card.tier);
            tvCardDetail.setText("ID: " + card.memberId + " | QR: " + card.qrCode);
        } else {
            tvCardTitle.setText(card.name);
            tvCardDetail.setText("Member ID: " + card.memberId + " (" + card.tier + ")");
        }
    }

    private void animateFlip(boolean isBack) {
        float scale = requireContext().getResources().getDisplayMetrics().density;
        cardContainer.setCameraDistance(8000 * scale);
        cardContainer.animate()
                .rotationY(isBack ? 180f : 0f)
                .setDuration(250)
                .start();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        layoutEmptyState = null;
        cardContainer = null;
        tvCardTitle = null;
        tvCardDetail = null;
    }
}