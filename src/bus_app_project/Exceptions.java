package bus_app_project;

// Keep these as package-private classes (no public modifier) inside one file
class InvalidBrandnameException extends RuntimeException {
@Override
public String getMessage() {
return "Invalid Brand Name";
}
}

class InvalidTravelAgencyException extends RuntimeException {
@Override
public String getMessage() {
return "Invalid Travel Agency";
}
}

class InvalidBusTypeException extends RuntimeException {
@Override
public String getMessage() {
return "Invalid Bus Type";
}
}

class InvalidAverageSpeedException extends RuntimeException {
@Override
public String getMessage() {
return "Invalid Average Speed Range";
}
}

class InvalidTotalDistanceException extends RuntimeException {
@Override
public String getMessage() {
return "Invalid Total Distance Range";
}
}
