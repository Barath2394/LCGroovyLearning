package Com.Barath.Loops

def str = ["groovy", "java", "python", "javascript"]
def lenList = str.collect{it -> it.length()}
print(lenList)
