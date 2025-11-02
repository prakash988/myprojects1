package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiC1stProtocol}
 * </p>
 * <p>
 * Description: c1st protocol
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:58
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiC1stProtocol {

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "Account_id", ord = 1)
	String getCustomerCode();

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	@CSVColumnMapping(names = "National_ID", ord = 2)
	String getCustomerNationalIdent();

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "protocol_id", ord = 3)
	String getProtocolCode();

	/**
	 * Gets external mandant code.
	 *
	 * @return the external mandant code
	 */
	@CSVColumnMapping(names = "brand", ord = 4)
	String getExternalMandantCode();

	/**
	 * Gets protocol level.
	 *
	 * @return the protocol level
	 */
	@CSVColumnMapping(names = "Protocol_Level", ord = 5)
	String getProtocolLevel();

	/**
	 * Gets protocol sales type.
	 *
	 * @return the protocol sales type
	 */
	@CSVColumnMapping(names = "Sales_type", ord = 6)
	String getProtocolSalesType();

	/**
	 * Gets promo codes.
	 *
	 * @return the promo codes
	 */
	@CSVColumnMapping(names = "Promo_code", ord = 7)
	String getPromoCodes();

	/**
	 * Gets protocol type name.
	 *
	 * @return the protocol type name
	 */
	@CSVColumnMapping(names = "Protocol_type_name", ord = 8)
	String getProtocolTypeName();

	/**
	 * Gets protocol buyback type.
	 *
	 * @return the protocol buyback type
	 */
	@CSVColumnMapping(names = "buyback_type", ord = 9)
	String getProtocolBuybackType();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "valid_from_dl", ord = 10, metadata = "dd.MM.yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "valid_till_dl", ord = 11, metadata = "dd.MM.yyyy")
	Date getValidUntil();

	/**
	 * Gets protocol state.
	 *
	 * @return the protocol state
	 */
	@CSVColumnMapping(names = "Status", ord = 12)
	String getProtocolState();

	/**
	 * Gets protocol behavior type.
	 *
	 * @return the protocol behavior type
	 */
	@CSVColumnMapping(names = "Behaviour", ord = 13)
	String getProtocolBehaviorType();

	/**
	 * Gets target car count.
	 *
	 * @return the target car count
	 */
	@CSVColumnMapping(names = "Target volume", ord = 14)
	Integer getTargetCarCount();

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	@CSVColumnMapping(names = "ext. Comment", ord = 15)
	String getComment();

	/**
	 * Gets internal comment.
	 *
	 * @return the internal comment
	 */
	@CSVColumnMapping(names = "int. Comment", ord = 16)
	String getInternalComment();

	/**
	 * Gets owner area name.
	 *
	 * @return the owner area name
	 */
	@CSVColumnMapping(names = "Portfolio", ord = 17)
	String getOwnerAreaName();

	/**
	 * Gets responsible user ident.
	 *
	 * @return the responsible user ident
	 */
	@CSVColumnMapping(names = "Portfolio-Owner-ID", ord = 18)
	String getResponsibleUserIdent();

	/**
	 * Gets protocol request code.
	 *
	 * @return the protocol request code
	 */
	@CSVColumnMapping(names = "ID_Change Request", ord = 19)
	String getProtocolRequestCode();

	/**
	 * Gets protocol request state.
	 *
	 * @return the protocol request state
	 */
	@CSVColumnMapping(names = "Change_Request_Status", ord = 20)
	String getProtocolRequestState();

	/**
	 * Gets protocol request type.
	 *
	 * @return the protocol request type
	 */
	@CSVColumnMapping(names = "Solicitation", ord = 21)
	String getProtocolRequestType();

	/**
	 * Gets protocol request dealer.
	 *
	 * @return the protocol request dealer
	 */
	@CSVColumnMapping(names = "Solicitation Dealer", ord = 22)
	String getProtocolRequestDealer();

}
