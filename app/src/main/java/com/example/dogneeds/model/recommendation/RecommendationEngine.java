package com.example.dogneeds.model.recommendation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.dogneeds.model.dog.Dog;
import com.example.dogneeds.model.routine.CareLog;
import com.example.dogneeds.model.routine.RoutineTaskType;
import com.example.dogneeds.model.walk.WalkSession;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Engine that evaluates a {@link Dog}'s profile along with recent {@link CareLog} entries
 * and recent {@link WalkSession} history to synthesize actionable care, feeding, and exercise recommendations.
 */
public class RecommendationEngine {

    /**
     * Generates a list of practical recommendations tailored to the provided dog and activity history.
     *
     * @param dog         The target {@link Dog} profile.
     * @param recentLogs  List of recent {@link CareLog} entries (e.g. from the past 7 days).
     * @param recentWalks List of recent {@link WalkSession} entries (e.g. from the past 7 days).
     * @return List of generated {@link Recommendation} items.
     */
    @NonNull
    public List<Recommendation> generateRecommendations(@NonNull Dog dog,
                                                        @Nullable List<CareLog> recentLogs,
                                                        @Nullable List<WalkSession> recentWalks) {
        List<Recommendation> recommendations = new ArrayList<>();
        long now = System.currentTimeMillis();

        List<CareLog> safeLogs = recentLogs != null ? recentLogs : new ArrayList<>();
        List<WalkSession> safeWalks = recentWalks != null ? recentWalks : new ArrayList<>();

        // 1. Exercise analysis
        evaluateExercise(dog, safeWalks, recommendations, now);

        // 2. Feeding analysis
        evaluateFeeding(dog, safeLogs, recommendations, now);

        // 3. Life Stage specific recommendations (Puppy / Senior)
        evaluateLifeStage(dog, recommendations, now);

        // 4. Grooming & Medication maintenance check
        evaluateGroomingAndMedication(dog, safeLogs, recommendations, now);

        return recommendations;
    }

    private void evaluateExercise(@NonNull Dog dog, @NonNull List<WalkSession> recentWalks,
                                  @NonNull List<Recommendation> output, long now) {
        long totalWalkDurationSeconds = 0;
        double totalDistanceMeters = 0.0;

        for (WalkSession walk : recentWalks) {
            totalWalkDurationSeconds += walk.getDurationSeconds();
            totalDistanceMeters += walk.getDistanceMeters();
        }

        long totalWalkMinutes = totalWalkDurationSeconds / 60;
        int targetDailyMinutes = dog.getRecommendedDailyWalkMinutes();
        int expectedWeeklyMinutes = targetDailyMinutes * 7;

        if (totalWalkMinutes < (expectedWeeklyMinutes * 0.6)) { // Less than 60% of recommended activity
            output.add(new Recommendation(
                    UUID.randomUUID().toString(),
                    dog.getId(),
                    "Increase Daily Exercise",
                    "Target at least " + targetDailyMinutes + " minutes of walk daily for " + dog.getName() + ".",
                    dog.getName() + " has logged only " + totalWalkMinutes + " minutes of activity recently (target: " + expectedWeeklyMinutes + " mins/week).",
                    "EXERCISE",
                    false,
                    now
            ));
        } else if (totalWalkMinutes >= expectedWeeklyMinutes) {
            output.add(new Recommendation(
                    UUID.randomUUID().toString(),
                    dog.getId(),
                    "Great Exercise Routine!",
                    dog.getName() + " is staying active! Total distance covered: " + String.format(java.util.Locale.US, "%.1f", totalDistanceMeters / 1000.0) + " km.",
                    "Exercise target met (" + totalWalkMinutes + " minutes logged recently).",
                    "EXERCISE",
                    false,
                    now
            ));
        }
    }

    private void evaluateFeeding(@NonNull Dog dog, @NonNull List<CareLog> recentLogs,
                                 @NonNull List<Recommendation> output, long now) {
        double recommendedCalories = dog.getRecommendedDailyCalories();
        int feedingCount = 0;

        for (CareLog log : recentLogs) {
            if (log.getTitle().toLowerCase().contains("feed") ||
                    log.getTitle().toLowerCase().contains("food") ||
                    log.getTitle().toLowerCase().contains("meal")) {
                feedingCount++;
            }
        }

        if (feedingCount == 0) {
            output.add(new Recommendation(
                    UUID.randomUUID().toString(),
                    dog.getId(),
                    "Calorie & Feeding Guidance",
                    "Recommended daily intake for " + dog.getName() + " (" + dog.getWeightKg() + " kg, " + dog.getActivityLevel() + " activity) is ~" + (int) recommendedCalories + " kcal.",
                    "No recent feeding logs recorded. Establishing regular meal logging helps ensure balanced nutrition.",
                    "FEEDING",
                    false,
                    now
            ));
        }
    }

    private void evaluateLifeStage(@NonNull Dog dog, @NonNull List<Recommendation> output, long now) {
        if (dog.isPuppy()) {
            output.add(new Recommendation(
                    UUID.randomUUID().toString(),
                    dog.getId(),
                    "Puppy Care & Socialization",
                    "Ensure " + dog.getName() + " receives frequent small meals (3-4 times daily) and short, positive training sessions.",
                    dog.getName() + " is currently " + dog.getAgeMonths() + " months old (puppy stage).",
                    "PUPPY_CARE",
                    false,
                    now
            ));
        } else if (dog.isSenior()) {
            output.add(new Recommendation(
                    UUID.randomUUID().toString(),
                    dog.getId(),
                    "Senior Dog Wellness",
                    "Consider joint support supplements, low-impact walks, and biannual vet checkups for " + dog.getName() + ".",
                    dog.getName() + " is " + (dog.getAgeMonths() / 12) + " years old (senior stage).",
                    "SENIOR_CARE",
                    false,
                    now
            ));
        }
    }

    private void evaluateGroomingAndMedication(@NonNull Dog dog, @NonNull List<CareLog> recentLogs,
                                               @NonNull List<Recommendation> output, long now) {
        boolean hasGroomingLog = false;

        for (CareLog log : recentLogs) {
            if (log.getTitle().toLowerCase().contains("groom") ||
                    log.getTitle().toLowerCase().contains("brush") ||
                    log.getTitle().toLowerCase().contains("bath")) {
                hasGroomingLog = true;
                break;
            }
        }

        if (!hasGroomingLog) {
            output.add(new Recommendation(
                    UUID.randomUUID().toString(),
                    dog.getId(),
                    "Grooming & Coat Maintenance",
                    "Schedule regular coat brushing or grooming to promote skin health for " + dog.getBreed() + ".",
                    "No grooming activities recorded in recent logs.",
                    "GROOMING",
                    false,
                    now
            ));
        }
    }
}
