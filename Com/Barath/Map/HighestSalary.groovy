package Com.Barath.Map

def employees = ["Raj" : 50000, "Priya" : 65000, "Kiran" : 45000, "Anu" : 70000]
def maxSalary = Integer.MIN_VALUE
def maxEmployee = ""
employees.each {k , v ->
    if (v > maxSalary) {
        maxSalary = v
        maxEmployee = k
    }
}
println maxEmployee
println maxSalary
