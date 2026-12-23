static void main() {
    // IF conditions

    int dailyParactice = 12;

    if(dailyParactice >=10){
    System.out.println("Good Consistency");
    }

    int age = 20;

    if(age>=18){
      
    System.out.println("you are elible to vote");
    }

    // IF-ELSE condtions

    int score = 32;

    if(score>=50){
    System.out.println("Pass");
    }else {
    System.out.println("Fail");
    }

    int Age = 20;

    if (Age >= 18) {
    System.out.println("eligible vote");
    } else {
    System.out.println("cannot vote");
    }

    int accuracy = 94;

    if(accuracy >=90){
    System.out.println("Excellent");
    }else if (accuracy >=75){
    System.out.println("Good");
    }else if (accuracy >=60){
    System.out.println("Avarage");
    }else{
    System.out.println("Need to Improvement");
    }

    int day = 3;

    if(day == 1){
    System.out.println("Monday");
    }else if (day == 2){
    System.out.println("Tuesday");
    }
    else if (day == 3){
    System.out.println("Wednesday");
    }
    else if (day == 4){
    System.out.println("thursday");
    }
    else if (day == 5){
    System.out.println("friday");
    }
    else if (day == 6){
    System.out.println("satureday");
    }
    else if (day == 7){
    System.out.println("sunday");
    }

    // nested if else condtion

    boolean hasSubscription = true;
    int solvedProblems = 140;

    if(hasSubscription){
    if(solvedProblems >=180){
    System.out.println("Unlock to advanced Sheet");
    }else {
    System.out.println("practice more problems");
    }
    }else{
    System.out.println("Upgrade to premium");
    }

    // Ternary condtion

    int streakDays = 35;
    String status = (streakDays >=30 ) ? "Consistency" : "irregular";

    System.out.println(status);

    // Switch condition

    int DAY = 3;
    switch (DAY) {
        case 1:
            System.out.println("Mon");
            break;

        case 2:
            System.out.println("Tues");
            break;
         case 3:
            System.out.println("Wed");
            break;
         case 4:
            System.out.println("Thu");
            break;
         case 5:
            System.out.println("fri");
            break;
         case 6:
            System.out.println("sat");
            break;
         case 7:
            System.out.println("sun");
            break;

        default :
        System.out.println("Sun");
        break;
        
    }
}