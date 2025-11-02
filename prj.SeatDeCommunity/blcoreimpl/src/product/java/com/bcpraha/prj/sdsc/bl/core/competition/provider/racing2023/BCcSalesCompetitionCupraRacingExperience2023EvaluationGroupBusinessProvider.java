package com.bcpraha.prj.sdsc.bl.core.competition.provider.racing2023;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupBusinessProvider}
 * </p>
 * <p>
 * Description: sales competition snow experience 2022 evaluation group business provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.03.2023 13:05
 */
@Component(BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupBusinessProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupBusinessProvider
		extends BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraRacingExperience2023EvaluationGroupBusinessProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SCR2023_W";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"AGKKONZERN",
			"AGKFAHRSCHULE",
			"AGKPFLEGE",
			"AGKBEHOERDE",
			"AKGRETTUNG",
			"AGKTAXI"));

	/**
	 * Constructs {@link BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupBusinessProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupBusinessProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected boolean resolveIsSalesmanDealerRelevant(BCcDealerEO aDealerEO) {
		return aDealerEO != null && Boolean.TRUE.equals(aDealerEO.getIsMajorCustomerDealer());
	}

	@Override
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();

		/* Common restrictions */
		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				getGlobalSellingEndDate(),
				BCnCarBrand.CUPRA,
				new HashSet<>(VALID_CUSTOMER_CATEGORY_CODE_SET),
				null,
				null,
				null,
				null));

		return restrictionSet;
	}

	protected boolean resolveIsDoublePoints(BCcSaleRegistrationEO aSaleRegistrationEO) {
		boolean isDoublePoints = super.resolveIsDoublePoints(aSaleRegistrationEO);
		if (isDoublePoints) {
			return true;
		}

		String carLineCode = aSaleRegistrationEO.getCarLineCode();
		if (carLineCode == null) {
			return false;
		}

		return StringUtils.startsWith(carLineCode.toUpperCase(), "KM7");
	}

	@Override
	protected Set<String> getValidCustomerCategorySet() {
		return VALID_CUSTOMER_CATEGORY_CODE_SET;
	}

}
