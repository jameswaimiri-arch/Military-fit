package com.militaryfit.app

data class DayPlan(
    val day: String,
    val focus: String,
    val workout: List<String>,
    val meals: List<String>
)

val weeklyPlan = listOf(
    DayPlan("MONDAY", "Chest + triceps", listOf("Push-ups — 3 × 8","Knee push-ups — 2 × 8","Pike push-ups — 2 × 5","Plank — 2 × 25 sec"), listOf("Breakfast: oats, milk, banana + 2 eggs","Snack: groundnuts + fruit","Lunch: ugali, beans, sukuma wiki + avocado","Snack: yoghurt or milk","Dinner: rice, chicken stew + vegetables")),
    DayPlan("TUESDAY", "Leg strength", listOf("Bodyweight squats — 3 × 12","Reverse lunges — 2 × 8 each leg","Glute bridges — 3 × 12","Calf raises — 2 × 15"), listOf("Breakfast: 2 eggs, sweet potatoes + tea with milk","Snack: banana + groundnuts","Lunch: githeri + avocado","Snack: yoghurt","Dinner: ugali, omena + sukuma wiki")),
    DayPlan("WEDNESDAY", "Back + shoulders", listOf("Backpack rows — 3 × 10","Reverse snow angels — 2 × 10","Superman — 2 × 12","Dead bugs — 2 × 10"), listOf("Breakfast: porridge with milk + peanut butter","Snack: boiled eggs","Lunch: rice, ndengu + vegetables","Snack: banana + milk","Dinner: chapati, beans + cabbage")),
    DayPlan("THURSDAY", "Active recovery", listOf("Easy walk — 20 minutes","Gentle full-body stretches — 5–10 minutes"), listOf("Breakfast: oats, milk + fruit","Snack: groundnuts","Lunch: ugali, beans + greens","Snack: yoghurt or milk","Dinner: potatoes, eggs + vegetables")),
    DayPlan("FRIDAY", "Full body", listOf("Push-ups — 2 × 8","Squats — 3 × 12","Lunges — 2 × 8 each leg","Mountain climbers — 2 × 15","Plank — 2 × 30 sec"), listOf("Breakfast: 2 eggs, bread + milk","Snack: banana + peanut butter","Lunch: rice, beef stew + vegetables","Snack: yoghurt","Dinner: ugali, ndengu + avocado")),
    DayPlan("SATURDAY", "Upper body", listOf("Push-ups — 3 × 8","Backpack rows — 3 × 10","Pike push-ups — 2 × 5","Side plank — 2 × 20 sec each side"), listOf("Breakfast: sweet potatoes, eggs + milk","Snack: fruit + groundnuts","Lunch: githeri + avocado","Snack: yoghurt or milk","Dinner: rice, fish or omena + greens")),
    DayPlan("SUNDAY", "Rest day", listOf("Rest and recover","Optional relaxed walk"), listOf("Breakfast: porridge, milk + eggs","Snack: fruit","Lunch: ugali, chicken or beans + vegetables","Snack: groundnuts","Dinner: potatoes or rice, beans + greens"))
)


data class ExercisePhoto(
    val title: String,
    val caption: String,
    val imageUrl: String,
    val credit: String
)

val exercisePhotoGuide = listOf(
    ExercisePhoto(
        "PUSH-UPS",
        "Keep your body in one straight line. This photo shows an easier incline push-up variation; use a stable bench or wall if floor push-ups are too difficult.",
        "https://upload.wikimedia.org/wikipedia/commons/thumb/3/33/Civilian_push-up.jpg/960px-Civilian_push-up.jpg",
        "Photo: Herzi Pinki · CC BY-SA 4.0"
    ),
    ExercisePhoto(
        "SQUATS",
        "Sit your hips back, keep your chest lifted and track your knees in line with your toes. The photo shows a barbell squat demonstration; practise the same movement without weights.",
        "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0e/Squat_clean.jpg/960px-Squat_clean.jpg",
        "Photo: FunesFacuu · CC0"
    ),
    ExercisePhoto(
        "PLANK",
        "Brace your stomach and keep shoulders, hips and heels aligned. Avoid letting your lower back sag.",
        "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ee/Plank.jpg/960px-Plank.jpg",
        "Photo: Jaykayfit · CC BY-SA 3.0"
    ),
    ExercisePhoto(
        "LUNGES",
        "Step forward or backward, lower under control and keep your front knee tracking over your foot.",
        "https://upload.wikimedia.org/wikipedia/commons/thumb/0/08/Girl_doing_lunges.jpg/1280px-Girl_doing_lunges.jpg",
        "Photo: PTPioneer · CC BY 2.0"
    ),
    ExercisePhoto(
        "MARCHING / WARM-UP",
        "Start with a comfortable marching pace, lift your knees gently and swing your arms naturally. This is a military fitness march reference photo.",
        "https://upload.wikimedia.org/wikipedia/commons/a/a0/Battle_Fitness_March.jpg",
        "Photo: DarkKomodo · CC BY-SA 3.0 / GFDL"
    )
)
