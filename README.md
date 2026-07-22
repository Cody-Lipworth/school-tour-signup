# School Tour Sign-Up

A small Java Swing desktop application that lets prospective students sign up for a weekend school tour. Its focus is **input validation**: the app checks every field before accepting a sign-up and gives clear, specific feedback when something is wrong.

Built as a data-validation exercise for COS 132 (Imperative Programming) at the University of Pretoria.

## What it does

A single-window form collects:

- **Name & Surname** — a free-text field
- **Tour Date** — chosen from a calendar picker (tours run on weekends only)
- **Grade** — a spinner limited to grades 8–12
- **Bringing a parent/guardian** — an optional checkbox

When the user clicks **Sign Up**, the input is validated. Invalid fields show an inline red error message; a valid submission shows a green confirmation summarising the sign-up.

## Validation rules

Validation lives in `TourValidator`, kept separate from the UI so the rules can be read and tested on their own. It applies a layered set of checks:

**Name**
- *Presence* — must not be empty
- *Format* — must contain at least a first name and a surname
- *Type* — each part may contain letters and at most one hyphen (e.g. `Anne-Marie`)

**Tour date**
- *Presence* — a date must be chosen
- *Range* — the date must be in the future
- *Logic* — the date must fall on a Saturday or Sunday

`TourValidator` tracks an overall valid/invalid state, so the form only confirms a sign-up when every check passes.

## Project structure

```
school-tour-signup/
├── src/dvttask/
│   ├── SchoolTour.java      # Swing UI + event handling (entry point)
│   └── TourValidator.java   # Validation logic, independent of the UI
├── lib/
│   └── jcalendar-1.4.jar    # JCalendar — provides the date picker
├── README.md
└── LICENSE
```

## Requirements

- **JDK 17** or newer
- **JCalendar 1.4** (included in `lib/`) — provides the `JDateChooser` component

## Build & run

From the project root:

```bash
# Compile (output goes to a fresh bin/ directory)
javac -cp lib/jcalendar-1.4.jar -d bin src/dvttask/*.java

# Run
# Linux / macOS:
java -cp bin:lib/jcalendar-1.4.jar dvttask.SchoolTour
# Windows:
java -cp "bin;lib/jcalendar-1.4.jar" dvttask.SchoolTour
```

The classpath separator is `:` on Linux/macOS and `;` on Windows.

### Opening in Eclipse

Import as an existing project, then add `lib/jcalendar-1.4.jar` to the build path (Project → Properties → Java Build Path → Libraries → Add JARs).

## What this demonstrates

- Layered input validation (presence → format → type → range → logic)
- Separating validation logic from presentation
- Event-driven Swing UI with inline user feedback
- Working with `java.time` (`LocalDate`, `DayOfWeek`) for date rules
- Using a third-party library (JCalendar)

## License

Released under the MIT License. See [LICENSE](LICENSE).
