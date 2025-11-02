package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.cupra;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.BCcSalesCompetitionCommonClub2023EvaluationGroupProvider;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraClub2023EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionCupraClub2023EvaluationGroupProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 18.01.2023 16:01
 */
public abstract class BCcSalesCompetitionCupraClub2023EvaluationGroupProvider
		extends BCcSalesCompetitionCommonClub2023EvaluationGroupProvider {

	/**
	 * Constructs {@link BCcSalesCompetitionCupraClub2023EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupraClub2023EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected BCnCarBrand getCarBrand() {
		return BCnCarBrand.CUPRA;
	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionCupraClub2023SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionCupraClub2023SlotMachineLotteryProvider.BEAN_NAME);
	}

}
