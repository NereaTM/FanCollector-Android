package com.svalero.fancollectormobile.util;

import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.view.ColeccionActivity;
import com.svalero.fancollectormobile.view.ColeccionesFavoritasActivity;
import com.svalero.fancollectormobile.view.PerfilActivity;
import com.svalero.fancollectormobile.view.PreferenciasActivity;

public class MenuUtils {

    public static boolean onCreateOptionsMenu(Activity activity, Menu menu) {
        activity.getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    public static boolean onOptionsItemSelected(Activity activity, MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_perfil) {
            activity.startActivity(new Intent(activity, PerfilActivity.class));
            return true;
        }

        if (id == R.id.menu_mis_colecciones) {
            activity.startActivity(new Intent(activity, ColeccionActivity.class));
            return true;
        }

        if (id == R.id.menu_favoritas) {
            activity.startActivity(new Intent(activity, ColeccionesFavoritasActivity.class));
            return true;
        }

        if (id == R.id.menu_preferencias) {
            activity.startActivity(new Intent(activity, PreferenciasActivity.class));
            return true;
        }

        return false;
    }
}
