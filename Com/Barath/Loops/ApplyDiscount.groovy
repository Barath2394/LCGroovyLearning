package Com.Barath.Loops

def listOfPrice = [100, 200, 300]

def updatedList = listOfPrice.collect{it ->
    it > 150 ? it - (it * 0.10) : it - (it * 0.05)
}

println(updatedList)
