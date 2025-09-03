package Com.Barath.Closures

def list = [1, 2, 3, 4, 5, 6]

def evenNum = list.findAll{it -> it % 2 == 0}
println(evenNum)
