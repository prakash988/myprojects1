package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.parser.BCsPoiParserUtils;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryImportItemTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportItemTO;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryImportParser}
 * </p>
 * <p>
 * Description: Customer subsidiary import parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 13:21
 */
@Component
public class BCcCustomerSubsidiaryImportParser implements BCiCustomerSubsidiaryImportParser {

	@Autowired
	private BCcCustomerSubsidiaryTOHelper customerSubsidiaryTOHelper;

	@Override
	public BCiCustomerSubsidiaryImportDataITO parse(InputStream aInputStream) {

		BCcgdCustomerSubsidiaryImportDataITO customerSubsidiaryImportDataITO = new BCcgdCustomerSubsidiaryImportDataITO();
		try (Workbook wb = WorkbookFactory.create(aInputStream)) {

			Sheet sheet = wb.getSheetAt(0);
			Row row = sheet.getRow(BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_NATIONAL_IDENT_ROW_INDEX);
			String parentCustomerNationalIdent = BCsPoiParserUtils.getStringValue(
					row,
					BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_NOTES_COLUMN_INDEX);
			customerSubsidiaryImportDataITO.setCustomerNationalIdent(parentCustomerNationalIdent);

			List<BCiCustomerSubsidiaryImportItemTO> customerSubsidiaryImportItemTOList = parseDataRows(sheet);

			return customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportDataITO(
					new BCcgdCustomerSubsidiaryImportDataITO(),
					parentCustomerNationalIdent,
					customerSubsidiaryImportItemTOList);
		}
		catch (IOException e) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_CUSTOMERSUBSIDIARY_PARSER_ERRORREADINGFILE),
					e,
					BCnMessageType.ERROR);
		}
	}

	private List<BCiCustomerSubsidiaryImportItemTO> parseDataRows(Sheet aSheet) {

		List<BCiCustomerSubsidiaryImportItemTO> customerSubsidiaryImportItemTOList = new ArrayList<>();

		for (Row row : aSheet) {

			int rowNum = row.getRowNum();

			if (rowNum <= BCsCustomerSubsidiaryConsts.HEAD_ROW_INDEX) {
				continue;
			}

			String customerNationalIdent = BCsPoiParserUtils.getStringValue(
					row,
					BCsCustomerSubsidiaryConsts.CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX);
			String customerVatIdent = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.CUSTOMER_VAT_IDENT_COLUMN_INDEX);
			String customerLegalName = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.CUSTOMER_LEGAL_NAME_COLUMN_INDEX);
			String street = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.STREET_COLUMN_INDEX);
			String streetNumber = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.STREET_NUMBER_COLUMN_INDEX);
			String customerAddress1 = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.CUSTOMER_ADDRESS_1_COLUMN_INDEX);
			String zip = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.ZIP_COLUMN_INDEX);
			String city = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.CITY_COLUMN_INDEX);
			String phone = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.PHONE_COLUMN_INDEX);
			String www = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.WWW_COLUMN_INDEX);
			String contactPersonFirstName = BCsPoiParserUtils.getStringValue(
					row,
					BCsCustomerSubsidiaryConsts.CONTACT_PERSON_FIRST_NAME_COLUMN_INDEX);
			String contactPersonLastName = BCsPoiParserUtils.getStringValue(
					row,
					BCsCustomerSubsidiaryConsts.CONTACT_PERSON_LAST_NAME_COLUMN_INDEX);
			String contactPersonPhone = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.CONTACT_PERSON_PHONE_COLUMN_INDEX);
			String contactPersonEmail = BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.CONTACT_PERSON_EMAIL_COLUMN_INDEX);
			Date validSince = BCsPoiParserUtils.getDateValue(row, BCsCustomerSubsidiaryConsts.VALID_SINCE_COLUMN_INDEX);
			String validSinceValue =
					validSince == null ? BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.VALID_SINCE_COLUMN_INDEX) : null;
			Date validUntil = BCsPoiParserUtils.getDateValue(row, BCsCustomerSubsidiaryConsts.VALID_UNTIL_COLUMN_INDEX);
			String validUntilValue =
					validUntil == null ? BCsPoiParserUtils.getStringValue(row, BCsCustomerSubsidiaryConsts.VALID_UNTIL_COLUMN_INDEX) : null;

			if (customerNationalIdent == null && customerVatIdent == null && customerLegalName == null && street == null && streetNumber == null
					&& customerAddress1 == null
					&& zip == null && city == null && phone == null && www == null && contactPersonFirstName == null && contactPersonLastName == null
					&& contactPersonPhone == null && contactPersonEmail == null && validSince == null && validSinceValue == null && validUntil == null
					&& validUntilValue == null) {
				continue;
			}

			BCiCustomerSubsidiaryImportItemTO customerSubsidiaryImportItemTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportItemTO(
					new BCcgdCustomerSubsidiaryImportItemTO(),
					customerNationalIdent,
					customerVatIdent,
					customerLegalName,
					street,
					streetNumber,
					customerAddress1,
					zip,
					city,
					phone,
					www,
					contactPersonFirstName,
					contactPersonLastName,
					contactPersonPhone,
					contactPersonEmail,
					validSince,
					validSinceValue,
					validUntil,
					validUntilValue,
					null);

			customerSubsidiaryImportItemTOList.add(customerSubsidiaryImportItemTO);
		}

		return customerSubsidiaryImportItemTOList;
	}

}