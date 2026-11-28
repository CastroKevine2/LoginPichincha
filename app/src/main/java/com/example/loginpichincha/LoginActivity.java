package com.example.loginpichincha;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Formulario de inicio de sesión. La validación es local y solo sirve para
 * demostrar el comportamiento visual del diseño; no se envía información a
 * ningún servidor.
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilUsuario;
    private TextInputLayout tilPassword;
    private TextInputEditText etUsuario;
    private TextInputEditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_login);

        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        controller.setAppearanceLightStatusBars(true);
        controller.setAppearanceLightNavigationBars(true);

        aplicarInsets(
                findViewById(R.id.scrollLogin),
                findViewById(R.id.scrimSuperior),
                findViewById(R.id.scrimInferior));

        tilUsuario = findViewById(R.id.tilUsuario);
        tilPassword = findViewById(R.id.tilPassword);
        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);

        findViewById(R.id.btnAtras).setOnClickListener(v -> finish());

        findViewById(R.id.btnIngresar).setOnClickListener(v -> validarIngreso());

        etPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                validarIngreso();
                return true;
            }
            return false;
        });

        View.OnClickListener demostrativo = v ->
                Toast.makeText(this, R.string.funcion_no_implementada, Toast.LENGTH_SHORT).show();

        findViewById(R.id.tvOlvido).setOnClickListener(demostrativo);
        findViewById(R.id.tvRegistro).setOnClickListener(demostrativo);
    }

    /**
     * Validación local del formulario. No implementa autenticación real.
     */
    private void validarIngreso() {
        tilUsuario.setError(null);
        tilPassword.setError(null);

        String usuario = etUsuario.getText() == null ? "" : etUsuario.getText().toString().trim();
        String password = etPassword.getText() == null ? "" : etPassword.getText().toString();

        if (usuario.isEmpty()) {
            tilUsuario.setError(getString(R.string.error_usuario));
            etUsuario.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            tilPassword.setError(getString(R.string.error_password));
            etPassword.requestFocus();
            return;
        }

        ocultarTeclado();
        Toast.makeText(this, R.string.ingreso_simulado, Toast.LENGTH_SHORT).show();
    }

    private void ocultarTeclado() {
        View foco = getCurrentFocus();
        if (foco != null) {
            InputMethodManager imm = getSystemService(InputMethodManager.class);
            if (imm != null) {
                imm.hideSoftInputFromWindow(foco.getWindowToken(), 0);
            }
        }
    }

    /**
     * Compensa las barras del sistema y el teclado para que el formulario
     * siempre sea accesible, incluso en pantallas pequeñas.
     */
    private void aplicarInsets(View view, View scrimSuperior, View scrimInferior) {
        final int paddingStart = view.getPaddingStart();
        final int paddingTop = view.getPaddingTop();
        final int paddingEnd = view.getPaddingEnd();
        final int paddingBottom = view.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(view, (v, windowInsets) -> {
            Insets bars = windowInsets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            Insets ime = windowInsets.getInsets(WindowInsetsCompat.Type.ime());

            v.setPaddingRelative(
                    paddingStart,
                    paddingTop + bars.top,
                    paddingEnd,
                    paddingBottom + Math.max(bars.bottom, ime.bottom));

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
