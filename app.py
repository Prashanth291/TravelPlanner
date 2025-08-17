# Dijkstra Algo Here..

from collections import deque


edges = []
n = int(input("Enter Number of Nodes:"))
elen = int(input("Enter Number of Edges:"))
for _ in range(elen):
    u = int(input())
    v = int(input())
    d = int(input())
    factor = int(input())
    edges.append([u,v,d,factor])

adj = []
for _ in range(n):
    adj.append([])

for edge in edges:
    adj[edge[0]].append(edge[1:])
    adj[edge[1]].append([edge[0],edge[2],edge[3]])



