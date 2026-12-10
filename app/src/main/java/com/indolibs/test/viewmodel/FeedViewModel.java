package com.indolibs.test.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.indolibs.test.model.FeedItem;

public class FeedViewModel extends ViewModel {
    private final MutableLiveData<List<FeedItem>> itemsLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> loadingLiveData = new MutableLiveData<>(false);

    public FeedViewModel() {
        loadInitialData();
    }

    public LiveData<List<FeedItem>> getItems() {
        return itemsLiveData;
    }

    public LiveData<Boolean> getLoading() {
        return loadingLiveData;
    }

    public void loadInitialData() {
        if (itemsLiveData.getValue() != null && !itemsLiveData.getValue().isEmpty()) {
            return;
        }
        refreshItems();
    }

    public void refreshItems() {
        loadingLiveData.setValue(true);

        List<FeedItem> sample = new ArrayList<>();
        sample.add(new FeedItem("1", "Promo Member Bulanan", "Diskon khusus transaksi kategori tertentu"));
        sample.add(new FeedItem("2", "Update Poin Akun", "Cek riwayat poin terbaru pada profil Anda"));
        sample.add(new FeedItem("3", "Info Layanan Cabang", "Jadwal operasional dan pembaruan sistem"));

        itemsLiveData.setValue(Collections.unmodifiableList(sample));
        loadingLiveData.setValue(false);
    }

    public void onItemClicked(FeedItem item) {
        // Proses aksi/state terkait item di ViewModel bila diperlukan
    }
}