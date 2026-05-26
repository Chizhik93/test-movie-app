package ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.mymovieapp.ui.theme.ThemeBundle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ThemeEventBus {

    private val _currentSettings: MutableStateFlow<ThemeBundle> = MutableStateFlow(
        ThemeBundle(
            isDarkMode = false,
//            currentLanguage =
        )
    )
    val currentSettings: StateFlow<ThemeBundle> get() = _currentSettings

    fun updateDarkMode(isDarkMode: Boolean) {
        _currentSettings.value = _currentSettings.value.copy(isDarkMode = isDarkMode)
    }

//    fun updateCurrentLanguage(currentLocal: String) {
//        _currentSettings.value = _currentSettings.value.copy(currentLanguage = currentLocal)
//    }

}

val LocalThemeEventBus = staticCompositionLocalOf {
    ThemeEventBus()
}