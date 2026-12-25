package com.dataanalyst.hospitalmgt.system;

import com.dataanalyst.hospitalmgt.system.patient.Patient;

public class App 
{
    public static void main( String[] args )
    {
    	HopspitalRepo hospitalRepo = new HopspitalRepo();
    	
  hospitalRepo.updatePatient(new Patient("bhajan",45, "9797672816",3566), 2); 
    
    
    }
}
