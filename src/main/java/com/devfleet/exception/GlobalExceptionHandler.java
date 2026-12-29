package com.devfleet.exception;

import com.devfleet.driver.exception.*;
import com.devfleet.fueling.exceptions.RefuelingNotFound;
import com.devfleet.maintenance.exceptions.MaintenanceNotFound;
import com.devfleet.trip.exception.RequiredField;
import com.devfleet.trip.exception.TripNotFound;
import com.devfleet.vehicle.exceptions.VehicleAlreadyExistsException;
import com.devfleet.vehicle.exceptions.VehicleNotFound;
import com.devfleet.workshop.exceptions.*;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.validation.BindException;

import java.util.Date;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CPFAlreadyExists.class)
    public ResponseEntity<ExceptionResponse> cpfAlreadyExists (CPFAlreadyExists e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.CONFLICT,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date());
        return new ResponseEntity<>(exceptionResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(CPFCannotBeChanged.class)
    public ResponseEntity<ExceptionResponse> cpfCannotBeChanged (CPFCannotBeChanged e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.UNPROCESSABLE_CONTENT,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.UNPROCESSABLE_CONTENT);
    }

    @ExceptionHandler(DifferentRegistrationNumberException.class)
    public ResponseEntity<ExceptionResponse> differentRegistrationNumberException (DifferentRegistrationNumberException e,
                                                                                   WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.CONFLICT,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DriverLicenseNumberAlreadyExists.class)
    public ResponseEntity<ExceptionResponse> driverLicenseNumberAlreadyExists (DriverLicenseNumberAlreadyExists e,
                                                                               WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.CONFLICT,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(NonExistentDriver.class)
    public ResponseEntity<ExceptionResponse> nonExistentDriver (NonExistentDriver e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RefuelingNotFound.class)
    public ResponseEntity<ExceptionResponse> refuelingNotFound (RefuelingNotFound e,
                                                                WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MaintenanceNotFound.class)
    public ResponseEntity<ExceptionResponse> maintenanceNotFound (MaintenanceNotFound e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RequiredField.class)
    public ResponseEntity<ExceptionResponse> requiredField (RequiredField e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TripNotFound.class)
    public ResponseEntity<ExceptionResponse> tripNotFound(TripNotFound e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(VehicleAlreadyExistsException.class)
    public ResponseEntity<ExceptionResponse> vehicleAlreadyExistsException(VehicleAlreadyExistsException e,
                                                                           WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.CONFLICT,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(VehicleNotFound.class)
    public ResponseEntity<ExceptionResponse> vehicleNotFound (VehicleNotFound e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CNPJAlreadyRegistered.class)
    public ResponseEntity<ExceptionResponse> cNPJAlreadyRegistered (CNPJAlreadyRegistered e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.CONFLICT,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(NameRequired.class)
    public ResponseEntity<ExceptionResponse> nameRequired (NameRequired e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NameTooLong.class)
    public ResponseEntity<ExceptionResponse> nameTooLong (NameTooLong e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PhoneOrEmailRequire.class)
    public ResponseEntity<ExceptionResponse> phoneOrEmailRequire(PhoneOrEmailRequire e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(WorkShopNotFound.class)
    public ResponseEntity<ExceptionResponse> workShopNotFound(WorkShopNotFound e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> methodArgumentNotValidException (MethodArgumentNotValidException e,
                                                                              WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ExceptionResponse> constraintViolationException (ConstraintViolationException e,
                                                                           WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ExceptionResponse> handlerMethodValidationException (HandlerMethodValidationException e,
                                                                               WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<ExceptionResponse> bindException (BindException e, WebRequest webRequest){
        ExceptionResponse exceptionResponse = new ExceptionResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                webRequest.getDescription(false),
                new Date()
        );
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

}