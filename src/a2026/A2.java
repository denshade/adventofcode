package a2026;

public class A2 {
    public static class Track {
        String options = "roygbv";
        int currentLocation = 0;
        int distance = 0;
        public String next() {
            distance++;
            return options.charAt(++currentLocation % options.length()) + "";
        }
        public String current() {
            return options.charAt(currentLocation % options.length()) + "";
        }
    }

    public static class Robot {
        public long doProgram(String program) {
            var track = new Track();
            for (int index = 0; index < program.length(); index++) {
                var currentTarget = program.charAt(index) + "";
                if (currentTarget.equals(track.current())) {
                    track.next();
                }
                while(!track.next().equals(currentTarget)) {
                }
            }
            return track.distance;
        }
    }
}
