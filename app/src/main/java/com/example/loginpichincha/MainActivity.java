package com.example.loginpichincha;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

/**
 * Pantalla principal de acceso. Reproduce la estructura visual de la aplicación
 * de Banco Pichincha: logotipo, versión, ilustración, métodos de acceso y
 * accesos rápidos.
 *
 * <p>Esta actividad es únicamente demostrativa: no realiza autenticación real.</p>
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Dibujar detrás de las barras del sistema y compensar con insets.
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_main);

        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        controller.setAppearanceLightStatusBars(true);
        controller.setAppearanceLightNavigationBars(true);

        aplicarInsets(
                findViewById(R.id.scrollPrincipal),
                findViewById(R.id.scrimSuperior),
                findViewById(R.id.scrimInferior));

        // Acceso con usuario y contraseña -> formulario.
        findViewById(R.id.cardUsuario).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, LoginActivity.class)));

        // Los demás métodos y accesos son demostrativos.
        View.OnClickListener demostrativo = v ->
                Toast.makeText(this, R.string.funcion_no_implementada, Toast.LENGTH_SHORT).show();

        findViewById(R.id.cardHuella).setOnClickListener(demostrativo);
        findViewById(R.id.cardPin).setOnClickListener(demostrativo);
        findViewById(R.id.accionUbicacion).setOnClickListener(demostrativo);
        findViewById(R.id.accionClave).setOnClickListener(demostrativo);
        findViewById(R.id.accionLlamada).setOnClickListener(demostrativo);
        findViewById(R.id.tvOtroUsuario).setOnClickListener(demostrativo);
    }

    /**
     * Aplica los insets del sistema al ScrollView para que el contenido no quede
     * oculto detrás de la barra de estado ni de la barra de navegación.
     */
    private void aplicarInsets(View view, View scrimSuperior, View scrimInferior) {
        final int paddingStart = view.getPaddingStart();
        final int paddingTop = view.getPaddingTop();
        final int paddingEnd = view.getPaddingEnd();
        final int paddingBottom = view.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(view, (v, windowInsets) -> {
            Insets bars = windowInsets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());

            v.setPaddingRelative(
                    paddingStart,
                    paddingTop + bars.top,
                    paddingEnd,
                    paddingBottom + bars.bottom);

            ViewGroup.LayoutParams paramsSuperior = scrimSuperior.getLayoutParams();
            paramsSuperior.height = bars.top;
            scrimSuperior.setLayoutParams(paramsSuperior);

            ViewGroup.LayoutParams paramsInferior = scrimInferior.getLayoutParams();
            paramsInferior.height = bars.bottom;
            scrimInferior.setLayoutParams(paramsInferior);

            return windowInsets;
        });
    }
}
