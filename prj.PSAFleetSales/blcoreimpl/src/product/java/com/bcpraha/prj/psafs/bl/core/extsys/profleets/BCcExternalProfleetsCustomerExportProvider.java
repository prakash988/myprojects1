package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCcProfleetsCustomerData;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCiProfleetsCustomerData;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCnCustomerAccountType;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsCustomerExportProvider}
 * </p>
 * <p>
 * Description: condition period export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 18.05.2018 08:46
 */
@Service
public class BCcExternalProfleetsCustomerExportProvider extends BCcExternalProfleetsCommonExportProvider<BCiProfleetsCustomerData>
		implements BCiExternalProfleetsCustomerExportProvider {

	@Override
	@Transactional(readOnly = true)
	public void exportData(
			OutputStream aOutputStream,
			Collection<BCcDataId> aDataIdCollection,
			BCiExportContextHolder aExportContextHolder,
			BCcDataId aExternalSystemLogId)
			throws Exception {

		BCiCsvSerializer<BCiProfleetsCustomerData> serializer = createCsvSerializer();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerEO> customerList = customerDAO.getCustomerList(aDataIdCollection);

		serializer.serialize(aOutputStream, customerList, (aCustomerEO) -> createCustomerData(aCustomerEO, aExportContextHolder));
	}

	private BCiProfleetsCustomerData createCustomerData(BCcCustomerEO aCustomerEO, BCiExportContextHolder aExportDataIdHolder) {

		BCcDealerEO dealerEO = aCustomerEO.getDealer();

		BCcCustomerContractEO lastCustomerContractEO = aCustomerEO.getLastCustomerContract();
		String contractTypeCode = lastCustomerContractEO == null
				? null
				: lastCustomerContractEO.getLastCustomerContractHistory().getContractType().getCustomerContractTypeCode();
		BCnCustomerAccountType accountType = BCnCustomerAccountType.NON_LEASER;
		if (BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_LEASING_COMPANIES_CODE.equals(contractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_LEASING_COMPANIES_CODE.equals(contractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_LEASING_COMPANIES_CODE.equals(contractTypeCode)) {
			accountType = BCnCustomerAccountType.LEASER;
		}

		BCcDataId userId = resolveUserId(aCustomerEO, aExportDataIdHolder.getUserIdSet());

		BCcProfleetsCustomerData profleetsCustomerData = new BCcProfleetsCustomerData();
		profleetsCustomerData.setCountryCode(COUNTRY_CODE);
		profleetsCustomerData.setBrandCode(resolveBrandCode(dealerEO));
		profleetsCustomerData.setMovementCode(resolveMovementCode());
		profleetsCustomerData.setCustomerId(aCustomerEO.getCustomerId());
		profleetsCustomerData.setCustomerName(aCustomerEO.getCustomerName());
		profleetsCustomerData.setNationalId(aCustomerEO.getBusinessCustomerNumber());
		profleetsCustomerData.setAccountType(accountType);
		profleetsCustomerData.setParentAccountId(null);
		profleetsCustomerData.setUserId(userId);
		profleetsCustomerData.setFiller(StringUtils.EMPTY);

		return profleetsCustomerData;
	}

	@Override
	protected Class<BCiProfleetsCustomerData> getExportDataClass() {
		return BCiProfleetsCustomerData.class;
	}

	@Override
	protected String resolveMovementCode() {
		return "CUST";
	}
}
