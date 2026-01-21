package com.svalero.fancollectormobile.view;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import androidx.preference.ListPreference;
import androidx.preference.PreferenceFragmentCompat;

import com.svalero.fancollectormobile.R;

public class PreferenciasFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        setPreferencesFromResource(R.xml.preferencias, rootKey);

        ListPreference prefIdioma = findPreference("pref_idioma_app");
        ListPreference prefTema = findPreference("pref_tema_app");

        if (prefIdioma != null) {
            prefIdioma.setOnPreferenceChangeListener((preference, newValue) -> {
                aplicarIdioma((String) newValue);
                requireActivity().recreate();
                return true;
            });
        }

        if (prefTema != null) {
            prefTema.setOnPreferenceChangeListener((preference, newValue) -> {
                aplicarTema((String) newValue);
                return true;
            });
        }
    }

    private void aplicarIdioma(String valor) {
        if (valor == null || valor.equals("system")) {
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.getEmptyLocaleList()
            );
        } else {
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags(valor)
            );
        }
    }

    private void aplicarTema(String valor) {
        if (valor == null) valor = "system";

        switch (valor) {
            case "light":
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO
                );
                break;

            case "dark":
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES
                );
                break;

            default:
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                );
                break;
        }
    }
}
