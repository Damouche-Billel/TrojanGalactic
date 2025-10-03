package com.billeldamouche.trojangalactic.ui.main;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.NavController;
import com.billeldamouche.trojangalactic.R;
import com.billeldamouche.trojangalactic.databinding.ActivityMainBinding;

/**
 * MainActivity serves as the host for the app's navigation.
 * It sets up the NavController to manage fragment transactions.
 */
public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    // Implementation of Activity lifecycle methods
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        NavController navController = navHostFragment.getNavController();
    }
}

