package vn.paytech.provider.gateway.io.evncpc;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.List;

@XmlRootElement(name = "DataSet", namespace = "http://tempuri.org/")
public class DataSet {

    private List<Khachhang> khachhangs;
    private List<HoaDon> hoaDons;
    private List<DichVuKhac> dichVuKhacs;
    private String anyTypeStatus;
    private Guarantee guarantee;

    @XmlElement(name = "Khachhang")
    public List<Khachhang> getKhachhangs() {
        return khachhangs;
    }

    public void setKhachhangs(List<Khachhang> khachhangs) {
        this.khachhangs = khachhangs;
    }

    @XmlElement(name = "HoaDon")
    public List<HoaDon> getHoaDons() {
        return hoaDons;
    }

    public void setHoaDons(List<HoaDon> hoaDons) {
        this.hoaDons = hoaDons;
    }

    @XmlElement(name = "DichVuKhac")
    public List<DichVuKhac> getDichVuKhacs() {
        return dichVuKhacs;
    }

    public void setDichVuKhacs(List<DichVuKhac> dichVuKhacs) {
        this.dichVuKhacs = dichVuKhacs;
    }
    
    public String getAnyTypeStatus() {
    	return anyTypeStatus;
    }
    
    public void setAnyTypeStatus(String anyTypeStatus) {
        this.anyTypeStatus = anyTypeStatus;
    }
    
    public Guarantee getGuarantee() {
    	return guarantee;
    }
    
    public void setGuarantee(Guarantee guarantee) {
    	this.guarantee = guarantee;
    }
}
