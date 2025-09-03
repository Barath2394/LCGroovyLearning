package Com.Barath.Loops

def str = ["groovy", "java", "python", "javascript"]

def filterWords = str.findAll {it -> it.startsWith('j')}
println(filterWords)
