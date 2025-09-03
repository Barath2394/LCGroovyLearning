package Com.Barath.Closures

def list = [1, 2, 3, 4]

def doubledList = list.collect{it -> it * 2}
println(doubledList)
