package vn.paytech.provider.gateway.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.validator.constraints.Length;
import org.springframework.beans.BeanUtils;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.vo.ProviderVO;

@Entity
@Table(schema="merchant_schema", name="provider")
@NamedQuery(name="Provider.findAll", query="SELECT c FROM Provider c")
@Getter
@Setter
public class Provider implements Serializable {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String name; 
	private String description; 
	private String bankAccount;
	@Length( max = 1024)
	private String photo;	
	private String type;
	private String address;
	private String subject;	
	private String content;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date createDate;
	@Temporal(TemporalType.TIMESTAMP)
	private Date updateDate;
	private String status;
	private boolean isTopup;
	private boolean isTopupData;
	private boolean isPartialPayment;
	

	@OneToMany(fetch = FetchType.EAGER, mappedBy = "provider", cascade = CascadeType.PERSIST)
	@JsonManagedReference
	private List<InvoiceDetailConfig> invoiceDetailConfig;
	
//	@Fetch(value = FetchMode.SUBSELECT)
//	@OneToMany(fetch = FetchType.EAGER, mappedBy = "info", cascade = CascadeType.DETACH)
//	@JsonManagedReference
//	private List<ProviderInfo> providerInfo;
	
	public Provider() {
	}

//	public Provider(MerchantRequest request) {
//		BeanUtils.copyProperties(request, this);
//	}

	public Provider(String merchantName) {
		this.name = merchantName;
	}
	
	public ProviderVO getVO() {
		ProviderVO response = new ProviderVO();
		BeanUtils.copyProperties(this, response);
//		response.setProviderInfo(this.providerInfo.stream().map(ProviderInfo::getVO).collect(Collectors.toList()));
		return response;
	}

	
	public String toString() {
		return "Merchant [" + this.name + "]";
	}
}
