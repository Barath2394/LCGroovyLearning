package Com.Barath.Loops

Scanner sc = new Scanner(System.in)
def num = sc.nextInt()

if (num >= 90) {
    println("Grade A")
}
else if (num >= 75 && num <= 90) {
    println("Grade B")
}
else if (num >= 50 && num <= 75) {
    println("Grade C")
}
else {
    println("Fail")
}
