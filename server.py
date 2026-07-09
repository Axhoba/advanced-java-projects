import socket
server = socket.socket(socket.AF_INET,socket.SOCK_STREAM)
print("Socket Successfully Created")

ip=socket.gethostbyname(socket.gethostname())
print (ip) 

port = 1234 
address=(ip, port)
server.bind(address)

server.listen(1)
print ("[*] Started Listening on" ,ip, ":" ,port)

client, addr = server.accept()
print ("[*] Got a Connection from " ,addr[0], ":" ,addr[1])
while True:
 data = client.recv(1024)
 print ("[*] Received" ,data, "from the client")
 myStr = data.decode()
 print ("Processing data")
 if(myStr == 'Hello Server'):
   print("Processing done.\n[*] Reply Sent") 
   client.send("Welcome".encode()) 
 elif(myStr == 'disconnect'):
   client.send("Goodbye Client".encode()) 
 else:
    client.send('Invalid data'.encode()) 
    print("Processing done: Invalid data.\n [*] Reply sent")
 break
client.close()

