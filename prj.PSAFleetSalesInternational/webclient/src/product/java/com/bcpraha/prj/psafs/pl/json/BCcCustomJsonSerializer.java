package com.bcpraha.prj.psafs.pl.json;

import com.bcpraha.common.spring.web.json.ser.BCcJsonSerializer;
import com.fasterxml.jackson.core.TSFBuilder;
import com.fasterxml.jackson.core.json.JsonWriteFeature;

/**
 * <p>
 * Title: {@link BCcCustomJsonSerializer}
 * </p>
 * <p>
 * Description: Custom extension point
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

	@Override
	protected void modifyJsonFactoryBuilder(TSFBuilder<?, ?> aBuilder) {
		super.modifyJsonFactoryBuilder(aBuilder);
		aBuilder.enable(JsonWriteFeature.QUOTE_FIELD_NAMES);
	}

}
