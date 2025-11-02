package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.util.Comparator;

import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyITO;

/**
 * <p>
 * Title: {@link BCcCustomerContractAdvertisingSubsidyComparator}
 * </p>
 * <p>
 * Description: The customer contract advertising subsidy ITO comparator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14. 10. 2015 19:44:32
 * @version $Rev$
 */
public class BCcCustomerContractAdvertisingSubsidyComparator implements Comparator<BCiCustomerContractAdvertisingSubsidyITO> {

	@Override
	public int compare(BCiCustomerContractAdvertisingSubsidyITO aO1, BCiCustomerContractAdvertisingSubsidyITO aO2) {

		Integer value1 = aO1.getApplicationFrom();
		Integer value2 = aO2.getApplicationFrom();

		int result = value1.compareTo(value2);
		if (result != 0) {
			return result;
		}

		return aO1.getCustomerContractAdvertisingSubsidyIdent().compareTo(aO2.getCustomerContractAdvertisingSubsidyIdent());
	}

}
