package com.bcpraha.prj.psafs.bl.core.common;

import java.util.List;

/**
 * <p>Title: {@link BCiCommonFieldSecurityCondition}</p>
 * <p>Description: Common field security conditions</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 23. 1. 2014 14:15:03
 * @version $Rev$
 *
 */
public interface BCiCommonFieldSecurityCondition<T extends Enum<T>> {

	/**
	 * @return the list of mandantory fields
	 */
	List<T> getMandatoryFieldList(); 

	/**
	 * @return the list of fields that are recommended to be filled
	 */
	List<T> getRecommendedFieldList(); 

	/**
	 * @return the list of fields that are neither mandatory nor recommended 
	 */
	List<T> getOptionalFieldList(); 
	
}
