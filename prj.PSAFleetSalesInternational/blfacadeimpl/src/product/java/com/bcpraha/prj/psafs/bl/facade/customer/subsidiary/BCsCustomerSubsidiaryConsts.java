package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * Title: {@link BCsCustomerSubsidiaryConsts}
 * </p>
 * <p>
 * Description: customer subsidiary consts
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/9/2022 2:40 PM
 */
public final class BCsCustomerSubsidiaryConsts {

	public static final int HEAD_PARENT_CUSTOMER_NOTE_COLUMN_INDEX = 0;
	public static final int HEAD_PARENT_CUSTOMER_NOTE_ROW_INDEX = 0;

	public static final int PARENT_HEAD_COLUMN_INDEX = 0;
	public static final int PARENT_CUSTOMER_NOTES_COLUMN_INDEX = 1;

	public static final int PARENT_HEAD_ROW_INDEX = 2;
	public static final int PARENT_CUSTOMER_CODE_ROW_INDEX = 3;
	public static final int PARENT_CUSTOMER_NATIONAL_IDENT_ROW_INDEX = 4;
	public static final int PARENT_CUSTOMER_LEGAL_NAME_ROW_INDEX = 5;
	public static final int IMPORT_DATE_ROW_INDEX = 6;

	public static final int HEAD_ROW_INDEX = 9;
	public static final int NUMBER_COLUMN_INDEX = 0;
	public static final int CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX = 1;

	public static final int CUSTOMER_VAT_IDENT_COLUMN_INDEX = 2;
	public static final int CUSTOMER_LEGAL_NAME_COLUMN_INDEX = 3;
	public static final int STREET_COLUMN_INDEX = 4;
	public static final int STREET_NUMBER_COLUMN_INDEX = 5;
	public static final int CUSTOMER_ADDRESS_1_COLUMN_INDEX = 6;
	public static final int ZIP_COLUMN_INDEX = 7;
	public static final int CITY_COLUMN_INDEX = 8;
	public static final int PHONE_COLUMN_INDEX = 9;
	public static final int WWW_COLUMN_INDEX = 10;
	public static final int CONTACT_PERSON_FIRST_NAME_COLUMN_INDEX = 11;
	public static final int CONTACT_PERSON_LAST_NAME_COLUMN_INDEX = 12;
	public static final int CONTACT_PERSON_PHONE_COLUMN_INDEX = 13;
	public static final int CONTACT_PERSON_EMAIL_COLUMN_INDEX = 14;
	public static final int VALID_SINCE_COLUMN_INDEX = 15;
	public static final int VALID_UNTIL_COLUMN_INDEX = 16;
	public static final int ERROR_COLUMN_INDEX = 17;
	public static final int ERROR_DESCRIPTION_COLUMN_INDEX = 18;

	public static final int TEMPLATE_LAST_COLUMN_INDEX = VALID_UNTIL_COLUMN_INDEX;
	public static final int ERROR_LAST_COLUMN_INDEX = ERROR_DESCRIPTION_COLUMN_INDEX;

	public static final List<Integer> COLUMN_WIDTH_LIST = Arrays.asList(
			5600, //NUMBER_COLUMN
			5650, //CUSTOMER_NATIONAL_IDENT_COLUMN
			5650, //CUSTOMER_VAT_IDENT_COLUMN
			5600, //CUSTOMER_LEGAL_NAME_COLUMN
			4700, //STREET_COLUMN
			3700, //STREET_NUMBER_COLUMN
			4700, //CUSTOMER_ADDRESS_1_COLUMN
			3700, //ZIP_COLUMN
			3700, //CITY_COLUMN
			4700, //PHONE_COLUMN
			4700, //WWW_COLUMN
			4500, //CONTACT_PERSON_FIRST_NAME_COLUMN
			4500, //CONTACT_PERSON_LAST_NAME_COLUMN
			4500, //CONTACT_PERSON_PHONE_COLUMN
			4500, //CONTACT_PERSON_EMAIL_COLUMN
			4000, //VALID_SINCE_COLUMN
			4000, //VALID_UNTIL_COLUMN
			2000, //ERROR_COLUMN
			6000); //ERROR_DESCRIPTION_COLUMN

	public static final List<String> HEAD_NAME_LIST = Arrays.asList(
			"Number",
			"National ID",
			"Vat-ID",
			"Client Legal Name",
			"Street Name",
			"Street No.",
			"Address line 1",
			"ZIP",
			"City",
			"Telephone",
			"Website",
			"Contact person (First name)",
			"Contact person (Surname)",
			"Contact person (Telephone)",
			"Contact person (Email)",
			"Start date of Parent-Subsidiary Relation",
			"End date of Parent-Subsidiary Relation",
			"Error",
			"Error description");
}
