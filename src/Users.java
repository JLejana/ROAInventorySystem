/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Ian
 */
public class Users {
    private String Orno;
    private String Orname;
    private String Orclassification;
    private String Ordateapp;
    private String OrYear;
    private String Type;
    
    
    public Users(String Sorno,String Sorname,String Sorclass,String Sordateapp,String Soryear,String Stype)
    {
        this.Orno = Sorno;
        this.Orname = Sorname;
        this.Orclassification = Sorclass;
        this.Ordateapp = Sordateapp;
        this.OrYear = Soryear;
        this.Type = Stype;
    }
    
    public String getorno()
    {
        return Orno;
    }
    
    public String getorname()
    {
        return Orname;
    }
    
    public String getorclass()
    {
        return Orclassification;
    }
    
    public String getordateapp()
    {
        return Ordateapp;
    }
    
    public String getyear()
    {
        return OrYear;
    }
    
    public String gettype()
    {
        return Type;
    }
}
