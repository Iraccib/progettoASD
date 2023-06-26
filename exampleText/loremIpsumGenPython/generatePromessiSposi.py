def generatePromessiSposi(length):
    promessiSposiFile = open('promessiSposiOriginale.txt', 'r')

    if length <= 1348059:
        return promessiSposiFile.read(length)
    else:
        output = generatePromessiSposi(length - 1348059)
        output += promessiSposiFile.read()
        return output


for len in range (2000000, 2200000, 100000):

    li = generatePromessiSposi(len)
    print(li)
    open('test/promessiSposi_' + str(len) + '.txt', 'w').write(li)

    
"""
len = 10
li = generatePromessiSposi(len)
print(li)
open('test/promessiSposi_' + str(len) + '.txt', 'w').write(li)
"""