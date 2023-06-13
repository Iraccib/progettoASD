import requests
from bs4 import BeautifulSoup

#da 10000 byte a 100000 byte (esclusi) con un salto di 10000
for x in range(200000, 1100000, 100000):

    diff = 1

    output = ""

    while diff > 0:

        #massimo output: 100000 byte
        data = {'amount': str(x), 'what': 'bytes', 'start': 'yes', 'generate': 'Generate+Lorem+Ipsum'}
        response = requests.post("https://www.lipsum.com/feed/html", data=data)


        html = response.content.decode("utf-8")
        parsed_html = BeautifulSoup(html, 'html.parser')
        output += parsed_html.body.find('div', attrs={'id':'lipsum'}).text.strip()

        diff = x - len(output)

    print(output)
    open('test/loremIpsum_' + str(x) + '.txt', 'w').write(output[0:x])