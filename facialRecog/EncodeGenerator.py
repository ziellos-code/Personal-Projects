import cv2
import face_recognition
import pickle
import os

#Importing student images
folderPath = 'Images'
pathList = os.listdir(folderPath)

imgList = []
suspectIds = []
for path in pathList:
    imgList.append(cv2.imread(os.path.join(folderPath,path))) #creating list of the mode images
    print(os.path.splitext(path)[0]) #Splitting the path into name and extension and printing only name
    suspectIds.append(os.path.splitext(path)[0]) #adding all the suspects
print(suspectIds)

def findEncodings(imagesList):
    encodeList = []
    for img in imagesList:
        img = cv2.cvtColor(img, cv2.COLOR_BGR2RGB) #converting colour code from BGR to RGB
        encode = face_recognition.face_encodings(img)
        encodeList.append(encode)
    return encodeList

print("Encoding started")
encodeListKnown = findEncodings(imgList)
encodeListKnownWithIds = [encodeListKnown, suspectIds]
print("Encoding complete")

#print(encodeListKnown) #just to see if it works

#creating a pickle file and dumping the relevant list into it
file = open("Encode.p", "wb")
pickle.dump(encodeListKnownWithIds, file)
file.close()
print("File saved")
