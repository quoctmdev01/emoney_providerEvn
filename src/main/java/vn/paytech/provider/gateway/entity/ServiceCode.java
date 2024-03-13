package vn.paytech.provider.gateway.entity;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema="merchant_schema", name="service_code")
@NamedQuery(name="ServiceCode.findAll", query="SELECT c FROM ServiceCode c")
@Getter
@Setter
public class ServiceCode implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String serviceId;
	private String serviceName;
	private String description;
	private int providerId;
	private String router;
	private String type;
	private String channel;
	private String status;
	private String userConnect;
	private String passConnect;
}
