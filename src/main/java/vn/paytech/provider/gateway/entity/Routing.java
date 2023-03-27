package vn.paytech.provider.gateway.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.common.reflect.TypeToken;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.common.JConstants.RoutingStatus;
import vn.paytech.provider.gateway.io.imedia.MaintainDataTopup;

import java.lang.reflect.Type;

/**
 * 
 * @author paytechdev
 *
 */
@Entity
@Table(schema = "merchant_schema", name = "routing")
@NamedQuery(name = "Routing.findAll", query = "SELECT c FROM Routing c")
@Getter
@Setter
public class Routing implements Serializable {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotNull  
	@Length(max = 20)
	private String router;
	
	@ManyToOne(cascade= CascadeType.DETACH)
    @JoinColumn(name = "provider_id")
	private Provider provider;
	
	private String channel;
	
	private String status;
	
	private String maintainData;
	private String ecollectTxnType ;
	private String ecollectTxnIssuer ;
	
	public RoutingStatus getStatus() {
		return RoutingStatus.valueOf(this.status);
	}
	
	public List<MaintainDataTopup> getMaintainData() {
		if(this.maintainData==null) {
			return null;
		}
		Gson gson = new Gson();
	    Type type = new TypeToken<List<MaintainDataTopup>>(){}.getType();
	    List<MaintainDataTopup> dataList = gson.fromJson(this.maintainData, type);
	    return dataList;
	}
}
