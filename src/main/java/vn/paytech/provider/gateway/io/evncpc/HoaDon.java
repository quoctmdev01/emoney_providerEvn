package vn.paytech.provider.gateway.io.evncpc;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HoaDon {
	
	@JsonProperty("MAHD")
    private String MAHD;
	
	@JsonProperty("SOTIEN")
    private String SOTIEN;
	
	@JsonProperty("SOTIENEnc")
    private String SOTIENEnc;
	
	@JsonProperty("MOTA")
    private String MOTA;
	
	@JsonProperty("TUNGAY")
    private String TUNGAY;
	
	@JsonProperty("DENNGAY")
    private String DENNGAY;
	
	@JsonProperty("GIABIEU")
    private String GIABIEU;
	
	@JsonProperty("HOADONID")
    private String HOADONID;
	
	@JsonProperty("SOHO")
    private String SOHO;
	
	@JsonProperty("LOAI_HDON")
    private String LOAI_HDON ="TD";
}