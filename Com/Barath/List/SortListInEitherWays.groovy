package Com.Barath.List

def nums = [3,6,2,9,5,8]

println nums.sort {a,b -> a <=> b}
println nums.sort {a,b -> b <=> a}
