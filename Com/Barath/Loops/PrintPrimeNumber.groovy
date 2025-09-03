package Com.Barath.Loops

boolean isPrime(def num) {
    def count = 0;
    for (def i = 1; i <= num; i++) {
        if (num % i == 0) count++
    }
    return count == 2;
}

for (def i = 1; i <= 10; i++) {
    if (isPrime(i)) {
        print(i + " ")
    }
}
