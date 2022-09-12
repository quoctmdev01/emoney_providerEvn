package vn.paytech.provider.gateway.vo;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;

@Getter
@Setter
public class ProviderVO {

	private int id;
	private String name;
	private String description;
	private String bankAccount;
	private String type;
	private String address;
	private String content;
	private String subject;
	@Length(max = 1024)
	private String photo;
	private VO status;
	protected Date createDate;
	protected Date updateDate;
//	private List<ProviderInfoVO> providerInfo;

	public ProviderVO(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public ProviderVO() {
	}

	@JsonIgnore
	public String getSubjectWithDate() {
		try {
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.DAY_OF_MONTH, -1);
			if (Utils.isEmpty(this.subject)) {
				return "";
			}
			return String.format(this.subject, DateUtils.getDateYesterday());
		} catch (Exception e) {
			// TODO: handle exception
			return "";
		}
	}
	
	@JsonIgnore
	public String getContentWithParams(String[] params) {
		String format = String.format(this.content, params);
		return format;
	}

}
