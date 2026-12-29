package ir.tapsell.sample.utils;

import android.app.Activity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import ir.tapsell.sample.R;
import ir.tapsell.sample.model.Zone;
import ir.tapsell.sample.model.ZoneType;

/**
 * The {@code zone_spinner} of a sample screen, filled with the configured
 * zones of one {@link ZoneType}.
 */
public final class ZoneSpinner {

    public interface OnZoneSelectedListener {
        void onZoneSelected(Zone zone);
    }

    private final Spinner spinner;

    public ZoneSpinner(Activity activity, ZoneType type) {
        spinner = activity.findViewById(R.id.zone_spinner);
        spinner.setAdapter(
                new ArrayAdapter<>(activity,
                        android.R.layout.simple_spinner_dropdown_item,
                        ConfigProvider.zonesFor(activity, type)
                ));
    }

    public Zone selectedZone() {
        return (Zone) spinner.getSelectedItem();
    }

    /**
     * Called for the initial selection too, once the spinner is laid out.
     */
    public void setOnZoneSelectedListener(OnZoneSelectedListener listener) {
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                listener.onZoneSelected(selectedZone());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }
}
