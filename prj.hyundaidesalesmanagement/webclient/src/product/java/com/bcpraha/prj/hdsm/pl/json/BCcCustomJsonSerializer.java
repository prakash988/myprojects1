package com.bcpraha.prj.hdsm.pl.json;

import com.bcpraha.common.spring.web.json.ser.BCcJsonSerializer;
import com.fasterxml.jackson.core.TSFBuilder;
import com.fasterxml.jackson.core.json.JsonWriteFeature;

/**
 * <p>
 * Title: {@link BCcCustomJsonSerializer}
 * </p>
 * <p>
 * Description: Custom extension point of instance defined in common library.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev:$
 * @date 5.8.2011 16:03:07
 */
public class BCcCustomJsonSerializer extends BCcJsonSerializer {

	//UNCOMMENT THIS FOR SERIALIZATION INTO NATIVE JSON
	@Override
	protected void modifyJsonFactoryBuilder(TSFBuilder<?, ?> aBuilder) {
		super.modifyJsonFactoryBuilder(aBuilder);
		aBuilder.enable(JsonWriteFeature.QUOTE_FIELD_NAMES);
	}
}
