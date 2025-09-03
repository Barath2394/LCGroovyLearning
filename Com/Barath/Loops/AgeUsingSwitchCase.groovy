package Com.Barath.Loops

Scanner sc = new Scanner(System.in)
def num = sc.nextInt()

switch (num) {
    case 0..12:
        println("Child")
        break
    case 13..19:
        println("Teen")
        break
    case 20..59:
        println("Adult")
        break
    case 60..100:
        println("Senior")
        break
}
