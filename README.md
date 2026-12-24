# Little Lemon – Food Ordering App

Android capstone project for the **Meta Android Developer Professional Certificate** (Coursera).
Little Lemon is a mobile app for a family-owned Mediterranean restaurant in Chicago: customers register, then browse the restaurant's menu.

## Wireframe

The Home screen was designed first as a wireframe in Figma:

![Home screen wireframe](wireframe/home-wireframe.jpg)

## Features

- **Onboarding screen**: on first launch, the user enters first name, last name and email, then taps *Register*. All three fields are required.
- **Home screen**:
    - Header with the Little Lemon logo and a profile picture that opens the Profile screen.
    - **Hero section** with the restaurant name, city, a short description, an image and a **search bar**.
    - **Menu breakdown**: category buttons (Starters, Mains, Desserts, Drinks). Tap a category to filter, tap it again to show everything.
    - **Food menu list**: each dish shows its title, a short description, its price and a picture.
    - Search and category filters can be combined. Search ignores upper/lower case.
- **Profile screen**: shows the data entered during onboarding and a **Log out** button that clears this data and goes back to Onboarding.
- **Persistence**: user data is saved on the device, so the app opens directly on Home after a restart.
- **Stack navigation**: the system *Back* button returns to the previous screen (Home ⇄ Profile).

## How it works

1. The menu is downloaded as JSON from a remote server with **Ktor** and decoded with **kotlinx.serialization**.
2. The dishes are stored in a local **Room** database.
3. The Home screen only reads from Room (observed as state), so the menu stays visible without a network connection.

## Tech stack

| Area | Library |
|---|---|
| UI | Kotlin, Jetpack Compose, Material 3 |
| Navigation | Navigation Compose |
| Networking | Ktor client (Android engine) |
| JSON | kotlinx.serialization |
| Local database | Room (with KSP) |
| Images | Coil |
| User data | SharedPreferences |

Minimum SDK 24, compile SDK 36, Kotlin 2.0.21.

## Run the project

1. Clone the repository and open it in **Android Studio**.
2. If Android Studio shows *"Invalid Gradle JDK configuration found"*, click **Use Embedded JDK**. Gradle then syncs automatically.
3. Select an emulator or a device and run the **app** configuration.
4. An internet connection is needed the first time, to download the menu and the images.

## How to check the grading criteria

| Criterion | Where to look |
|---|---|
| Wireframe | `wireframe/home-wireframe.jpg` |
| Onboarding on first launch | Fresh install, or *Log out* from the Profile screen |
| Hero + menu list on Home | Open the app after registering |
| Profile shows the entered data | Tap the profile picture on Home |
| Data kept after restart | Close the app completely and reopen it |
| Log out clears the data | Tap *Log out* on the Profile screen |
| Back button | Home → Profile → system Back returns to Home |

## Known notes

- The menu server only provides the categories *starters*, *mains* and *desserts*. The **Drinks** button follows the wireframe but currently shows no dish.
- The server returns the same price for every dish.
- Two of the image files hosted by the course (grilled fish and lemon dessert) are completely black at the source, so those two dishes show a black picture.