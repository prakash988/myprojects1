package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stProtocolUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdExternalC1stCustomerPersonDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCustomerRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCustomerUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerPersonDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stProtocolUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.cml.c1st.BCiC1stCommunicationProvider;

/**
 * <p>
 * Title: {@link BCcC1stDummyCommunicationProvider}
 * </p>
 * <p>
 * Description: Dummy C1st customer data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2021 18:09
 */
public class BCcC1stDummyCommunicationProvider implements BCiC1stCommunicationProvider {

	@Override
	public BCiC1stRequestResultOTO<BCiExternalC1stCustomerDataOTO> getCustomerData(BCiC1stCustomerRequestITO aRequestITO) {

		validateInput(aRequestITO);

		BCiExternalC1stCustomerDataOTO customerDataOTO = generateCustomerData(aRequestITO);
		BCigdC1stRequestResultOTO<BCiExternalC1stCustomerDataOTO> requestResultOTO = new BCcgdC1stRequestResultOTO<>();
		requestResultOTO.setData(customerDataOTO);
		requestResultOTO.setErrorMessage(null);
		requestResultOTO.setError(null);

		return requestResultOTO;
	}

	private BCiExternalC1stCustomerDataOTO generateCustomerData(BCiC1stCustomerRequestITO aRequestITO) {

		List<BCiExternalC1stCustomerPersonDataOTO> customerPersonList = resolveCustomerPersonList(List.of("c1stper1", "c1stper2"));

		BCigdExternalC1stCustomerDataOTO externalC1stCustomerDataOTO = new BCcgdExternalC1stCustomerDataOTO();
		externalC1stCustomerDataOTO.setExternalCustomerIdent(aRequestITO.getExternalCustomerIdent());
		externalC1stCustomerDataOTO.setCustomerNationalIdent(aRequestITO.getExternalCustomerIdent());
		externalC1stCustomerDataOTO.setCustomerVatIdent("VAT_" + aRequestITO.getExternalCustomerIdent());
		externalC1stCustomerDataOTO.setMarketCode(aRequestITO.getCountryIso2Code());
		externalC1stCustomerDataOTO.setCustomerLegalName("C1stTestCustomer_" + aRequestITO.getExternalCustomerIdent());
		externalC1stCustomerDataOTO.setCustomerCommercialName("C1stTestCustomer_" + aRequestITO.getExternalCustomerIdent());
		externalC1stCustomerDataOTO.setWww("https://www.test.com");
		externalC1stCustomerDataOTO.setEmail("test.bcpraha.com");
		externalC1stCustomerDataOTO.setPhone("15312");
		externalC1stCustomerDataOTO.setFax("12315132");

		externalC1stCustomerDataOTO.setCity("Praha");
		externalC1stCustomerDataOTO.setStreetAndNumber("Thamaova 14");
		externalC1stCustomerDataOTO.setZip("1315132");
		externalC1stCustomerDataOTO.setProvince(null);
		externalC1stCustomerDataOTO.setCountryIso2Code("CZ");
		externalC1stCustomerDataOTO.setCustomerPersonList(customerPersonList);

		return externalC1stCustomerDataOTO;
	}

	private List<BCiExternalC1stCustomerPersonDataOTO> resolveCustomerPersonList(List<String> aContactPersonCodeList) {
		if (aContactPersonCodeList == null) {
			return Collections.emptyList();
		}
		List<BCiExternalC1stCustomerPersonDataOTO> customerPersonList = aContactPersonCodeList.stream().map(e -> {

			BCcgdExternalC1stCustomerPersonDataOTO customerPersonDataOTO = new BCcgdExternalC1stCustomerPersonDataOTO();
			customerPersonDataOTO.setExternalPersonIdent(e);
			customerPersonDataOTO.setSalutation("Mr");
			customerPersonDataOTO.setTitle(null);
			customerPersonDataOTO.setFirstName(e);
			customerPersonDataOTO.setLastName(e);
			customerPersonDataOTO.setMobile("123");
			customerPersonDataOTO.setPrivatePhone(null);
			customerPersonDataOTO.setBusinessPhone(null);
			customerPersonDataOTO.setEmail(null);
			customerPersonDataOTO.setJobName(null);
			customerPersonDataOTO.setActive(true);
			customerPersonDataOTO.setMain(true);

			customerPersonDataOTO.setCity("Praha");
			customerPersonDataOTO.setStreetAndNumber("Thamaova 14");
			customerPersonDataOTO.setZip("1315132");
			customerPersonDataOTO.setProvince(null);
			customerPersonDataOTO.setCountryIso2Code("CZ");

			return customerPersonDataOTO;
		}).collect(Collectors.toList());

		return customerPersonList;
	}

	private void validateInput(BCiSmartDataObject aSmartDataObject) {
		if (aSmartDataObject == null) {
			throw new IllegalArgumentException("Input can not be null!");
		}
		aSmartDataObject.checkSmartDataObjectValidity();
	}

	@Override
	public BCiC1stUpdateRequestResultOTO updateCustomer(BCiC1stCustomerUpdateRequestITO aC1stCustomerUpdateRequestTO) {

		validateInput(aC1stCustomerUpdateRequestTO);

		BCigdC1stUpdateRequestResultOTO requestResultOTO = new BCcgdC1stUpdateRequestResultOTO();
		requestResultOTO.setErrorMessage(null);
		requestResultOTO.setError(null);

		return requestResultOTO;
	}

	@Override
	public BCiC1stProtocolUpdateRequestResultOTO updateProtocol(BCiC1stProtocolUpdateRequestITO aC1stProtocolUpdateRequestTO) {

		validateInput(aC1stProtocolUpdateRequestTO);

		BCigdC1stProtocolUpdateRequestResultOTO requestResultOTO = new BCcgdC1stProtocolUpdateRequestResultOTO();
		requestResultOTO.setErrorMessage(null);
		requestResultOTO.setC1stProtocolId(aC1stProtocolUpdateRequestTO.getC1stProtocolCode());
		requestResultOTO.setError(null);

		return requestResultOTO;
	}
}
