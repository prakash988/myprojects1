package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2022;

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
 * Title: {@link BCcSalesCompetitionClub2022EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2022" provider for "private" evaluation group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.08.2022 13:31
 */
@Component(BCcSalesCompetitionClub2022EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionClub2022EvaluationGroupPrivateProvider extends
		BCcSalesCompetitionClub2022EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionClub2022EvaluationGroupRetailProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "C2022_R";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = Set.of(
			"PRIVAT",
			"EKA_PRIVAT",
			"SA8100",
			"SA3000",
			"SA7000",
			"EKA_SA1000",
			"EKA_SA3000",
			"EKA_SA7000",
			"EKA_SA8100",
			"SA1000",
			"EKA_ON_PRIVAT",
			"SERVICEP",
			"GK9000",
			"GKSERVICEP",
			"EKA_GK9000",
			"EKA_GKSERVICEP",
			"DEMOCAR",
			"HDLAKTIO",
			"HDLFLAT",
			"EASYO",
			"EKA_DEMOCAR",
			"GKSFDEMO",
			"GKSFAKTIO",
			"MOBILP",
			"EKA_GKSFDEMO",
			"EKA_MOBILP",
			"EKA_AKTION");

	/**
	 * Constructs {@link BCcSalesCompetitionClub2022EvaluationGroupPrivateProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation
	 */
	public BCcSalesCompetitionClub2022EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();

		/* Common restrictions */

		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				getGlobalSellingEndDate(),
				null,
				new HashSet<>(VALID_CUSTOMER_CATEGORY_CODE_SET),
				null,
				null,
				null,
				new HashSet<>(getInvalidCustomerSet())));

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
}
