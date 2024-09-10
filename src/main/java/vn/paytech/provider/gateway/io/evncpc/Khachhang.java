package vn.paytech.provider.gateway.io.evncpc;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Khachhang {
	@JsonProperty("MAKH")
    private String MAKH;
	
	@JsonProperty("TENKH")
    private String TENKH;
	
	@JsonProperty("DIACHIKH")
    private String DIACHIKH;
	
	@JsonProperty("MADL")
    private String MADL;
	
	@JsonProperty("MASOTHUEKH")
    private String MASOTHUEKH;
	
	@JsonProperty("PHIEN")
    private String PHIEN;
	
	@JsonProperty("SOGHICSCMIS")
    private String SOGHICSCMIS;
    
	@JsonProperty("DANHSO")
	private String DANHSO;
	
	@JsonProperty("SOCONGTO")
    private String SOCONGTO;
	
	@JsonProperty("NGANHNGHE")
    private String NGANHNGHE;
	
	@JsonProperty("DIENTHOAI")
    private String DIENTHOAI;
}
