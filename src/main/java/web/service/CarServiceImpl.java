//package web.service;
//
//import org.springframework.stereotype.Service;
//import web.model.Car;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//public class CarServiceImpl implements CarService {
//
//    private final List<Car> cars = new ArrayList<>();
//
//    public CarServiceImpl() {
//        cars.add(new Car("KIA", "RIO", "RED", 2015));
//        cars.add(new Car("BMW", "X5", "BLACK", 2020));
//        cars.add(new Car("LADA", "2114", "BLUE", 2001));
//        cars.add(new Car("RENO", "LOGAN", "PURPLE", 2006));
//        cars.add(new Car("KIA", "RIO", "PINK", 2010));
//    }
//
//    @Override
//    public List<Car> getCars(int count) {
//        if (count >= cars.size()) {
//            return cars;
//        }
//        return cars.subList(0, count);
//    }
//}
