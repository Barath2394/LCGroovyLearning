package Com.Barath.Date

def today = new Date()

def past = Date.parse("yyyy-MM-dd", "2025-01-01")
def diff = today - past

println(diff)
