package Com.Barath.Strings

Scanner sc = new Scanner(System.in)
// By using Logic(Two-Pointers Approach)
def reverseString(String str) {
    char[] ch = str.toCharArray()
    def left = 0
    def right = ch.length - 1
    while (left < right) {
        char temp =  ch[left]
        ch[left] = ch[right]
        ch[right] = temp
        left++
        right--
    }
    return ch.toString()
}
def name = sc.next()
println reverseString(name)

// By using inBuilt methods
println(name.reverse())

