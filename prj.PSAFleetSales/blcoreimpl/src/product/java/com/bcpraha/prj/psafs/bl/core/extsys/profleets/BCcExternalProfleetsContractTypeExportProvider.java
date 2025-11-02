package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCcProfleetsContractTypeData;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCiProfleetsContractTypeData;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsContractTypeExportProvider}
 * </p>
 * <p>
 * Description: contract type export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 18.05.2018 09:20
 */
@Service
public class BCcExternalProfleetsContractTypeExportProvider extends BCcExternalProfleetsCommonExportProvider<BCiProfleetsContractTypeData>
		implements BCiExternalProfleetsContractTypeExportProvider {

	@Override
	@Transactional(readOnly = true)
	public void exportData(
			OutputStream aOutputStream,
			Collection<BCcDataId> aDataIdCollection,
			BCiExportContextHolder aExportContextHolder,
			BCcDataId aExternalSystemLogId)
			throws Exception {

		BCiCsvSerializer<BCiProfleetsContractTypeData> serializer = createCsvSerializer();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerContractTypeEO> contractTypeList = customerDAO.getCustomerContractTypeList(aDataIdCollection);

		serializer.serialize(aOutputStream, contractTypeList, this::createContractTypeData);
	}

	private BCiProfleetsContractTypeData createContractTypeData(BCcCustomerContractTypeEO aCustomerContractTypeEO) {

		BCcProfleetsContractTypeData profleetsContractTypeData = new BCcProfleetsContractTypeData();

		profleetsContractTypeData.setCountryCode(COUNTRY_CODE);
		profleetsContractTypeData.setBrandCode(resolveBrandCode(aCustomerContractTypeEO.getCustomerContractTypeGroup()));
		profleetsContractTypeData.setMovementCode(resolveMovementCode());
		profleetsContractTypeData.setContractTypeId(aCustomerContractTypeEO.getCustomerContractTypeId());
		profleetsContractTypeData.setCodeContractTypeId(aCustomerContractTypeEO.getCustomerContractTypeCode());
		profleetsContractTypeData.setContractTypeId(aCustomerContractTypeEO.getCustomerContractTypeId());
		profleetsContractTypeData.setContractTypeName(aCustomerContractTypeEO.getCustomerContractTypeName());
		profleetsContractTypeData.setContractTypeStatus(aCustomerContractTypeEO.isActive());
		profleetsContractTypeData.setFiller(StringUtils.EMPTY);

		return profleetsContractTypeData;
	}

	@Override
	protected Class<BCiProfleetsContractTypeData> getExportDataClass() {
		return BCiProfleetsContractTypeData.class;
	}

	@Override
	protected String resolveMovementCode() {
		return "TYCO";
	}
}
