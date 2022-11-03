package vn.paytech.provider.gateway.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "provider_gw_schema", name = "routing_service_provider")
@NamedQuery(name = "RoutingServiceProvider.findAll", query = "SELECT c FROM RoutingServiceProvider c")
@Getter
@Setter
public class RoutingServiceProvider {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String serviceProvider;
	
	@ManyToOne(cascade= CascadeType.DETACH)
    @JoinColumn(name = "provider_id")
	private Provider provider;
	
	private String channel;
	
	private String status;
}
