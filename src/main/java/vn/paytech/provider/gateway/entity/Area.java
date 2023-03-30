package vn.paytech.provider.gateway.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "merchant_schema", name = "areas")
@NamedQuery(name = "Area.findAll", query = "SELECT c FROM Area c")
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Area implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String areaId;

	private String areaName;
	private String logo;
	private String description;
	private String type;
	private String active;
	private Date createdTime;
	private int routingId;
	private String areaCode;
	private String provider;

	public Area() {

	}

	public String toString() {
		return "[areaId=" + this.areaId + "]";
	}

}
