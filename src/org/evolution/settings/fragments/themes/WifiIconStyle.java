package org.evolution.settings.fragments.themes;

import com.android.settings.R;

/** HiruOS: estilo do icone de Wi-Fi da barra de status, separado do sinal. */
public class WifiIconStyle extends NavigationBarIcons {
    @Override protected String category() { return "android.theme.customization.wifi_icon"; }
    @Override protected String targetPackage() { return "android"; }
    @Override protected String[] previewDrawables() {
        return new String[] {"ic_wifi_signal_2", "ic_wifi_signal_3", "ic_wifi_signal_4"};
    }
    @Override protected int titleRes() { return R.string.theme_customization_wifi_icon_title; }
}
