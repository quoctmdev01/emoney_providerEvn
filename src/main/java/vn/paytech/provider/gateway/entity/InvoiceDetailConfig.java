package vn.paytech.provider.gateway.entity;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "merchant_schema", name = "invoice_detail_config")
@NamedQuery(name = "InvoiceDetailConfig.findAll", query = "SELECT c FROM InvoiceDetailConfig c")
@Getter
@Setter
public class InvoiceDetailConfig implements Serializable {
	@Id
	private int id;

	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id")
	@JsonBackReference
	private Provider provider;

	private String type;

	private String key;
	
	private String mapKey;
	
	private int orders;

	public InvoiceDetailConfig() {
	}

	public String toString() {
		return "[id=" + this.id + "]";
	}
}
