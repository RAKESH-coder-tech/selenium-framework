package constants;

public class Constants {

    // Page Titles
    public static final String HOME_PAGE_TITLE = "SpiceJet - Flight Booking for Domestic and International, Cheap Air Tickets";
    public static final String SEARCH_RESULTS_PAGE_TITLE = "SpiceJet - Flight Booking";

    // URLs
    public static final String BASE_URL = "https://www.spicejet.com";
    public static final String BOOKING_URL_PATTERN = "/book";
    public static final String SEARCH_URL_PATTERN = "/search";

    // Wait Times (in seconds)
    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 20;
    public static final int PAGE_LOAD_TIMEOUT = 30;

    // Radio Button Categories
    public static final String FAMILY_FRIENDS = "Family & Friends";
    public static final String SENIOR_CITIZEN = "Senior Citizen";
    public static final String UNACCOMPANIED_MINOR = "Unaccompanied Minor";
    public static final String STUDENTS = "Students";
    public static final String ARMED_FORCES = "Armed Forces";
    public static final String GOVT_EMPLOYEE = "Govt. Employee";
    public static final String SPECIAL_ASSISTANCE = "Special Assistance";

    // Expected Radio Button Count
    public static final int EXPECTED_RADIO_BUTTON_COUNT = 7;

    // Trip Types
    public static final String ONE_WAY = "one way";
    public static final String ROUND_TRIP = "round trip";

    // Default Values
    public static final int DEFAULT_ADULT_COUNT = 1;

    // Validation Messages
    public static final String CITY_SELECTION_SUCCESS = "City selection completed successfully";
    public static final String RADIO_BUTTON_VALIDATION_SUCCESS = "Radio button validation passed";
    public static final String PASSENGER_UPDATE_SUCCESS = "Passenger count updated successfully";
    public static final String NAVIGATION_SUCCESS = "Navigation to search results successful";

    // Error Messages
    public static final String CITY_SELECTION_ERROR = "Failed to select city: ";
    public static final String RADIO_BUTTON_NOT_FOUND = "Radio button not found: ";
    public static final String PASSENGER_UPDATE_ERROR = "Failed to update passenger count";
    public static final String NAVIGATION_ERROR = "Failed to navigate to search results";

    // Attribute Names
    public static final String ARIA_DISABLED = "aria-disabled";
    public static final String STYLE = "style";
    public static final String CLASS = "class";

    // Screenshot Names
    public static final String SCREENSHOT_PATH = "test-output/screenshots/";
    public static final String SCREENSHOT_FORMAT = ".png";
    public static final String SCREENSHOT_TIMESTAMP_FORMAT = "yyyy-MM-dd_HH-mm-ss";

    private Constants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}