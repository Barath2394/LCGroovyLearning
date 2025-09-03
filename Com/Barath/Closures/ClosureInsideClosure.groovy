package Com.Barath.Closures

def doublet = {n -> 2 * n}

def multiplier = {n -> doublet(n)}

println(multiplier(5))
