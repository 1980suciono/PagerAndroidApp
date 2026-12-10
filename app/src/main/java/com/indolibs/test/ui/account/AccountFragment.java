package com.indolibs.test.ui.account;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.indolibs.test.R;
import com.indolibs.test.viewmodel.AccountViewModel;

public class AccountFragment extends Fragment {
    private AccountViewModel viewModel;

    private View layoutLoginForm;
    private View layoutProfilePage;
    private EditText etUsername;
    private EditText etPassword;
    private Button btnLogin;
    private Button btnLogout;
    private TextView tvError;
    private TextView tvFullName;
    private TextView tvUsername;
    private TextView tvTier;
    private ProgressBar progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_account, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        layoutLoginForm = view.findViewById(R.id.layoutLoginForm);
        layoutProfilePage = view.findViewById(R.id.layoutProfilePage);
        etUsername = view.findViewById(R.id.etUsername);
        etPassword = view.findViewById(R.id.etPassword);
        btnLogin = view.findViewById(R.id.btnLogin);
        btnLogout = view.findViewById(R.id.btnLogout);
        tvError = view.findViewById(R.id.tvError);
        tvFullName = view.findViewById(R.id.tvFullName);
        tvUsername = view.findViewById(R.id.tvUsername);
        tvTier = view.findViewById(R.id.tvTier);
        progressBar = view.findViewById(R.id.progressBar);

        // Gunakan requireActivity() bila status akun juga ingin dipakai Fragment MemberCard / MainActivity
        viewModel = new ViewModelProvider(requireActivity()).get(AccountViewModel.class);

        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText() != null ? etUsername.getText().toString() : "";
            String pass = etPassword.getText() != null ? etPassword.getText().toString() : "";
            viewModel.login(user, pass);
        });

        btnLogout.setOnClickListener(v -> {
            etPassword.setText("");
            viewModel.logout();
        });

        viewModel.isAuthenticated().observe(getViewLifecycleOwner(), isAuth -> {
            boolean loggedIn = Boolean.TRUE.equals(isAuth);
            layoutLoginForm.setVisibility(loggedIn ? View.GONE : View.VISIBLE);
            layoutProfilePage.setVisibility(loggedIn ? View.VISIBLE : View.GONE);
        });

        viewModel.getProfile().observe(getViewLifecycleOwner(), profile -> {
            if (profile != null) {
                tvFullName.setText(profile.fullName);
                tvUsername.setText("@" + profile.username);
                tvTier.setText(profile.memberTier);
            }
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), err -> {
            if (err == null || err.trim().isEmpty()) {
                tvError.setVisibility(View.GONE);
                tvError.setText("");
            } else {
                tvError.setVisibility(View.VISIBLE);
                tvError.setText(err);
            }
        });

        viewModel.isLoading().observe(getViewLifecycleOwner(), loading -> {
            boolean busy = Boolean.TRUE.equals(loading);
            progressBar.setVisibility(busy ? View.VISIBLE : View.GONE);
            btnLogin.setEnabled(!busy);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        layoutLoginForm = null;
        layoutProfilePage = null;
        etUsername = null;
        etPassword = null;
        btnLogin = null;
        btnLogout = null;
        tvError = null;
        tvFullName = null;
        tvUsername = null;
        tvTier = null;
        progressBar = null;
    }
}