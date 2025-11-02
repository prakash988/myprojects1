package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;

/**
 * <p>
 * Title: {@link BCiEnumFacade}
 * </p>
 * <p>
 * Description: Facade interface for enums support
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.krcmar
 * @date 2.9.2010 8:18:35
 * @version $Rev:$
 */
public interface BCiEnumFacade {

	/**
	 * @param aEnumName name of the enum
	 * @return list of objects where ID and localized text is saved
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiLocalizedEnumOTO> getEnumPropertiesList(@NotNull String aEnumName);
	
	/**
	 * @return map of all registered classes
	 */
	@NotNull
	Map<String, Class<?>> getEnumClasses();
	
}
