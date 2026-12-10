package com.indolibs.test.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.indolibs.test.model.MemberCard;
import com.indolibs.test.model.UserProfile;

public class AccountViewModel extends ViewModel {
    private final MutableLiveData<Boolean> authenticatedLiveData = new MutableLiveData<>(false);
    private final MutableLiveData<UserProfile> profileLiveData = new MutableLiveData<>(null);
    private final MutableLiveData<MemberCard> memberCardLiveData = new MutableLiveData<>(null);
    private final MutableLiveData<Boolean> showBackSideLiveData = new MutableLiveData<>(false);
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>(null);
    private final MutableLiveData<Boolean> loadingLiveData = new MutableLiveData<>(false);

    public LiveData<Boolean> isAuthenticated() {
        return authenticatedLiveData;
    }

    public LiveData<UserProfile> getProfile() {
        return profileLiveData;
    }

    public LiveData<MemberCard> getMemberCard() {
        return memberCardLiveData;
    }

    public LiveData<Boolean> isBackSide() {
        return showBackSideLiveData;
    }

    public LiveData<String> getErrorMessage() {
        return errorLiveData;
    }

    public LiveData<Boolean> isLoading() {
        return loadingLiveData;
    }

    public void login(String username, String password) {
        String cleanUser = username == null ? "" : username.trim();
        String cleanPass = password == null ? "" : password;

        if (cleanUser.isEmpty() || cleanPass.isEmpty()) {
            errorLiveData.setValue("User dan password wajib diisi.");
            return;
        }

        loadingLiveData.setValue(true);
        errorLiveData.setValue(null);

        // Contoh hasil login sukses; pada produksi isi dari response server/repository
        if ("budi".equalsIgnoreCase(cleanUser) && "123456".equals(cleanPass)) {
            UserProfile profile = new UserProfile(cleanUser, "Budi Santoso", "Gold Member");
            MemberCard card = new MemberCard("MBR-001", "Budi Santoso", "Gold Member", "QR-882910");

            profileLiveData.setValue(profile);
            memberCardLiveData.setValue(card);
            showBackSideLiveData.setValue(false);
            authenticatedLiveData.setValue(true);
        } else {
            authenticatedLiveData.setValue(false);
            memberCardLiveData.setValue(null);
            errorLiveData.setValue("User atau password tidak sesuai.");
        }

        loadingLiveData.setValue(false);
    }

    public void flipToBack() {
        showBackSideLiveData.setValue(true);
    }

    public void flipToFront() {
        showBackSideLiveData.setValue(false);
    }

    public void logout() {
        profileLiveData.setValue(null);
        memberCardLiveData.setValue(null);
        showBackSideLiveData.setValue(false);
        errorLiveData.setValue(null);
        authenticatedLiveData.setValue(false);
    }
}