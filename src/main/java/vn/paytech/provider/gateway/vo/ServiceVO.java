package vn.paytech.provider.gateway.vo;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServiceVO implements Serializable {
	protected Integer id;

	private String code;

	private String name;

	public ServiceVO() {
	}

	public ServiceVO(Integer id) {
		this.id = id;
	}

	public String toString() {
		return "[id=" + this.id;
	}
}