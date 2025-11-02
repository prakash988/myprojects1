package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnSaleEvaluationType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcSaleEvaluationTypeEnumUserType}</p>
 * <p>Description: User type for sale evaluation type enum</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 16.12.2010 16:41:39
 * @version $Rev: 1494 $
 *
 */
public class BCcSaleEvaluationTypeEnumUserType extends BCcCommonEnumUserType<BCnSaleEvaluationType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcSaleEvaluationTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcSaleEvaluationTypeEnumUserType}
	 */
	public BCcSaleEvaluationTypeEnumUserType() {
		super(BCnSaleEvaluationType.class);
	}

}
