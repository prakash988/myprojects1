package com.bcpraha.prj.psafs.bl.facade.customer;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSubsidiaryGlobalImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSubsidiaryGlobalImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryGlobalImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryGlobalImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSubsidiaryGlobalImportItemITO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryGlobalImportParser}
 * </p>
 * <p>
 * Description: Customer subsidiary data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2021 12:30
 */
@Component
public class BCcCustomerSubsidiaryGlobalImportParser {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCcCustomerTOHelper customerTOHelper;

	public static final int MASTER_CUSTOMER_CODE_COLUMN_INDEX = 0;
	public static final int SLAVE_CUSTOMER_CODE_COLUMN_INDEX = 1;
	public static final int VALID_SINCE_COLUMN_INDEX = 2;
	public static final int VALID_UNTIL_COLUMN_INDEX = 3;

	/**
	 * Parse customer subsidiary data
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId the market id
	 * @param aDocumentId the document id to be parsed
	 * @return customer subsidiary data
	 */
	public Collection<BCiCustomerSubsidiaryGlobalImportDataITO> parse(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCcDataId aDocumentId) {

		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(resourceData);

		try (Workbook wb = WorkbookFactory.create(is)) {

			DataFormatter formatter = new DataFormatter();
			Map<String, BCiCustomerSubsidiaryGlobalImportDataITO> customerSubsidiaryGlobalImportDataMap = new HashMap<>();
			Sheet sheet = wb.getSheetAt(wb.getActiveSheetIndex());
			for (Row row : sheet) {

				String masterCustomerCode = formatter.formatCellValue(row.getCell(MASTER_CUSTOMER_CODE_COLUMN_INDEX));
				String slaveCustomerCode = formatter.formatCellValue(row.getCell(SLAVE_CUSTOMER_CODE_COLUMN_INDEX));

				Date validSince = row.getCell(VALID_SINCE_COLUMN_INDEX).getDateCellValue();
				Date validUntil = row.getCell(VALID_UNTIL_COLUMN_INDEX).getDateCellValue();

				if (StringUtils.isEmpty(masterCustomerCode) || StringUtils.isEmpty(slaveCustomerCode) || validSince == null || validUntil == null) {
					throw new IllegalStateException("Invalid data [" + masterCustomerCode + "|" + slaveCustomerCode + "]");
				}

				Date normalizedValidSince = BCsCommonUtils.normalizeValidSince(validSince);
				Date normalizedValidUntil = BCsCommonUtils.normalizeValidUntil(validUntil);

				BCiCustomerSubsidiaryGlobalImportDataITO globalCustomerSubsidiaryGlobalImportDataOTO = customerSubsidiaryGlobalImportDataMap.get(
						masterCustomerCode);
				if (globalCustomerSubsidiaryGlobalImportDataOTO == null) {
					BCcCustomerEO masterCustomerEO = customerDAO.findCustomer(aMarketId, masterCustomerCode);
					if (masterCustomerEO == null) {
						throw new IllegalStateException("Unknown customer [" + masterCustomerCode + "]");
					}

					List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
							null,
							masterCustomerEO.getCustomerId(),
							null,
							null,
							null,
							null,
							BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

					List<BCiCustomerSubsidiaryGlobalImportItemITO> customerSubsidiaryList = customerRelationList.stream()
							.map(e -> customerTOHelper.fillCustomerSubsidiaryGlobalImportItemOTO(
									new BCcgdCustomerSubsidiaryGlobalImportItemITO(),
									e,
									e.getSlaveCustomer(),
									e.getValidSince(),
									e.getValidUntil()))
							.collect(Collectors.toList());

					globalCustomerSubsidiaryGlobalImportDataOTO = customerTOHelper.fillCustomerSubsidiaryGlobalImportDataOTO(
							new BCcgdCustomerSubsidiaryGlobalImportDataITO(),
							masterCustomerEO,
							customerSubsidiaryList);

					customerSubsidiaryGlobalImportDataMap.put(masterCustomerCode, globalCustomerSubsidiaryGlobalImportDataOTO);
				}

				BCiCustomerSubsidiaryGlobalImportItemITO customerSubsidiaryGlobalImportItemOTO = globalCustomerSubsidiaryGlobalImportDataOTO.getSlaveCustomerList().stream()
						.filter(e -> BCsObjectUtils.objectsEqual(e.getCustomerCode(), slaveCustomerCode)
								&& BCsObjectUtils.objectsEqual(normalizedValidSince, e.getValidSince()))
						.findAny()
						.orElse(null);

				if (customerSubsidiaryGlobalImportItemOTO == null) {
					BCcCustomerEO slaveCustomerEO = customerDAO.findCustomer(aMarketId, slaveCustomerCode);
					if (slaveCustomerEO == null) {
						throw new IllegalStateException("Unknown customer [" + slaveCustomerCode + "]");
					}

					customerSubsidiaryGlobalImportItemOTO = customerTOHelper.fillCustomerSubsidiaryGlobalImportItemOTO(
							new BCcgdCustomerSubsidiaryGlobalImportItemITO(),
							null,
							slaveCustomerEO,
							normalizedValidSince,
							normalizedValidUntil);
					globalCustomerSubsidiaryGlobalImportDataOTO.getSlaveCustomerList().add(customerSubsidiaryGlobalImportItemOTO);
				}
				else {
					((BCigdCustomerSubsidiaryGlobalImportItemITO) customerSubsidiaryGlobalImportItemOTO).setValidSince(normalizedValidSince);
					((BCigdCustomerSubsidiaryGlobalImportItemITO) customerSubsidiaryGlobalImportItemOTO).setValidUntil(normalizedValidUntil);
				}
			}

			return customerSubsidiaryGlobalImportDataMap.values();
		}
		catch (IOException e) {
			throw new IllegalStateException("Error while reading the file");
		}
	}
}