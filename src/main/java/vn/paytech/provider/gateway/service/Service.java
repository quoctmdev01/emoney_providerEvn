package vn.paytech.provider.gateway.service;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.beans.BeanUtils;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.vo.ServiceVO;

@Entity
@Table(schema = "merchant_schema", name = "service")
@NamedQuery(name = "Service.findAll", query = "SELECT c FROM Service c")
@Getter
@Setter
public class Service implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

//	@ManyToOne(cascade= CascadeType.DETACH)
//    @JoinColumn(name = "provider_id")
//	private Provider provider;
	
	private String code;
	
	private String name;
	
	private String description;
	
	private String photo;

	private String status;

	@Temporal(TemporalType.TIMESTAMP)
	private Date createDate;
	@Temporal(TemporalType.TIMESTAMP)
	private Date updateDate;

	public Service() {
	}
	
	public Service(String code) {
		this.code = code;
	}

//	public Service(ServiceRequest request) {
//		BeanUtils.copyProperties(request, this);
//		
//	}

	
	

	public ServiceVO getVO() {
		ServiceVO response = new ServiceVO();
		BeanUtils.copyProperties(this, response);
		return response;
	}

	public String toString() {
		return "[id=" + this.id + "]";
	}
}
