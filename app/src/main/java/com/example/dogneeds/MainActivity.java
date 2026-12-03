package com.example.dogneeds;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dogneeds.adapter.ExtraTaskAdapter;
import com.example.dogneeds.model.routine.ExtraTask;
import com.example.dogneeds.model.routine.ExtraTaskType;
import com.example.dogneeds.model.walk.DailyWalkTracker;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Main activity implementing the two-screen architecture for DogNeeds:
 * 1. Background Main Dashboard with circular dog profile, user header, and 2-column quick navigation grid.
 * 2. Foreground Material BottomSheet To-Do List with daily walk checkboxes, live elapsed-time counter, and Extra tasks.
 */
public class MainActivity extends AppCompatActivity {

    // BottomSheet & Dashboard Views
    private BottomSheetBehavior<NestedScrollView> bottomSheetBehavior;
    private View dragHandle;
    private CheckBox cbMorningWalk;
    private CheckBox cbNoonWalk;
    private CheckBox cbEveningWalk;
    private TextView tvTimeSinceLastWalk;
    private Button btnStartWalk;
    private RecyclerView rvExtraTasks;

    // Navigation Cards
    private MaterialCardView cardGpsLocation;
    private MaterialCardView cardAiChat;
    private MaterialCardView cardDogProfile;
    private MaterialCardView cardNearestVet;
    private MaterialCardView cardForbiddenItems;
    private MaterialCardView cardPetStores;

    // Data & Logic Handlers
    private DailyWalkTracker dailyWalkTracker;
    private ExtraTaskAdapter extraTaskAdapter;
    private List<ExtraTask> extraTaskList;

    // Timer Handler for Live Elapsed-Time Updates
    private final Handler timerHandler = new Handler(Looper.getMainLooper());
    private final Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {
            updateLiveWalkTimer();
            timerHandler.postDelayed(this, 1000); // Refresh every second
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        initData();
        setupBottomSheet();
        setupWalkChecklist();
        setupExtraTasksRecyclerView();
        setupDashboardCardListeners();
    }

    private void initViews() {
        NestedScrollView bottomSheet = findViewById(R.id.bottomSheet);
        bottomSheetBehavior = BottomSheetBehavior.from(bottomSheet);

        dragHandle = findViewById(R.id.dragHandle);
        cbMorningWalk = findViewById(R.id.cbMorningWalk);
        cbNoonWalk = findViewById(R.id.cbNoonWalk);
        cbEveningWalk = findViewById(R.id.cbEveningWalk);
        tvTimeSinceLastWalk = findViewById(R.id.tvTimeSinceLastWalk);
        btnStartWalk = findViewById(R.id.btnStartWalk);
        rvExtraTasks = findViewById(R.id.rvExtraTasks);

        cardGpsLocation = findViewById(R.id.cardGpsLocation);
        cardAiChat = findViewById(R.id.cardAiChat);
        cardDogProfile = findViewById(R.id.cardDogProfile);
        cardNearestVet = findViewById(R.id.cardNearestVet);
        cardForbiddenItems = findViewById(R.id.cardForbiddenItems);
        cardPetStores = findViewById(R.id.cardPetStores);
    }

    private void initData() {
        // Initialize DailyWalkTracker state
        dailyWalkTracker = new DailyWalkTracker(
                UUID.randomUUID().toString(),
                "2025-02-23",
                "dog_123",
                false,
                false,
                false,
                0L,
                false
        );

        // Dummy Extra Tasks
        extraTaskList = new ArrayList<>();
        long now = System.currentTimeMillis();
        extraTaskList.add(new ExtraTask(
                UUID.randomUUID().toString(),
                "dog_123",
                "Annual Vet Checkup & Vaccines",
                ExtraTaskType.VET_APPOINTMENT,
                now + (86400000L * 2), // Due in 2 days
                false
        ));
        extraTaskList.add(new ExtraTask(
                UUID.randomUUID().toString(),
                "dog_123",
                "Buy Kibble & Dental Treats",
                ExtraTaskType.BUY_FOOD,
                now + 86400000L, // Due tomorrow
                false
        ));
        extraTaskList.add(new ExtraTask(
                UUID.randomUUID().toString(),
                "dog_123",
                "Administer Monthly Flea & Tick Chew",
                ExtraTaskType.MEDICATION,
                now + (86400000L * 5),
                false
        ));
    }

    private void setupBottomSheet() {
        // Configure smooth drag behavior and peek height
        bottomSheetBehavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
            @Override
            public void onStateChanged(@NonNull View bottomSheet, int newState) {
                switch (newState) {
                    case BottomSheetBehavior.STATE_EXPANDED:
                        // Pinned at top when expanded
                        dragHandle.setAlpha(0.6f);
                        break;
                    case BottomSheetBehavior.STATE_COLLAPSED:
                        dragHandle.setAlpha(1.0f);
                        break;
                    case BottomSheetBehavior.STATE_DRAGGING:
                    case BottomSheetBehavior.STATE_SETTLING:
                        break;
                }
            }

            @Override
            public void onSlide(@NonNull View bottomSheet, float slideOffset) {
                // Smooth fade or animation on slide if desired
            }
        });

        // Allow clicking drag handle to toggle expanded/collapsed
        dragHandle.setOnClickListener(v -> {
            if (bottomSheetBehavior.getState() == BottomSheetBehavior.STATE_EXPANDED) {
                bottomSheetBehavior.setState(BottomSheetBehavior.STATE_COLLAPSED);
            } else {
                bottomSheetBehavior.setState(BottomSheetBehavior.STATE_EXPANDED);
            }
        });
    }

    private void setupWalkChecklist() {
        // Sync checkboxes with tracker state
        cbMorningWalk.setChecked(dailyWalkTracker.isMorningDone());
        cbNoonWalk.setChecked(dailyWalkTracker.isNoonDone());
        cbEveningWalk.setChecked(dailyWalkTracker.isEveningDone());

        View.OnClickListener walkCheckListener = v -> {
            dailyWalkTracker.setMorningDone(cbMorningWalk.isChecked());
            dailyWalkTracker.setNoonDone(cbNoonWalk.isChecked());
            dailyWalkTracker.setEveningDone(cbEveningWalk.isChecked());

            // Update timestamp if a walk was checked
            if (v instanceof CheckBox && ((CheckBox) v).isChecked()) {
                dailyWalkTracker.setLastWalkStartTimestamp(System.currentTimeMillis());
                dailyWalkTracker.setWalkInProgress(false);
                updateLiveWalkTimer();
            }
        };

        cbMorningWalk.setOnClickListener(walkCheckListener);
        cbNoonWalk.setOnClickListener(walkCheckListener);
        cbEveningWalk.setOnClickListener(walkCheckListener);

        // Start / Record Walk Button
        btnStartWalk.setOnClickListener(v -> {
            boolean wasInProgress = dailyWalkTracker.isWalkInProgress();
            if (wasInProgress) {
                // Finish active walk
                dailyWalkTracker.setWalkInProgress(false);
                btnStartWalk.setText("Start Walk");
                Toast.makeText(this, "Walk completed and recorded!", Toast.LENGTH_SHORT).show();
            } else {
                // Start new active walk
                dailyWalkTracker.setLastWalkStartTimestamp(System.currentTimeMillis());
                dailyWalkTracker.setWalkInProgress(true);
                btnStartWalk.setText("Finish Walk");
                Toast.makeText(this, "Live Walk started! Tracking timer...", Toast.LENGTH_SHORT).show();
            }
            updateLiveWalkTimer();
        });
    }

    private void setupExtraTasksRecyclerView() {
        rvExtraTasks.setLayoutManager(new LinearLayoutManager(this));
        extraTaskAdapter = new ExtraTaskAdapter(extraTaskList, (task, isChecked) -> {
            String status = isChecked ? "Completed" : "Unchecked";
            Toast.makeText(MainActivity.this, task.getTitle() + " " + status, Toast.LENGTH_SHORT).show();
        });
        rvExtraTasks.setAdapter(extraTaskAdapter);
    }

    private void setupDashboardCardListeners() {
        cardGpsLocation.setOnClickListener(v ->
                Toast.makeText(this, "Opening Live GPS Location Tracking...", Toast.LENGTH_SHORT).show());

        cardAiChat.setOnClickListener(v ->
                Toast.makeText(this, "Opening AI Dog Care Chat...", Toast.LENGTH_SHORT).show());

        cardDogProfile.setOnClickListener(v ->
                Toast.makeText(this, "Opening Full Dog Profile (Allergies & Sensitivities)...", Toast.LENGTH_SHORT).show());

        cardNearestVet.setOnClickListener(v ->
                Toast.makeText(this, "Searching Nearest Vet Emergency Clinics...", Toast.LENGTH_SHORT).show());

        cardForbiddenItems.setOnClickListener(v ->
                Toast.makeText(this, "Opening Forbidden Foods & Toxic Items List...", Toast.LENGTH_SHORT).show());

        cardPetStores.setOnClickListener(v ->
                Toast.makeText(this, "Opening Nearby Pet Stores...", Toast.LENGTH_SHORT).show());
    }

    private void updateLiveWalkTimer() {
        if (tvTimeSinceLastWalk != null && dailyWalkTracker != null) {
            tvTimeSinceLastWalk.setText(dailyWalkTracker.getFormattedElapsedTime());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        timerHandler.post(timerRunnable);
    }

    @Override
    protected void onPause() {
        super.onPause();
        timerHandler.removeCallbacks(timerRunnable);
    }
}
