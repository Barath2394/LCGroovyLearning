package Com.Barath.Strings

Scanner sc = new Scanner(System.in)

def countVowels(String str) {
    def count = 0
    for (char c : str.toCharArray()) {
        if (isVowel(c)) count++;
    }
    return count
}
boolean isVowel(char c) {
    return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
       ||  c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U'
}

String str = sc.next()
println countVowels(str)