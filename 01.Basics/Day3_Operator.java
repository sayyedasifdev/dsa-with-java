static void main() {

    // Arthimictic operators , + ,-, * , / || calculating two values.
    int solvedThisWeek = 25;
    int solvedLastWeek = 15;

    int total = solvedLastWeek + solvedLastWeek;
    int difference = solvedThisWeek - solvedLastWeek;
    int projected = solvedLastWeek * 4;
    int avarage = solvedThisWeek / 7;
    int reminder = solvedThisWeek % 7;
    System.out.println(total);
    System.out.println(difference);
    System.out.println(projected);
    System.out.println(avarage);
    System.out.println(reminder);

    // Relational Operator , ==, !=, > ,< , >= , <= || compararing two values
    int currentStreak = 40;
    int targetStreak = 50;

    System.out.println(currentStreak == targetStreak);
    System.out.println(currentStreak != targetStreak);
    System.out.println(currentStreak > targetStreak);
    System.out.println(currentStreak > targetStreak);
    System.out.println(currentStreak >= targetStreak);
    System.out.println(currentStreak <= targetStreak);

    // Logical Operator , && , || , ! . conditons

    boolean completedDSA = true;
    boolean completedCore = false;

    System.out.println(completedDSA && completedCore);
    System.out.println(completedDSA || completedCore);
    System.out.println(!completedCore);

    // Assignment Operator

    int ratingPoints = 100;

    ratingPoints += 20;   // ratingPoints = ratingPoints + 20
    System.out.println(ratingPoints);

    ratingPoints -= 10;  // ratingPoints = ratingPoints - 10
    System.out.println(ratingPoints);

    ratingPoints *= 2;   // ratingPoints = ratingPoints * 2
    System.out.println(ratingPoints);

    ratingPoints /= 4;   // ratingPoints = ratingPoints / 4
    System.out.println(ratingPoints);

    ratingPoints %= 30;  // ratingPoints = ratingPoints % 30
    System.out.println(ratingPoints);


    // Unary Operators ++a, a++ , --a, a--

    int activeUsers = 63;

    int prefix = ++activeUsers;
    // first inc later utilized

    int postfix = activeUsers++;
    // first utilized later inc

    System.out.println("Prefix " + prefix);
    System.out.println("postfix " + postfix);

    System.out.println(activeUsers);

}
