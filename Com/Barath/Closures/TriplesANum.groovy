package Com.Barath.Closures
def list = [1, 2, 3]

def triple = {inputList -> inputList.collect{it * 3}}

def process(list, closure) {
    return closure(list)
}

println(process(list, triple))
