package com.bcpraha.prj.hdsm.dal.common;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;

/**
 * <p>
 * Title: {@link BCcCommonEnumBenutzerType}
 * </p>
 * <p>
 * Description: Common enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 22.8.2013 8:39:30
 * @version $Rev$
 */
public class BCcCommonEnumBenutzerType<E extends Enum<E>> extends BCcAbstractEnumStringUserType<E> {

	/**
	 * Constructs {@link BCcCommonEnumBenutzerType}
	 * 
	 * @param aClazz Enum class
	 */
	public BCcCommonEnumBenutzerType(Class<E> aClazz) {
		super(aClazz);
	}

}
