package abstraction;

public class Abstract_Defination_Uses {

}

//Why do we use an abstract class when in reality it does not have any implementation of its own?
//Along with the answer to the above question, we will also illustrate how to use an abstract class in the example that follows.
//Let’s consider an example of Vehicles. We know that Vehicles can be of many types. We can have Cars, Scooters, bikes, mopeds, buses, etc. Though there are many types of vehicles, they have some properties or attributes that are common to all the vehicles irrespective of their types.
//For example, each vehicle has a model, chassis number, color, etc. Each of them has functions like start, stop, accelerate, brake, etc. Now each vehicle will have the above properties and methods that are common to the others as well. At the same time as a vehicle user, we might not be interested in some aspects.
//For example, if a person is driving a car, what he/she will be interested in is just to start and stop the vehicle or accelerate or brake the vehicle. He/she will not be interested in knowing how the vehicle starts or stop. We are only interested in the abstract working of the functions and not in their details.
//Now if we want to represent the above example system into a software application, then how do we design it? First of all, we will implement some abstraction. Now, we know that some functions are common but depending on each model the implementation of these functions will be different.
//To begin with, we declare an abstract class “Vehicle”.

//So we will have an abstract class Vehicle and there will be a concrete class representing each model of the vehicle. For illustration purposes, we have used only three models i.e. car, bike, and scooter.

//So we will have a Vehicle abstract class and three classes Car, Bike, and Scooter. Each of these classes will extend the Vehicle class and override each of the abstract methods.
//Thus in general, whenever we have to represent such a system that has common methods or operations to represent, then to present only the outer perspective to the user, we go for abstraction. As a result, we take out the common methods and represent them as abstract methods and collect these abstract methods in a common abstract class.
//Once we have the outline of a system represented as an abstract class and the operations as abstract methods, we can then derive any number of classes from the given abstract class and override the abstract methods to implement these operations for each class.
//This way it becomes useful to design a system.
