package vn.paytech.provider.gateway.io.evnspc.request;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ReconcilationRequest {

	String unit;

	String type;
	
	String dateReconcile;

	String filePath;

}
