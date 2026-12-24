package id.co.juaracoding.testng;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import id.co.juaracoding.util.Karyawan;

public class KaryawanTest {

     Karyawan karyawan;

    @BeforeClass
    public void setUp() {
        karyawan = new Karyawan();
    }

    @Test (priority = 1)
    public void testSetAndGetNama() {
        karyawan.getNama("John Doe");
        Assert.assertEquals(karyawan.setNama(), "John Doe");
    }

    @Test (priority = 2)
    public void testSetAndGetJabatan() {
        karyawan.getJabatan("Manager");
        Assert.assertEquals(karyawan.setJabatan(), "Manager");
    }
    
    @Test (priority = 3)
    public void testsetsalary() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.getSalary(), 5000.0);
    }

    @Test (priority = 4)
    public void testcalculateSalary() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.calculateAnnualSalary(), 60000.0);
    }

    @Test (priority = 5, expectedExceptions = IllegalArgumentException.class)
    public void testSetNegativeSalary() {
        karyawan.setSalary(-1000.0);
    }

    @Test (priority = 6)
    public void testcalculateTax() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.calculateTax(), 500.0);
    }

}
