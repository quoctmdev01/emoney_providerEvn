package vn.paytech.provider.gateway.io.imedia;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BuyItem implements Serializable {
	private int productId;
	private int quantity;

	public BuyItem() {
	}

	public BuyItem(int productId, int quantity) {
		this.productId = productId;
		this.quantity = quantity;
	}
}
