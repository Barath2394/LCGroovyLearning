package Com.Barath.Closures

def prices = [100, 200, 300]
def discount = {price, rate -> price * (1 - rate)}
def discountedPrices = prices.collect{it ->
    discount(it, 0.1)
}

println(discountedPrices)


