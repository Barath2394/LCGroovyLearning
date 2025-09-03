package Com.Barath.Closures

def map = [
        add : {a, b -> a + b},
        sub : {a, b -> a - b},
        mul : {a, b -> a * b}
]

println(map.add(4,2))
println(map.sub(4,2))
println(map.mul(4,2))
