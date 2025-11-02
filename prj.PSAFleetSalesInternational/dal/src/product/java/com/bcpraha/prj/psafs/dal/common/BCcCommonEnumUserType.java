package com.bcpraha.prj.psafs.dal.common;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;

/**
 * <p>
 * Title: {@link BCcCommonEnumUserType}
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
public class BCcCommonEnumUserType<E extends Enum<E>> extends BCcAbstractEnumStringUserType<E> {

	/**
	 * Constructs {@link BCcCommonEnumUserType}
	 * 
	 * @param aClazz Enum class
	 */
	public BCcCommonEnumUserType(Class<E> aClazz) {
		super(aClazz);
	}

}
