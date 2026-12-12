package com.oops.abstraction;

interface GPS {

	void navigate(String location);

	void getCurrentLocation();

	void calculateDistance(String source, String destination);

	void findNearbyPlaces(String location);

	void estimateArrivalTime(int distance);

}
