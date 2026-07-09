import socket
server = socket.socket()
server.connect(('192.168.0.102', 1234)) 
server.send('disconnect'.encode()) 
print (server.recv(1024).decode()) 
server.close() 
