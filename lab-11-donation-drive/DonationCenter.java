/**
 * Donation Drive
 *
 * Name:    Duke
 * Date:    December 11, 2026
 * Purpose: Track a school's holiday donation drive. Each of the 15
 *          classrooms (numbered 1 to 15) enters how many items it donated.
 *          After each classroom, the program reports its recognition level:
 *            - 50 or more:   Holiday Hero
 *            - 25 to 49:     Community Helper
 *            - less than 25: Thanks for Helping
 *          After all 15 classrooms, the final report shows the total
 *          donations, the average per classroom (rounded down), the
 *          classroom with the most donations, how many classrooms gave
 *          25 or more, and whether the school reached its 500-item goal.
 */
void main() {

    /*
     * RUNNING TOTALS
     * These live OUTSIDE the loop so they keep their values from one
     * classroom to the next.
     *
     * maxDonation starts at Integer.MIN_VALUE, the smallest int Java has.
     * Any donation is bigger than that, so the very first classroom is
     * guaranteed to become the max. (To find a MINIMUM instead, you'd
     * start at Integer.MAX_VALUE.)
     *
     * topClassroom remembers which classroom gave maxDonation.
     */
    int totalDonations = 0;
    int classroomsWith25OrMore = 0;
    int maxDonation = Integer.MIN_VALUE;
    int topClassroom = 0;

    /*
     * A for loop is a counting loop. We know there are exactly 15
     * classrooms, so room counts from 1 to 15, and room is the classroom
     * number.
     */
    for (int room = 1; room <= 15; room++) {

        int donation = Integer.parseInt(IO.readln("Classroom " + room + ", how many items did you donate? "));

        // SUM: add this classroom's items to the running total.
        totalDonations += donation;

        /*
         * FREQUENCY
         * Count the classrooms that meet the criteria. "25 or more" means
         * 25 counts, so >= and not >.
         */
        if (donation >= 25) {
            classroomsWith25OrMore++;
        }

        /*
         * MAXIMUM
         * If this donation is bigger than the biggest so far, it becomes
         * the new max, and we remember which classroom gave it.
         *
         * On a tie, > is false (60 > 60 is false), so nothing changes.
         * The first classroom to reach the top amount is the one reported.
         */
        if (donation > maxDonation) {
            maxDonation = donation;
            topClassroom = room;
        }

        /*
         * RECOGNITION
         * Check from the top tier down. Once one branch runs, the rest are
         * skipped, so the 25 check only runs for donations under 50.
         */
        if (donation >= 50) {
            IO.println("Holiday Hero!");
        } else if (donation >= 25) {
            IO.println("Community Helper!");
        } else {
            IO.println("Thanks for Helping!");
        }
        IO.println();
    }

    /*
     * FINAL REPORT
     * room only existed inside the for loop (its scope ends at the
     * closing brace), so we use 15 directly for the average.
     *
     * Both values are ints, so this is integer division and the average
     * rounds DOWN, which is what the lab asks for: 512 / 15 = 34.
     */
    IO.println("===== Donation Drive Report =====");
    IO.println("Total donations collected: " + totalDonations);
    IO.println("Average items per classroom: " + (totalDonations / 15));
    IO.println("Classroom with the most donations: " + topClassroom + " (" + maxDonation + " items)");
    IO.println("Classrooms that donated 25 or more items: " + classroomsWith25OrMore);

    if (totalDonations >= 500) {
        IO.println("Goal reached! The school collected at least 500 items!");
    } else {
        IO.println("Goal not reached. The school needed " + (500 - totalDonations) + " more items.");
    }
}
