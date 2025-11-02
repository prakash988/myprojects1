package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;


/**
 * <p>Title: {@link BCiSalesCompetitionTrophySaleEvaluationConfiguration}</p>
 * <p>Description: Sales competition trophy sale evaluation configuration</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 25.2.2013 21:16:00
 * @version $Rev: 2060 $
 *
 */
public interface BCiSalesCompetitionTrophySaleEvaluationConfiguration {

	/**
	 * Indicates whether the sale registration where selling date is greater than the date of registration is valid  
	 * @return <code>true</code> if the condition is fulfilled; otherwise <code>false</code>
	 */
	boolean isEarlierSaleRegistrationValid();
		
}
