def generatePromessiSposi(length):
    promessiSposiFile = open('promessiSposiOriginale.txt', 'r')

    if length <= 1348059:
        return promessiSposiFile.read(length)
    else:
        output = generatePromessiSposi(length - 1000000)
        output += promessiSposiFile.read()
        return output
    
def generateLoremIpsum(length):
    loremIpsumFile = open('loremIpsumOriginale.txt', 'r')

    if length <= 1009786:
        return loremIpsumFile.read(length)
    else:
        output = generateLoremIpsum(length - 1009786)
        output += loremIpsumFile.read()
        return output


i = 1000000
while i <= 100000000:

    for j in range (1, 10, 1):

        li = generatePromessiSposi(j * i)
        #print(li)
        open('res/' + str(j * i) + '_3.txt', 'w').write(li)

    i *= 10
"""

len = 1000000
li = generatePromessiSposi(1000000)
print(li)
open('res/' + str(len) + '_3.txt', 'w').write(li)
"""