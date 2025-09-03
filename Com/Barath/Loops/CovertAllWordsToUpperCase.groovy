package Com.Barath.Loops

def str = ["groovy", "java", "python", "javascript"]

def list = str.collect{it -> it.toUpperCase()}
println(list)
