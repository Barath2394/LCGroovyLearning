package Com.Barath.Map

def employees = ["Raj" : 50000, "Priya" : 65000, "Kiran" : 45000, "Anu" : 70000]

def list = employees.collect {k,v -> k}
println(list)
