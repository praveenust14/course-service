import java.util.List;
import java.util.Optional;

/*
 * SeatReport: free seats for a list of requested course codes.
 * A standalone program. Run it from the project folder with:  java debug/SeatReport.java
 *
 * Rule: for every requested course that exists and is active, add its free seats (seats - enrolled).
 *       A requested code that does not exist is skipped and counted.
 */
public class SeatReport {
    static final String SESSION_TOKEN = "UST-8560DDDE";
    static final long EXPECTED_FREE_SEATS = 10;
    static final long EXPECTED_UNKNOWN_CODES = 2;

    record Course(String code, String category, int seats, int enrolled, boolean active) { }

    static final List<Course> COURSES = List.of(
            new Course("CN-101", "Arts", 20, 19, true),
            new Course("CN-102", "Cooking", 14, 13, false),
            new Course("CN-103", "Fitness", 12, 0, true),
            new Course("CN-104", "Languages", 24, 22, true),
            new Course("CN-105", "Arts", 22, 22, true),
            new Course("CN-106", "Cooking", 17, 16, true),
            new Course("CN-107", "Fitness", 23, 18, false),
            new Course("CN-108", "Languages", 20, 10, false),
            new Course("CN-109", "Arts", 29, 27, true),
            new Course("CN-110", "Cooking", 29, 29, false),
            new Course("CN-111", "Fitness", 11, 9, true),
            new Course("CN-112", "Languages", 11, 4, true)
    );

    static final List<String> REQUESTED_CODES = List.of("CN-101", "CN-934", "CN-111", "CN-108", "CN-112", "CN-961");

    static Optional<Course> findByCode(String code) {
        return COURSES.stream()
                .filter(course -> course.code().equals(code))
                .findFirst();
    }

    static long calcFreeSeats(List<String> codes) {
        return codes.stream()
                .map(code -> findByCode(code).get())
                .mapToLong(course -> course.seats() - course.enrolled())
                .sum();
    }

    static long countUnknownCodes(List<String> codes) {
        return codes.stream()
                .filter(code -> COURSES.stream().noneMatch(course -> course.code().equals(code)))
                .count();
    }

    public static void main(String[] args) {
        System.out.println("SESSION_TOKEN=" + SESSION_TOKEN);
        long freeSeats = calcFreeSeats(REQUESTED_CODES);
        long unknownCodes = countUnknownCodes(REQUESTED_CODES);
        System.out.println("RESULT_FREE_SEATS=" + freeSeats);
        System.out.println("RESULT_UNKNOWN_CODES=" + unknownCodes);
        boolean correct = freeSeats == EXPECTED_FREE_SEATS && unknownCodes == EXPECTED_UNKNOWN_CODES;
        System.out.println(correct ? "CHECK=PASS" : "CHECK=FAIL expected free seats " + EXPECTED_FREE_SEATS + " and unknown codes " + EXPECTED_UNKNOWN_CODES);
    }
}
