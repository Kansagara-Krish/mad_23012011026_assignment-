# Student Reminder App UI Refresh

This update introduces a cohesive, responsive, and minimal Material 3 UI with:

- Top app bar (title + actions)
- Navigation drawer for app sections
- Bottom navigation for quick access

## What changed

- Home screen now uses a modern scaffold with:
  - MaterialToolbar as the top app bar with Search and Dark Mode actions
  - DrawerLayout + NavigationView for sections: Home, Add Reminder, Settings, About
  - BottomNavigationView for Home, Add, and Settings shortcuts
  - Existing home content kept intact and themed for readability
- New Settings and About screens:
  - Settings: toggle Dark Mode via a switch
  - About: simple app info screen

## How to use

- Log in with the existing credentials on the login screen.
- On the Home screen:
  - Use the top-left menu icon to open the drawer
  - Use the bottom bar to jump between Home/Add/Settings
  - Use the top actions to Search (placeholder) or toggle Dark Mode

## Build and run

From a terminal in the project root:

```powershell
# Optional: stop Gradle daemons if locks appear
cmd /c gradlew.bat --stop

# Build debug APK
cmd /c gradlew.bat assembleDebug
```

If you see a file lock error for R.jar on Windows, close any running previews or file explorers inside the `app/build` folder and try again. As a last resort, restart the Gradle daemon and VS Code before rebuilding.

## Notes

- Theme: Material3 DayNight NoActionBar is applied. Dark Mode is driven by the app’s simple preference (Settings or the AppBar action).
- Animations: intentionally minimal to prioritize clarity and performance.
- Accessibility: drawer and actions include text labels; consider adding content descriptions and TalkBack validation in a follow-up.

## Next steps (optional)

- Add a dedicated Reminders list screen with swipe actions
- Hook Search to filter reminders
- Persist theme using system setting by default, with manual override in Settings