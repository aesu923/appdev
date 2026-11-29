package com.example.siochi_appdev;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.siochi_appdev.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_STATION_CODE = "extra_station_code";
    public static final String EXTRA_STATUS = "extra_status";
    public static final String EXTRA_ISSUE_NOTE = "extra_issue_note";

    private static final String LAB_SUPPORT_PHONE = "tel:09284479022";

    private ActivityMainBinding binding;

    private final String[] stationCodes = {"PC-07", "PC-08", "PC-09"};
    private final String[] stationSpecs = {
            "Emulator KVM",
            "USB Port Checked",
            "Dual Monitor"
    };
    private final String[] stationStatuses = {
            "Needs Check",
            "Ready",
            "Issue Logged"
    };
    private final String[] stationNotes = {
            "Emulator slow to boot",
            "No issues reported",
            "Display cable flickering"
    };

    private int currentIndex = 0;

    private final ActivityResultLauncher<Intent> detailLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(), result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            stationStatuses[currentIndex] = result.getData().getStringExtra(EXTRA_STATUS);
                            stationNotes[currentIndex] = result.getData().getStringExtra(EXTRA_ISSUE_NOTE);
                            renderStationInfo();
                            Toast.makeText(
                                    this,
                                    "Updated " + stationCodes[currentIndex] + " -> " + stationStatuses[currentIndex],
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        renderStationInfo();

        binding.btnSwitchStation.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % stationCodes.length;
            renderStationInfo();
        });

        binding.btnInspectStation.setOnClickListener(v -> {
            Intent intent = new Intent(this, StationDetailActivity.class);
            intent.putExtra(EXTRA_STATION_CODE, stationCodes[currentIndex]);
            intent.putExtra(EXTRA_STATUS, stationStatuses[currentIndex]);
            intent.putExtra(EXTRA_ISSUE_NOTE, stationNotes[currentIndex]);
            detailLauncher.launch(intent);
        });

        binding.btnShareReport.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "LabCheck Report: " + stationCodes[currentIndex]);
            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Station: " + stationCodes[currentIndex]
                            + "\nStatus: " + stationStatuses[currentIndex]
                            + "\nNote: " + stationNotes[currentIndex]
            );
            startActivity(Intent.createChooser(shareIntent, "Share Station Status"));
        });

        binding.btnSupportCall.setOnClickListener(v -> {
            Intent dialIntent = new Intent(Intent.ACTION_DIAL, Uri.parse(LAB_SUPPORT_PHONE));
            startActivity(dialIntent);
        });
    }

    private void renderStationInfo() {
        binding.tvStationCode.setText(stationCodes[currentIndex] + " " + stationSpecs[currentIndex]);
        binding.tvStationStatus.setText(stationStatuses[currentIndex]);
        binding.tvStationSpec.setText("Note: " + stationNotes[currentIndex]);
    }
}