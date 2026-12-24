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

    @Test(priority = 1)
    public void set_and_get_nama_returns_correct_name() {
        karyawan.getNama("John Doe");
        Assert.assertEquals(karyawan.setNama(), "John Doe");
    }

    @Test(priority = 2)
    public void set_and_get_jabatan_returns_correct_position() {
        karyawan.getJabatan("Manager");
        Assert.assertEquals(karyawan.setJabatan(), "Manager");
    }

    @Test(priority = 3)
    public void set_salary_stores_valid_salary() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.getSalary(), 5000.0);
    }

    @Test(priority = 4)
    public void calculate_annual_salary_returns_twelve_times_monthly_salary() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.calculateAnnualSalary(), 60000.0);
    }

    // TEST GAGAL / NEGATIF: Menguji input gaji negatif agar melempar
    // IllegalArgumentException
    @Test(priority = 5, expectedExceptions = IllegalArgumentException.class)
    public void set_salary_throws_exception_for_negative_salary() {
        karyawan.setSalary(-1000.0);
    }

    @Test(priority = 6)
    public void calculate_tax_returns_correct_tax_amount() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.calculateTax(), 500.0);
    }

}
