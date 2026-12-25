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
    val credit: String,
    val localImageResId: Int? = null
)

val exercisePhotoGuide = listOf(
    ExercisePhoto(
        "PUSH-UPS",
        "Keep your body in one straight line, lower under control and press the floor away. Use an incline variation if floor push-ups are too difficult.",
        "https://images.pexels.com/photos/4720305/pexels-photo-4720305.jpeg?auto=compress&cs=tinysrgb&w=1200",
        "Ketut Subiyanto / Pexels"
    ),
    ExercisePhoto(
        "SQUATS",
        "Sit your hips back, keep your chest lifted and track your knees in line with your toes. Practise without weights first.",
        "https://www.energy.fit/cdn/shop/articles/leg_workout_no_weights.jpg?v=1639065245&width=2048",
        "Energy.fit"
    ),
    ExercisePhoto(
        "PLANK",
        "Brace your stomach and keep shoulders, hips and heels aligned. Avoid letting your lower back sag.",
        "https://images.pexels.com/photos/4920466/pexels-photo-4920466.jpeg?auto=compress&cs=tinysrgb&w=1200",
        "Gustavo Fring / Pexels"
    ),
    ExercisePhoto(
        "LUNGES",
        "Step forward or backward, lower under control and keep your front knee tracking over your foot.",
        "https://images.pexels.com/photos/6455812/pexels-photo-6455812.jpeg?auto=compress&cs=tinysrgb&w=1200",
        "Julia Larson / Pexels",
        R.drawable.exercise_lunges
    ),
    ExercisePhoto(
        "MARCHING / WARM-UP",
        "Start at a comfortable pace, lift your knees gently and swing your arms naturally for 2–3 minutes.",
        "https://assets.nhs.uk/nhsuk-cms/images/NHSC_0318_marching-on-spot_1_3P2A1490.origina.width-1125.jpg",
        "NHS"
    )
)
