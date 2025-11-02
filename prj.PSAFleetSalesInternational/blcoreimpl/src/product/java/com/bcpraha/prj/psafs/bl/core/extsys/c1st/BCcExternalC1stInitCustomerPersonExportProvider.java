package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCcC1stCustomerPerson;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stCustomerPerson;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stInitCustomerPersonExportProvider}
 * </p>
 * <p>
 * Description: external C1st init customer person export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12.10.2022 17:39
 */
@Service
public class BCcExternalC1stInitCustomerPersonExportProvider
		extends BCcExternalC1stInitCommonExportProvider<BCiC1stCustomerPerson, BCcCustomerPersonEO> {

	@Override
	protected BCiC1stCustomerPerson convertRecord(BCcCustomerPersonEO aCustomerPersonEO) {

		BCcCustomerPersonEO secretaryCustomerPersonEO = aCustomerPersonEO.getSecretaryCustomerPerson();
		BCcSalutationEO salutation = aCustomerPersonEO.getSalutation();
		BCcCustomerEO customerEO = aCustomerPersonEO.getCustomer();
		BCcC1stCustomerPerson c1stCustomerPerson = new BCcC1stCustomerPerson();
		c1stCustomerPerson.setCustomerCode(customerEO.getCustomerCode());
		c1stCustomerPerson.setSalutationName(salutation == null ? null : salutation.getSalutationName());
		c1stCustomerPerson.setFirstName(aCustomerPersonEO.getFirstName());
		c1stCustomerPerson.setLastName(aCustomerPersonEO.getLastName());
		c1stCustomerPerson.setJobName(aCustomerPersonEO.getJobName());
		c1stCustomerPerson.setMobile(aCustomerPersonEO.getMobile());
		c1stCustomerPerson.setEmail(aCustomerPersonEO.getEmail());
		c1stCustomerPerson.setBusinessPhone(aCustomerPersonEO.getBusinessPhone());
		c1stCustomerPerson.setFax(aCustomerPersonEO.getFax());
		c1stCustomerPerson.setStreet(aCustomerPersonEO.getStreet());
		c1stCustomerPerson.setStreetNumber(aCustomerPersonEO.getStreetNumber());
		c1stCustomerPerson.setCity(aCustomerPersonEO.getCity());
		c1stCustomerPerson.setZip(aCustomerPersonEO.getZip());
		c1stCustomerPerson.setCountryName(customerEO.getCountry() == null ? null : customerEO.getCountry().getCountryName());
		c1stCustomerPerson.setIsMain(aCustomerPersonEO.isMain());
		c1stCustomerPerson.setChangeDate(aCustomerPersonEO.getChangeDate());
		c1stCustomerPerson.setSecretaryCustomerPersonBusinessPhone(
				secretaryCustomerPersonEO == null ? null : secretaryCustomerPersonEO.getBusinessPhone());

		return c1stCustomerPerson;
	}

	@Override
	public String resolveExportName() {
		return "Contact person";
	}

	@Override
	protected Class<BCiC1stCustomerPerson> getExportDataClass() {
		return BCiC1stCustomerPerson.class;
	}
}
