import requests
from bs4 import BeautifulSoup

def generateLoremIpsum(length):

    if length <= 100000:
        #massimo output: 100000 byte
        data = {'amount': str(length), 'what': 'bytes', 'start': 'yes', 'generate': 'Generate+Lorem+Ipsum'}
        response = requests.post("https://www.lipsum.com/feed/html", data=data)

        html = response.content.decode("utf-8")
        parsed_html = BeautifulSoup(html, 'html.parser')
        return parsed_html.body.find('div', attrs={'id':'lipsum'}).text.strip()

    else:
        #massimo output: 100000 byte
        data = {'amount': str(100000), 'what': 'bytes', 'start': 'yes', 'generate': 'Generate+Lorem+Ipsum'}
        response = requests.post("https://www.lipsum.com/feed/html", data=data)

        html = response.content.decode("utf-8")
        parsed_html = BeautifulSoup(html, 'html.parser')
        output = generateLoremIpsum(length - 100000)
        output += parsed_html.body.find('div', attrs={'id':'lipsum'}).text.strip()
        return output

"""
for len in range (1000000, 2200000, 1000000):

    li = generateLoremIpsum(len)
    #print(li)
    open('test/loremIpsum_' + str(len) + '.txt', 'w').write(li)
"""

len = 2100000
li = generateLoremIpsum(len)
#print(li)
open('test/loremIpsum_' + str(len) + '.txt', 'w').write(li)