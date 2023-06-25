def generateLoremIpsum(length):

    tempFile = open('loremIpsum.txt', 'r')

    if length <= 10000000:
        return tempFile.read(length)
    else:
        output = generateLoremIpsum(length - 10000000)
        output += tempFile.read()
        return output
    
def generatePromessiSposi(length):
    promessiSposiFile = open('promessiSposi.txt', 'r')

    if length <= 1348059:
        return promessiSposiFile.read(length)
    else:
        output = generatePromessiSposi(length - 1348059)
        output += promessiSposiFile.read()
        return output

i = 1
while i <= 100000000:
    for len in range (1, 10, 1):

        li = generateLoremIpsum(len * i)
        #print(li)
        open('res/' + str(len * i) + '_2.txt', 'w').write(li)

    i *= 10