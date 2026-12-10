package com.indolibs.test.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.indolibs.test.model.MemberCard;

public class MemberCardViewModel extends ViewModel {
    private final MutableLiveData<MemberCard> cardLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> showBackSide = new MutableLiveData<>(false);

    public MemberCardViewModel() {
        cardLiveData.setValue(new MemberCard("MBR-001", "Budi Santoso", "Gold", "QR-882910"));
    }

    public LiveData<MemberCard> getCard() {
        return cardLiveData;
    }

    public LiveData<Boolean> isBackSide() {
        return showBackSide;
    }

    public void flipToBack() {
        showBackSide.setValue(true);
    }

    public void flipToFront() {
        showBackSide.setValue(false);
    }

    public void toggleSide() {
        Boolean current = showBackSide.getValue();
        showBackSide.setValue(current == null || !current);
    }
}