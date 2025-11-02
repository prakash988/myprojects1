package com.bcpraha.prj.sdsc.bl.core.competition.provider.cupra2019;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupra2019EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: Sales competition "Spring 2018" evaluation group private provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 13. 4. 2017 16:47:53
 */
@Component(BCcSalesCompetitionCupra2019EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupra2019EvaluationGroupPrivateProvider extends BCcSalesCompetitionCupra2019EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionCupra2019EvaluationGroupPrivateProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SCA2019_R";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"PRIVAT",
			"DEMOCAR",
			"EASYO",
			"HDLAKTIO",
			"SA3000",
			"SA7000",
			"SA8100",
			"GK9000"));

	/**
	 * Constructs {@link BCcSalesCompetitionCupra2019EvaluationGroupPrivateProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupra2019EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected Set<String> resolveValidCustomerCategorySet() {
		return VALID_CUSTOMER_CATEGORY_CODE_SET;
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
