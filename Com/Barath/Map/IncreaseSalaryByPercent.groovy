package Com.Barath.Map

def employees = ["Raj" : 50000, "Priya" : 65000, "Kiran" : 45000, "Anu" : 70000]

employees.each {name, salary ->
    employees[name] = salary + (salary * 0.10)
}
employees.each {name, salary ->
    println salary
}
