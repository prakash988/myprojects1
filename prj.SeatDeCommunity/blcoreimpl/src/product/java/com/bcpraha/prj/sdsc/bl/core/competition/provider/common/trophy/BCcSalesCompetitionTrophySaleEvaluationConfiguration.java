package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionTrophySaleEvaluationConfiguration}
 * </p>
 * <p>
 * Description: Sales competition trophy sale evaluation configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 25.2.2013 21:17:12
 * @version $Rev: 2672 $
 */
public class BCcSalesCompetitionTrophySaleEvaluationConfiguration implements
		BCiSalesCompetitionTrophySaleEvaluationConfiguration {

	private final boolean earlierSaleRegistrationValid;

	/**
	 * Constructs {@link BCcSalesCompetitionTrophySaleEvaluationConfiguration}
	 * 
	 * @param aEarlierSaleRegistrationValid Configuration flag
	 */
	public BCcSalesCompetitionTrophySaleEvaluationConfiguration(boolean aEarlierSaleRegistrationValid) {
		super();
		earlierSaleRegistrationValid = aEarlierSaleRegistrationValid;
	}

	@Override
	public boolean isEarlierSaleRegistrationValid() {
		return earlierSaleRegistrationValid;
	}

}
