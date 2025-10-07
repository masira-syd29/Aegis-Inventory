import java.util.TimeZone;

public class TimezoneChecker {
    public static void main(String[] args) {
        // This gets the default timezone ID that the JVM is currently using.
        String jvmTimezone = TimeZone.getDefault().getID();

        System.out.println("=============================================");
        System.out.println("Java Virtual Machine (JVM) Default Timezone: " + jvmTimezone);
        System.out.println("=============================================");
    }
}
