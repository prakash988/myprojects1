package com.bcpraha.prj.sdsc.bl.core.competition.provider.snow2019;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSnowExperience2019EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: Sales competition "Snow Experience 2019" evaluation group private provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/13/2019 10:36 AM
 */
@Component(BCcSalesCompetitionSnowExperience2019EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionSnowExperience2019EvaluationGroupPrivateProvider
		extends BCcSalesCompetitionSnowExperience2019EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionSnowExperience2019EvaluationGroupPrivateProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SSE2019_R";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"PRIVAT",
			"SA3000",
			"SA7000",
			"SA8100",
			"DEMOCAR",
			"HDLAKTIO",
			"EASYO"));

	/**
	 * Creates competition evaluation group provider
	 *
	 * @param aSaleEvaluationGroupId the sale evaluation group identifier
	 */
	public BCcSalesCompetitionSnowExperience2019EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();

		/* Common restrictions */
		Set<String> commonCustomerCategoryCodeSet = new HashSet<>(VALID_CUSTOMER_CATEGORY_CODE_SET);

		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				getGlobalSellingEndDate(),
				null,
				commonCustomerCategoryCodeSet,
				VALID_CAR_MODEL_CODE_SET,
				null,
				null,
				null));

		return restrictionSet;
	}

	@Override
	protected boolean resolveIsCustomerCategoryValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {
		String customerCategoryCode = aSaleRegistrationEO.getCustomerCategoryCode();
		if (customerCategoryCode == null) {
			appendInvalidCustomerCategoryReason(aInvalidSaleRegistrationReasonList, null);
			return false;
		}
		customerCategoryCode = customerCategoryCode.toUpperCase();

		if (VALID_CUSTOMER_CATEGORY_CODE_SET.contains(customerCategoryCode)) {
			return true;
		}

		appendInvalidCustomerCategoryReason(aInvalidSaleRegistrationReasonList, customerCategoryCode);
		return false;
	}

	@Override
	protected void initializeProvider() {
		super.initializeProvider();
	}
}

