# Session 5 - Name Input, Calculator, and ListView Applications

Course: Programming Languages (Class 2A, 2024/2025 Even Semester / *Genap*)  
Lecturer: Elika Thea Kirana, S.T., M.Kom.  

Assignment: Complete the exercises in Material 05-02 (Name Input Application, Calculator Application, and ListView Application), apply UI and input validation modifications, and write the lab report.

## Repository Contents

| Folder / File | Description |
| :--- | :--- |
| `inputnama_2354/` | User greeting application with input validation and UI customization |
| `kalkulator_2354/` | Basic arithmetic calculator application with division-by-zero handling |
| `listview_2354/` | 30-country list application based on `ListView` and `ArrayAdapter` with search functionality |
| `laporan/LAP01_2354.pdf` | Complete lab report |

---

## Features & Modifications

### 1. Name Input Application (`inputnama_2354`)
* **Input Validation:** Ensures the field is not empty, requires at least 3 letters, and accepts only alphabetic characters and spaces using a regular expression (`[a-zA-Z\s]+`).
* **UI Modifications:** Uses a purple-blue gradient background, custom *Comfortaa Regular* font, rounded buttons (`@drawable/rounded_button`), and emojis on labels, buttons, and greeting messages.
* **Data Reset:** Provides a *Hapus* button to clear both the input field and the result text at once.

<p align="center">
  <img src="screenshots/input-nama-2354.png" width="220" alt="Name Input Application" />
</p>

### 2. Calculator Application (`kalkulator_2354`)
* **Operations & Validation:** Supports addition (`+`), subtraction (`-`), multiplication (`×`), and division (`÷`) using the `double` data type, with empty-input validation and division-by-zero handling via a `Toast` notification.
* **UI Modifications:** Uses a consistent pastel purple theme across input fields and result display, circular operation buttons with a dark purple gradient effect, and a broom icon on the *Bersihkan* button.

<p align="center">
  <img src="screenshots/kalkulator-2354.png" width="220" alt="Calculator Application" />
</p>

### 3. ListView Application (`listview_2354`)
* **List & Search:** Displays a vertical list of 30 countries using `custom_list_item` and provides a search input using `IME_ACTION_SEARCH` / the *Enter* key for case-insensitive filtering.
* **User Interaction:** Displays a `Toast` notification when selecting a country item or performing a search.

<p align="center">
  <img src="screenshots/listview-2354.png" width="420" alt="ListView Application" />
</p>

---

## How to Run

1. Clone this repository to your local machine.
2. Open one of the project folders (for example, `inputnama_2354/`) in **Android Studio**.
3. Wait for *Gradle sync* to finish, then run the application on an emulator or an Android device.
