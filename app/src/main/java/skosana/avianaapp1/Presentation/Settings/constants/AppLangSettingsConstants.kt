package skosana.avianaapp1.Presentation.Settings.constants

// LanguageManager.kt
sealed class AppLanguage(val code: String, val displayName: String) {
    object English : AppLanguage("en", "English")
    object Afrikaans : AppLanguage("af", "Afrikaans")
    object IsiXhosa : AppLanguage("xh", "IsiXhosa")

    companion object {
        fun fromCode(code: String): AppLanguage {
            return when (code) {
                "af" -> Afrikaans
                "xh" -> IsiXhosa
                else -> English
            }
        }

        val allLanguages = listOf(English, Afrikaans, IsiXhosa)
    }
}

// Language resources for each language
object AppStrings {
    private val strings = mapOf(
        "en" to mapOf(
            "app_name" to "Bird Watcher",
            "welcome" to "Welcome",
            "birds" to "Birds",
            "profile" to "Profile",
            "settings" to "Settings",
            "language" to "Language",
            "select_language" to "Select Language",
            "english" to "English",
            "afrikaans" to "Afrikaans",
            "isixhosa" to "IsiXhosa",
            "logout" to "Logout",
            "discover_birds" to "Discover and track beautiful birds",
            "bird_watching" to "Bird Watching",
            "login" to "Login",
            "create_account" to "Create Account",
            "google_login" to "Continue with Google",
            "forgot_password" to "Forgot Password?",
            "email" to "Email",
            "password" to "Password",
            "confirm_password" to "Confirm Password",
            "register" to "Register",
            "already_have_account" to "Already have an account? Login",
            "feature_coming_soon" to "Feature coming soon!",
            "login_successful" to "Login successful! Welcome",
            "registration_successful" to "Registration successful!",
            "please_enter_email_password" to "Please enter email and password",
            "passwords_dont_match" to "Passwords don't match",
            "please_fill_all_fields" to "Please fill all fields",
            "notifications" to "Notifications",
            "privacy" to "Privacy",
            "about" to "About",
            "app_version" to "App Version",
            "theme" to "Theme",
            "dark_mode" to "Dark Mode"
        ),
        "af" to mapOf(
            "app_name" to "Voëlkyker",
            "welcome" to "Welkom",
            "birds" to "Voëls",
            "profile" to "Profiel",
            "settings" to "Instellings",
            "language" to "Taal",
            "select_language" to "Kies Taal",
            "english" to "English",
            "afrikaans" to "Afrikaans",
            "isixhosa" to "IsiXhosa",
            "logout" to "Teken uit",
            "discover_birds" to "Ontdek en volg pragtige voëls",
            "bird_watching" to "Voëlkyk",
            "login" to "Teken in",
            "create_account" to "Skep Rekening",
            "google_login" to "Gaan voort met Google",
            "forgot_password" to "Wagwoord vergeet?",
            "email" to "E-pos",
            "password" to "Wagwoord",
            "confirm_password" to "Bevestig Wagwoord",
            "register" to "Registreer",
            "already_have_account" to "Het jy reeds 'n rekening? Teken in",
            "feature_coming_soon" to "Funksie kom binnekort!",
            "login_successful" to "Inlogging suksesvol! Welkom",
            "registration_successful" to "Registrasie suksesvol!",
            "please_enter_email_password" to "Voer asseblief e-pos en wagwoord in",
            "passwords_dont_match" to "Wagwoorde stem nie ooreen nie",
            "please_fill_all_fields" to "Vul asseblief alle velde in",
            "notifications" to "Kennisgewings",
            "privacy" to "Privaatheid",
            "about" to "Oor",
            "app_version" to "App Weergawe",
            "theme" to "Tema",
            "dark_mode" to "Donker Modus"
        ),
        "xh" to mapOf(
            "app_name" to "Umjongi Weentaka",
            "welcome" to "Wamkelekile",
            "birds" to "Iintaka",
            "profile" to "Iprofayile",
            "settings" to "Iisetingi",
            "language" to "Ulwimi",
            "select_language" to "Khetha Ulwimi",
            "english" to "English",
            "afrikaans" to "Afrikaans",
            "isixhosa" to "IsiXhosa",
            "logout" to "Phuma",
            "discover_birds" to "Fumana kwaye ulandele intaka ezintle",
            "bird_watching" to "Ukujonga iintaka",
            "login" to "Ngena",
            "create_account" to "Yenza Iakhawunti",
            "google_login" to "Qhubeka ngeGoogle",
            "forgot_password" to "Ulibe litye igama lokugqitha?",
            "email" to "I-imeyile",
            "password" to "Igama lokugqitha",
            "confirm_password" to "Qinisekisa Igama lokugqitha",
            "register" to "Bhalisa",
            "already_have_account" to "Usenayo iakhawunti? Ngena",
            "feature_coming_soon" to "Isici siza kungekudala!",
            "login_successful" to "Ungene ngempumelelo! Wamkelekile",
            "registration_successful" to "Ubhalise ngempumelelo!",
            "please_enter_email_password" to "Nceda ufake i-imeyile negama lokugqitha",
            "passwords_dont_match" to "Amagama okugqitha awavani",
            "please_fill_all_fields" to "Nceda ugcwalise zonke iindawo",
            "notifications" to "Izaziso",
            "privacy" to "Ubumfihlo",
            "about" to "Malunga",
            "app_version" to "Uguqulelo lweApp",
            "theme" to "Umbala",
            "dark_mode" to "Imowudi emnyama"
        )
    )

    fun getString(key: String, language: AppLanguage): String {
        return strings[language.code]?.get(key) ?: strings["en"]?.get(key) ?: key
    }
}