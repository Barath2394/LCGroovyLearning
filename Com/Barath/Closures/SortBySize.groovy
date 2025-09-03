package Com.Barath.Closures

def list = ["apple", "banana", "pear", "kiwi"]

def asc = list.clone().sort {a, b -> a.size() <=> b.size()}
def desc = list.clone().sort {a, b -> b.size() <=> a.size()}

println(asc)
println(desc)
