package Com.Barath.Strings

Scanner sc = new Scanner(System.in)

// By using Logic
def replaceSpace(String str) {
    char[] ch = str.toCharArray()
    for (def i = 0; i < str.length(); i++) {
        if (ch[i] == ' ') ch[i] = '_'
    }
    return ch.toString()
}

String str = sc.nextLine()
println replaceSpace(str)
// By using inBuilt methods
str = str.replace(' ', '_')
println replaceSpace(str)