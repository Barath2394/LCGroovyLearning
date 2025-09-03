package Com.Barath.Date

def date = Date.parse("yyyy-MM-dd", "2025-08-15")

def day = date.format("EEEE")
println(day)