package com.firstspringbootapp.hospital_management;


import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

HashMap<Integer,Doctor>doctorDB=new HashMap<>();


    @PostMapping("/add")
    public String addDoctor(@RequestBody Doctor doctor){
    int doctorId=doctor.getDoctorId();
     doctorDB.put(doctorId,doctor);

    return "Doctor added successfully";
}


@GetMapping("/getAllDoctors")
    public HashMap<Integer,Doctor>getAllDoctors(){
        return doctorDB;
}

@GetMapping("/getById/{doctorid}")
    public Doctor getDoctorById(@PathVariable("doctorid")int doctorId){
        Doctor doctor =doctorDB.get(doctorId);
        return doctor;
}

}

