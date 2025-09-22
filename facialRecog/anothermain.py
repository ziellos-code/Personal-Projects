import cv2
import numpy as np

# Load the three images to compare
img1 = cv2.imread('Mukund.jpg')
img2 = cv2.imread('Akash.jpg')
img3 = cv2.imread('Dhrithi.jpg')

# Load the input video and extract features using a feature extraction algorithm
cap = cv2.VideoCapture(0) #1 = no. of cameras
cap.set(3, 328) #width
cap.set(4, 365) #height

while True:

    feature_extractor = cv2.ORB_create()
    _, frame = cap.read()
    kp_frame, des_frame = feature_extractor.detectAndCompute(frame, None)

    # Extract features for the three images
    kp1, des1 = feature_extractor.detectAndCompute(img1, None)
    kp2, des2 = feature_extractor.detectAndCompute(img2, None)
    kp3, des3 = feature_extractor.detectAndCompute(img3, None)

    # Calculate the distance between the video frame and each image using the Euclidean distance
    euclid_distance1 = np.linalg.norm(des1 - des_frame) if des1 is not None else np.inf
    euclid_distance2 = np.linalg.norm(des2 - des_frame) if des2 is not None else np.inf
    euclid_distance3 = np.linalg.norm(des3 - des_frame) if des2 is not None else np.inf
 
    # Find the image with the smallest distance
    min_distance = min(euclid_distance1, euclid_distance2, euclid_distance3)

    if min_distance == euclid_distance1:
        print("Image 1 is the best match")
    elif min_distance == euclid_distance2:
        print("Image 2 is the best match")
    else:
        print("Image 3 is the best match")

    cv2.imshow("Webcam", v)
    cv2.waitKey(1)
