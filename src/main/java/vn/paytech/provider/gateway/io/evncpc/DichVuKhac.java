package vn.paytech.provider.gateway.io.evncpc;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DichVuKhac {
	
	@JsonProperty("MADL")
    private String MADL;
	
	@JsonProperty("HOADONID")
    private String HOADONID;
	
	@JsonProperty("LOAI_HDON")
    private String LOAI_HDON;
	
	@JsonProperty("TEN_LOAI_HDON")
    private String TEN_LOAI_HDON;
	
	@JsonProperty("NGAY_PSINH")
    private String NGAY_PSINH;
	
	@JsonProperty("SO_TIEN")
    private String SO_TIEN;
	
	@JsonProperty("SOTIENEnc")
    private String SOTIENEnc;
}