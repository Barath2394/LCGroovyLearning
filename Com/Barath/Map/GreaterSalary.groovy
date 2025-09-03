package Com.Barath.Map

def employees = ["Raj" : 50000, "Priya" : 65000, "Kiran" : 45000, "Anu" : 70000]
def higherSalaryEmp = employees.findAll {k , v -> v > 50000}
println higherSalaryEmp.keySet()
