/**
 * Reading Club
 *
 * Name:    Duke
 * Date:    December 4, 2026
 * Purpose: Track a book club member's reading challenge. Each day the member
 *          enters how many pages they read and the format they read in
 *          (PRINT, AUDIO or READCLUB). A 0 means they didn't read that day.
 *          A negative number ends the challenge.
 *          After every day, the program reports the total pages, the number
 *          of days, the average pages per day, and the badges earned:
 *            - daily challenge: at least 20 pages
 *            - bonus daily challenge: at least 70 pages, OR at least 30
 *              pages in the READCLUB format
 */
void main() {

    /*
     * RUNNING TOTALS
     * These live OUTSIDE the loop, so they keep their values from one day
     * to the next. If we declared them inside the loop, they would start
     * over at 0 every day.
     *
     * todaysPages starts at 0 so the while condition is true the first
     * time, and the loop body gets to run.
     */
    int todaysPages = 0;
    int totalPages = 0;
    int totalDays = 0;
    int totalDailyChallenges = 0;
    int totalBonusChallenges = 0;
    String media = "";

    /*
     * WHILE LOOP (topic 2.7)
     * Each trip through the loop is one day. The loop keeps going as long
     * as the page count is 0 or more. A 0 is a real day: the member just
     * didn't read.
     */
    while (todaysPages >= 0) {

        // Ask at the TOP of the loop. This line updates the loop control
        // variable, so the loop can eventually stop.
        todaysPages = Integer.parseInt(IO.readln("Enter the number of pages read: "));

        /*
         * GUARD
         * The while condition was checked BEFORE we asked for today's
         * pages. If the member just typed a negative number, we skip the
         * report so it isn't counted as a day. Then the while condition
         * is false, and the loop ends.
         */
        if (todaysPages >= 0) {

            // No pages means no format to ask about.
            if (todaysPages > 0) {
                media = IO.readln("What format did you read? PRINT, AUDIO, READCLUB: ");
            }

            // Update the running totals. A 0-page day still counts as a day.
            totalPages += todaysPages;
            totalDays++;

            IO.println();
            IO.println("Day " + totalDays + ":");
            IO.println("Total number of pages read: " + totalPages);

            // Both values are ints, so this is integer division: the average
            // is a whole number (55 pages / 3 days = 18).
            IO.println("Average pages per day: " + (totalPages / totalDays));

            /*
             * DAILY CHALLENGE
             * "At least 20" means 20 counts, so >= and not >.
             */
            if (todaysPages >= 20) {
                totalDailyChallenges++;
                IO.println("Daily Challenge Met!");
            }
            IO.println("Number of days daily challenge is met: " + totalDailyChallenges);

            /*
             * BONUS DAILY CHALLENGE
             * Either 70 pages in any format, or 30 pages in READCLUB.
             * The && is grouped in parentheses so the 30-page rule only
             * applies to READCLUB.
             */
            if (todaysPages >= 70 || (media.equals("READCLUB") && todaysPages >= 30)) {
                totalBonusChallenges++;
                IO.println("Bonus Challenge Met!");
            }
            IO.println("Number of days you met the bonus challenge: " + totalBonusChallenges);
            IO.println();

            // Clear the format so today's answer can't carry over to a
            // 0-page day tomorrow (when we don't ask for a format).
            media = "";
        }
    }

    IO.println("Thanks for participating!");
}
