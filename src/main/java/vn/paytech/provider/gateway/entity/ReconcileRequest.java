package vn.paytech.provider.gateway.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "provider_gw_schema", name = "reconcile_request")
@NamedQuery(name = "ReconcileRequest.findAll", query = "SELECT r FROM ReconcileRequest r")
@Getter
@Setter
public class ReconcileRequest {

	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String id;

	private String unit;
	private String type;
	private String dateReconcilation;
	private String pathFtp;
	private String pathLocal;
	private String status;
	private int reloadCount;

	@Temporal(TemporalType.TIMESTAMP)
	private Date reloadTime;

	@Temporal(TemporalType.TIMESTAMP)
	private Date createdDate;

	@Temporal(TemporalType.TIMESTAMP)
	private Date updatedDate;

}
