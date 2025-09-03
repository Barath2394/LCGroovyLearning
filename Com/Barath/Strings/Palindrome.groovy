package Com.Barath.Strings

Scanner sc = new Scanner(System.in)

boolean isPalindrome(String str) {
    def left = 0
    def right = str.length() - 1;
    while (left < right) {
        if (str.charAt(left) != str.charAt(right)) {
            return false
        }
        left++
        right--
    }
    return true
}

String str = sc.next()
println isPalindrome(str)
