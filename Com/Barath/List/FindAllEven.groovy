package Com.Barath.List

def nums = [3,6,2,9,5,8]

def evenNums = nums.findAll{it  -> it % 2 == 0}
println evenNums
