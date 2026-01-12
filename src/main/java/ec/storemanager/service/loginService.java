package ec.storemanager.service;

import ec.storemanager.utils.GenericException;

public interface loginService {
    public String generateToken(String user) throws GenericException;
}
