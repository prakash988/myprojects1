package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link  BCiScoringGroupCarModelFieldDefinition}
 * </p>
 * <p>
 * Description: The protocol authorization promo code field definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author priyanka.dwivedy
 * @date 27.07.23 11:48
 */

public interface BCiScoringGroupCarModelFieldDefinition {

	/**
	 * @return the field identification
	 */
	String getFieldIndent();

	/**
	 * @return the identifier of ProtocolType
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * @return scoring level
	 */
	Integer getScoringLevel();
}
