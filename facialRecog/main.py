import cv2
import os
import pickle
import face_recognition
import numpy as np
import dlib
from scipy.spatial.distance import euclidean

cap = cv2.VideoCapture(0) #1 = no. of cameras
cap.set(3, 328) #width
cap.set(4, 365) #height

imgbackground = cv2.imread("Resources/background.jpg")

#Importing modes into a list
folderModePath = 'Resources/Modes'
modePathList = os.listdir(folderModePath)
imgModeList = []
for path in modePathList:
    imgModeList.append(cv2.imread(os.path.join(folderModePath,path))) #creating list of the mode images
#print(modePathList)


#Loading the encoding file
print("Loading encoded file...")
file = open('Encode.p', 'rb')
encodeListKnownWithIds = pickle.load(file)
file.close()
encodeListKnown, suspectIds = encodeListKnownWithIds #separating the suspect photos and ids
print(suspectIds)
print("Encoded file loaded")

while True:
    success, image = cap.read()

    imgS = cv2.resize(image, (0,0), None, 0.25, 0.25)
    imgS = cv2.cvtColor(imgS, cv2.COLOR_BGR2RGB)

    faceCurFrame = face_recognition.face_locations(imgS) #detecting face
    encodeCurFrame = face_recognition.face_encodings(imgS, faceCurFrame) #encoding live image

    imgbackground[100: 100+240, 10: 10+320] = image
    imgbackground[100: 100+365, 750: 750+328] = imgModeList[0]
    sum = 0
    vidEncodings = face_recognition.face_encodings(image)
        
    euclidean_distances = []
    
    for encodeFace, faceLoc in zip(encodeCurFrame, faceCurFrame): #comparing live images with stored
        matches = face_recognition.compare_faces(encodeListKnown,encodeFace)
        faceDis = face_recognition.face_distance(encodeListKnown,encodeFace) #lower the face distance, better the match
        
        #score = np.linalg.norm(imgS - np.array(faceDis), axis=1)
        euclidean_distance = np.linalg.norm(faceDis)
        #print(euclidean_distance)
        #print("matches",matches)
        print(euclidean_distance)
        #scores.append(score)
        euclidean_distances.append(euclidean_distance)

    #np.save('img_repr.npy', faceDis)
    #print(euclidean_distances)
    #matchIndex = np.argmin(euclidean_distances)
    #print("matchIndex" ,matchIndex)


    cv2.imshow("Face", imgbackground)
    #cv2.imshow("Webcam", image)
    cv2.waitKey(1)   