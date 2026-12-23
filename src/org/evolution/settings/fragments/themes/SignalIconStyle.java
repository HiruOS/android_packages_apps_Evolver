package org.evolution.settings.fragments.themes;

import com.android.settings.R;

/** HiruOS: estilo do icone de sinal da barra de status, separado do Wi-Fi. */
public class SignalIconStyle extends NavigationBarIcons {
    @Override protected String category() { return "android.theme.customization.signal_icon"; }
    @Override protected String targetPackage() { return "android"; }
    @Override protected String[] previewDrawables() {
        return new String[] {"ic_signal_cellular_2_4_bar", "ic_signal_cellular_3_4_bar",
                "ic_signal_cellular_4_4_bar"};
    }
    @Override protected int titleRes() { return R.string.theme_customization_signal_icon_title; }
}
