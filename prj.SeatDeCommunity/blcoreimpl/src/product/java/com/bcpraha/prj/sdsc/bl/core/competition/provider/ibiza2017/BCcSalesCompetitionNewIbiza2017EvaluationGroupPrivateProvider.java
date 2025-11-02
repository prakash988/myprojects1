package com.bcpraha.prj.sdsc.bl.core.competition.provider.ibiza2017;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionNewIbiza2017EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: Sales competition "New Ibiza 2017" evaluation group private provider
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
@Component(BCcSalesCompetitionNewIbiza2017EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionNewIbiza2017EvaluationGroupPrivateProvider extends BCcSalesCompetitionNewIbiza2017EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionNewIbiza2017EvaluationGroupPrivateProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SNI2017_R";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"PRIVAT",
			"SERVICEP",
			"DEMOCAR",
			"DEMOCAR+",
			"HDL TW",
			"EASYO",
			"HDLAKTIO",
			"SA3000",
			"SA7000",
			"SA8100",
			"GK9000"));

	private static final Set<String> DEMO_CAR_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"DEMOCAR+",
			"HDL TW",
			"EASYO",
			"HDLAKTIO"));

	private Date demoCarSaleRegistrationEndDate;
	private Date demoCarSellingEndDate;

	/**
	 * Constructs {@link BCcSalesCompetitionNewIbiza2017EvaluationGroupPrivateProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionNewIbiza2017EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();

		/* Common restrictions */
		Set<String> commonCustomerCategoryCodeSet = new HashSet<>(VALID_CUSTOMER_CATEGORY_CODE_SET);
		commonCustomerCategoryCodeSet.removeAll(DEMO_CAR_CUSTOMER_CATEGORY_CODE_SET);
		
		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				getGlobalSellingEndDate(),
				null,
				commonCustomerCategoryCodeSet,
				new HashSet<>(VALID_CAR_LINE_CODES_SET),
				null,
				null,
				null));

		/* Demo restrictions */
		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				demoCarSaleRegistrationEndDate,
				null,
				new HashSet<>(DEMO_CAR_CUSTOMER_CATEGORY_CODE_SET),
				new HashSet<>(VALID_CAR_LINE_CODES_SET),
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
	protected boolean resolveIsSaleEvaluationPeriodValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		String customerCategoryCode = aSaleRegistrationEO.getCustomerCategoryCode();
		if (customerCategoryCode != null) {
			customerCategoryCode = customerCategoryCode.toUpperCase();
			if (DEMO_CAR_CUSTOMER_CATEGORY_CODE_SET.contains(customerCategoryCode)) {

				Date saleRegistrationDate = aSaleRegistrationEO.getRegistrationDate();
				Date sellingDate = aSaleRegistrationEO.getSellingDate();

				if ((saleRegistrationDate.compareTo(getGlobalSaleRegistrationStartDate()) >= 0)
						&& (saleRegistrationDate.compareTo(demoCarSaleRegistrationEndDate) <= 0)
						&& (sellingDate.compareTo(getGlobalSellingStartDate()) >= 0)
						&& (sellingDate.compareTo(demoCarSellingEndDate) <= 0)) {

					return true;
				}
			}
		}

		return super.resolveIsSaleEvaluationPeriodValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
	}

	@Override
	protected void initializeProvider() {
		super.initializeProvider();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);

		calendar.set(2017, Calendar.JUNE, 30);
		BCsDateTimeUtils.resolveEndOfDay(calendar);
		demoCarSaleRegistrationEndDate = calendar.getTime();

		calendar.set(2017, Calendar.JUNE, 2);
		BCsDateTimeUtils.resolveEndOfDay(calendar);
		demoCarSellingEndDate = calendar.getTime();
	}

}
